package hotstone.Standard.Integration;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.EpsilonStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.GameFactory;
import hotstone.framework.Hero;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.utility.TestHelper;

public class TestEpsilonStone {
    private StandardGame game;
    private DeterminedIndexStrategy testIndexStrategy;

    /** Fixture for EpsilonStone testing. */
    @BeforeEach
    public void setUp() {
        this.testIndexStrategy = new DeterminedIndexStrategy();

        GameFactory testFactory = new EpsilonStoneFactory(){
            @Override
            public IndexStrategy createHeroPowerIndexStrategy() {
                return testIndexStrategy;
            }
        };

        game = new StandardGame(testFactory);
    }

    @Test
    public void findusHeroHasTypeFrenchChef() {
        // given start of a game, findus Hero should be of type FrenchChef
        Hero hero = game.getHero(Player.FINDUS);
        assertThat(hero.getType(), is(GameConstants.FRENCH_CHEF_HERO_TYPE));
    }

    @Test
    public void peddersenHeroHasTypeItalianChef() {
        // given start of a game, findus Hero should be of type FrenchChef
        Hero hero = game.getHero(Player.PEDDERSEN);
        assertThat(hero.getType(), is(GameConstants.ITALIAN_CHEF_HERO_TYPE));
    }

    @Test
    public void frenchChefHasCorrectDescription(){
        // The french hero should have the correct effect description
        Hero hero = game.getHero(Player.FINDUS);
        assertThat(hero.getEffectDescription(), is("Deal 2 damage to opponent minion."));
    }

    @Test
    public void italianChefHasCorrectDescription(){
        // The french hero should have the correct effect description
        Hero hero = game.getHero(Player.PEDDERSEN);
        assertThat(hero.getEffectDescription(), is("Add 2 attack to minion."));
    }

    @Test
    public void peddersenPlaysUnoAndDosFindusUsesPowerAndUnoLosesTwoHealth(){
        // Given a game where peddersen plays uno and tres
        game.endTurn();
        Card uno = game.getCardInHand(Player.PEDDERSEN, 3);
        Card dos = game.getCardInHand(Player.PEDDERSEN, 2);
        game.playCard(Player.PEDDERSEN, dos, 0);
        game.playCard(Player.PEDDERSEN, uno, 1);

        // when findus uses hero power
        game.endTurn();
    
        testIndexStrategy.setIndex(1);
        game.usePower(Player.FINDUS);

        // then uno should have 2 less health
        assertThat(uno.getHealth(),is(-1));
    }

    @Test
    public void peddersenPlaysUnoAndDosFindusUsesPowerAndDosLosesTwoHealth(){
        // Given a game where peddersen plays uno and tres
        game.endTurn();
        Card uno = game.getCardInHand(Player.PEDDERSEN, 3);
        Card dos = game.getCardInHand(Player.PEDDERSEN, 2);
        game.playCard(Player.PEDDERSEN, dos, 0);
        game.playCard(Player.PEDDERSEN, uno, 1);

        // when findus uses hero power
        game.endTurn();
    
        testIndexStrategy.setIndex(0);
        game.usePower(Player.FINDUS);

        // then uno should have 2 less health
        assertThat(dos.getHealth(),is(0));
    }

    @Test
    public void peddersenPlaysUnoAndUsesHeroPowerThenUnoShouldHaveThreeAttack() {
        // given a game where peddersen plays uno
        game.endTurn();
        Card uno = game.getCardInHand(Player.PEDDERSEN, 3);
        Card dos = game.getCardInHand(Player.PEDDERSEN, 2);
        game.playCard(Player.PEDDERSEN, uno, 0);
        game.playCard(Player.PEDDERSEN, dos, 1);

        // when peddersen uses hero power
        TestHelper.advanceGameNRounds(game, 1);
        testIndexStrategy.setIndex(1);
        game.usePower(Player.PEDDERSEN);

        // then dos should have 4 attack
        assertThat(dos.getAttack(),is(4));
    }

    @Test
    public void peddersenPlaysUnoAndUsesHeroPowerThenDosShouldHaveThreeAttack() {
        // given a game where peddersen plays uno
        game.endTurn();
        Card uno = game.getCardInHand(Player.PEDDERSEN, 3);
        Card dos = game.getCardInHand(Player.PEDDERSEN, 2);
        game.playCard(Player.PEDDERSEN, uno, 0);
        game.playCard(Player.PEDDERSEN, dos, 1);

        // when peddersen uses hero power
        TestHelper.advanceGameNRounds(game, 1);
        testIndexStrategy.setIndex(0);
        game.usePower(Player.PEDDERSEN);

        // then dos should have 4 attack
        assertThat(uno.getAttack(),is(3));
    }
}
