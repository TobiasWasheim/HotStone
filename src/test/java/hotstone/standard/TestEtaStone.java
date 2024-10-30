package hotstone.standard;

import java.util.ArrayList;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.EtaStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.EffectStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.testClasses.SpyGame;
import hotstone.utility.TestHelper;
import hotstone.variants.EffectStrategy.AdjustHeroHealthEffectStrategy;
import hotstone.variants.EffectStrategy.AdjustMinionAttackEffectStrategy;
import hotstone.variants.EffectStrategy.DrawCardEffectStrategy;
import hotstone.variants.EffectStrategy.RemoveMinionEffectStrategy;


public class TestEtaStone {

    private StandardGame game;
    private SpyGame spyGame;
    private DeterminedIndexStrategy testIndexStrategy;

    // Fixture for DeltaStone testing
    @BeforeEach
    public void setUp() {
        this.testIndexStrategy = new DeterminedIndexStrategy();
        
        game = new StandardGame(new EtaStoneFactory() {
            @Override
            public IndexStrategy createIndexStrategy() {
                return testIndexStrategy;
            }
        });
        spyGame = new SpyGame();

       
    
  }

    // Deck Building
    // Deckbuilding

    @Test
    public void findusHasDeckSize18InRound1() {
        // Given a game assert that Findus has decksize 18
        Player findus = Player.FINDUS;
        assertThat(game.getDeckSize(findus), is(15));
    }

    @Test
    public void FindusFirstCardIsOneOfTheOneCostCards() {
        // Given findus first turn
        Card card = game.getCardInHand(Player.FINDUS, 2);

        // his first card should be Brown Rice or French Fries
        Boolean assertion = card.getName().equals("Brown Rice") || card.getName().equals("French Fries");
        assertThat(assertion, is(true));
    }

    @Test
    public void findusSecondCardCostsTwoManaOrLess() {
        // Given findus first turn
        Card card = game.getCardInHand(Player.FINDUS, 1);

        // his second card should be cost two mana or less
        Boolean assertion = card.getManaCost() <= 2;
        assertThat(assertion, is(true));
    }

    @Test
    public void peddersensThirdCardCostsFourManaOrLess() {
        // Given a game, when it is peddersens turn
        game.endTurn();
        Card card = game.getCardInHand(Player.PEDDERSEN, 1);

        // then his third card should cost 4 mana or less
        Boolean assertion = card.getManaCost() <= 4;
        assertThat(assertion, is(true));
    }

    @Test
    public void findusHasTwoCopiesOfBakedSalmonAndFrenchFries() {
        // Given findus entire hand (after drawing all cards)
        TestHelper.advanceGameNRounds(game, 15);
        ArrayList<Card> findusHand = (ArrayList<Card>) game.getHand(Player.FINDUS);
        assertThat(findusHand.size(), is(18));

        // then there should be two copies of all cards
        assertThat(findusHand.stream()
                                .filter(card -> card.getName()
                                .equals("Baked Salmon"))
                                .count(), 
                    is(2L));

        assertThat(findusHand.stream()
                                .filter(card -> card.getName()
                                .equals("French Fries"))
                                .count(), 
                    is(2L));

    }
    // Card effect unit tests
    @Test
    public void brownRiceHasCorrectEffect(){
        EffectStrategy brEffect = new AdjustHeroHealthEffectStrategy(spyGame,PlayerTarget.OPPONENT,-1);

        // when the effect is executed
        brEffect.executeEffect();

        // the last call to game is adjustCardAttack(Brown Rice,1)
        assertThat(spyGame.lastCall(),is("adjustHeroHealth(PEDDERSEN,-1)"));
    }

    @Test
    public void tomatSaladHasCorrectEffect() {
        // given the card TomatSalad
        EffectStrategy tomatoSaladEffect = new AdjustMinionAttackEffectStrategy(spyGame, PlayerTarget.SELF, 1, this.testIndexStrategy);

        // when the effect is executed
        tomatoSaladEffect.executeEffect();

        // the last call to game is adjustCardAttack(Brown Rice,1)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(,1)"));
    }

    @Test
    public void pokeBowlHasCorrectEffect() {
        // given the card PokeBowl
        EffectStrategy pbEffect = new AdjustHeroHealthEffectStrategy(spyGame, PlayerTarget.SELF, 2);

        // when the effect is executed
        pbEffect.executeEffect();


        // the last call to game is adjustHeroHealth(Player.FINDUS,2)
        assertThat(spyGame.lastCall(), is("adjustHeroHealth(FINDUS,2)"));
    }

    @Test
    public void noodleSoupHasCorrectEffect() {
        // given the card Noodle Soup
        EffectStrategy nsEffect = new DrawCardEffectStrategy(spyGame, 1);

        // when the effect is executed
        nsEffect.executeEffect();


        // the last call to game is drawCardFor(FINDUS)
        assertThat(spyGame.lastCall(), is("drawCardFor(FINDUS)"));
    }

    @Test
    public void springRollsHasCorrectEffect() {
        // given the card spring roll
        EffectStrategy srEffect = new RemoveMinionEffectStrategy(spyGame, PlayerTarget.SELF, this.testIndexStrategy);

        // when the effect is executed
        srEffect.executeEffect();


        // the last call to game is removeCardFromFieldIfDead(Brown Rice)
        assertThat(spyGame.lastCall(), is("adjustCardHealth(,0)"));
    }

    @Test
    public void bakedSalmonHasCorrectEffect() {
        // given the card Baked Salmon
        EffectStrategy bsEffect = new AdjustMinionAttackEffectStrategy(spyGame, PlayerTarget.OPPONENT, 2, this.testIndexStrategy);

        // when the effect is executed
        bsEffect.executeEffect();
        // the last call to game is adjustCardAttack(Brown Rice,2)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(,2)"));
    }


    // Card effect integration tests
    @Test
    public void peddersenPlaysbrownRiceHasCorrectEffect() {
        // given a game where it ois peddersens turn
        game.endTurn();
        
        // when peddersen plays brown rice
        Card brownRice = game.makeCard("Brown Rice", 1, 1, 2, Player.PEDDERSEN, "Deal 1 damage to opponent hero.", new AdjustHeroHealthEffectStrategy(game,PlayerTarget.OPPONENT,-1));
        game.playCard(Player.PEDDERSEN, brownRice, 0);

        // then findus hero should lose two health
        assertThat(game.getHero(Player.FINDUS).getHealth(), is(20));
    }

    @Test
    public void findusPlaysTwoCardsAndThenTomatoSaladHasCorrectEffect() {
        // given a game where findus plays french fries and green salad
        Card frenchFries = game.makeCard("French Fries", 1, 2, 1, Player.FINDUS, null);
        game.playCard(Player.FINDUS, frenchFries, 0);

        Card greenSalad = game.makeCard("Green Salad", 2, 2, 3, Player.FINDUS, null);
        game.playCard(Player.FINDUS, greenSalad, 1);   

        // when he plays tomato salad
        testIndexStrategy.setIndex(0);

        TestHelper.advanceGameNRounds(game, 1);
        Card tomatoSalad = game.makeCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion.", new AdjustMinionAttackEffectStrategy(game, PlayerTarget.SELF, 1, testIndexStrategy));
        game.playCard(Player.FINDUS, tomatoSalad, 0);

        // then french fries has +1 attack
        assertThat(frenchFries.getAttack(), is(3));
    }

    @Test
    public void findusPlaysBokeBallAndHeroHas23Health() {
        // given a game
        Card pokeBowl = game.makeCard("Poke Bowl", 3, 2, 3, Player.FINDUS, "Restore +2 health to hero.", new AdjustHeroHealthEffectStrategy(game, PlayerTarget.SELF, 2));
        game.playCard(Player.FINDUS, pokeBowl, 0);

        // assert that Findus' hero has 23 health
        assertThat(game.getHero(Player.FINDUS).getHealth(),is(23));
    }

    @Test
    public void findusPlaysNoodleSoupThenHas3CardsInHand() {
        // Given a game where Findus plays Noodle Soup
        Card noodleSoup = game.makeCard("Noodle Soup", 4, 5, 3, Player.FINDUS, "Draw a card.", new DrawCardEffectStrategy(game, 1));
        game.playCard(Player.FINDUS, noodleSoup, 0);
        
        // assert that Findus has four cards
        assertThat(game.getHandSize(Player.FINDUS), is(4));
    }

    @Test
    public void FindusPlaysTwoCardsPeddersenPlaysSpringRollFrenchFriesIsDestroyed() {
        // Given a game where Findus plays French Fries and Green Salad
        Card frenchFries = game.makeCard("French Fries", 1, 2, 1, Player.FINDUS, null);
        game.playCard(Player.FINDUS, frenchFries, 0);

        Card greenSalad = game.makeCard("Green Salad", 2, 2, 3, Player.FINDUS, null);
        game.playCard(Player.FINDUS, greenSalad, 1);  

        game.endTurn();
        // Peddersen Plays Spring Roll
        testIndexStrategy.setIndex(0);
        Card springRolls = game.makeCard("Spring Rolls", 5, 3, 5, Player.PEDDERSEN, "Destroy a random opponent minion.", new RemoveMinionEffectStrategy(game, PlayerTarget.OPPONENT, testIndexStrategy));
        game.playCard(Player.PEDDERSEN, springRolls, 0);

        // assert that french is destroyed (has zero health and fieldsize is 1);
        assertThat(frenchFries.getHealth(),is(0));
        assertThat(game.getFieldSize(Player.FINDUS),is(1));
    }

    @Test
    public void FindusPlaysTwoCardsPeddersenPlaysBakedSalmonGreenSaladHas4Attack() {
        // Given a game where Findus plays French Fries and Green Salad
        Card frenchFries = game.makeCard("French Fries", 1, 2, 1, Player.FINDUS, null);
        game.playCard(Player.FINDUS, frenchFries, 0);

        Card greenSalad = game.makeCard("Green Salad", 2, 2, 3, Player.FINDUS, null);
        game.playCard(Player.FINDUS, greenSalad, 1);  

        game.endTurn();
        // Peddersen Plays Baked Salmon
        testIndexStrategy.setIndex(1);

        Card bakedSalmon = game.makeCard("Baked Salmon", 5, 7, 6, Player.PEDDERSEN, "", new AdjustMinionAttackEffectStrategy(game, PlayerTarget.OPPONENT, 2, testIndexStrategy));
        game.playCard(Player.PEDDERSEN, bakedSalmon, 0);

        // assert that Green salad has +2 attack
        assertThat(greenSalad.getAttack(),is(4));
    }
}
