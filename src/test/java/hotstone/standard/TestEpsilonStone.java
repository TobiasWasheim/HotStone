package hotstone.standard;

import java.util.HashMap;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Hero;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.utility.TestHelper;
import hotstone.variants.DeckBuildingStrategy.SpanishDeckBuildingStrategy;
import hotstone.variants.HeroPowerIndexStrategy.DeterminedHeroPowerIndexStrategy;
import hotstone.variants.HeroStrategy.FrenchChefHeroStrategy;
import hotstone.variants.HeroStrategy.ItalianChefHeroStrategy;
import hotstone.variants.ManaStrategy.ConstantThreeManaStrategy;
import hotstone.variants.WinningStrategy.FindusTurnFourWinningStrategy;

public class TestEpsilonStone {
    private StandardGame game;
    private DeterminedHeroPowerIndexStrategy findusIndexStrategy;
    private DeterminedHeroPowerIndexStrategy peddersenIndexStrategy;


    /** Fixture for EpsilonStone testing. */
    @BeforeEach
    public void setUp() {

        this.findusIndexStrategy = new DeterminedHeroPowerIndexStrategy();
        this.peddersenIndexStrategy = new DeterminedHeroPowerIndexStrategy();

        WinningStrategy winningStrategy = new FindusTurnFourWinningStrategy();
        ManaStrategy manaStrategy = new ConstantThreeManaStrategy();
        HeroStrategy findusHeroStrategy = new FrenchChefHeroStrategy(findusIndexStrategy);
        HeroStrategy peddersenHeroStrategy = new ItalianChefHeroStrategy(peddersenIndexStrategy);
        HashMap<Player,HeroStrategy> heroStrategyMap = new HashMap<>();
        DeckBuildingStrategy deckBuildingStrategy = new SpanishDeckBuildingStrategy();

      
        heroStrategyMap.put(Player.FINDUS,findusHeroStrategy);
        heroStrategyMap.put(Player.PEDDERSEN,peddersenHeroStrategy);
        game = new StandardGame(winningStrategy,manaStrategy, heroStrategyMap, deckBuildingStrategy);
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
        assertThat(hero.getEffectDescription(), is("Deal 2 damage to opponent."));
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
    
        findusIndexStrategy.setIndex(1);
        game.usePower(Player.FINDUS);

        // then uno should have 2 less health
        assertThat(uno.getHealth(),is(-1));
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
        peddersenIndexStrategy.setIndex(1);
        game.usePower(Player.PEDDERSEN);

        // then dos should have 4 attack
        assertThat(dos.getAttack(),is(4));
    }
}
