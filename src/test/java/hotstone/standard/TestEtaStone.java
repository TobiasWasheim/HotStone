package hotstone.standard;

import java.util.ArrayList;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.EtaStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.testClasses.SpyGame;
import hotstone.utility.TestHelper;
import hotstone.variants.CardEffectStrategy.EffectDishDeckCardEffectStrategy;


public class TestEtaStone {

    private StandardGame game;
    private SpyGame spyGame;
    private EffectDishDeckCardEffectStrategy cardEffectStrategy;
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

        cardEffectStrategy = new EffectDishDeckCardEffectStrategy(spyGame, testIndexStrategy);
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
        // given the card BrownRice
        // when the effect is executed
        cardEffectStrategy.setGameState(Player.FINDUS, null, null);
        cardEffectStrategy.executeBrownRice();

        // the last call to game is adjustHeroHealth(Player.PEDDERSEN,-1)
        assertThat(spyGame.lastCall(), is("adjustHeroHealth(PEDDERSEN,-1)"));
    }

    @Test
    public void tomatSaladHasCorrectEffectForIndexZero() {
        // given the card TomatSalad
        // when the effect is executed
        this.testIndexStrategy.setIndex(0);
        ArrayList<Card> field = new ArrayList<>();

        field.add(new StandardCard("Brown Rice", 1, 1, 1, Player.FINDUS, "Deal 1 damage to oponnent hero."));
        field.add(new StandardCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion."));
        cardEffectStrategy.setGameState(Player.FINDUS, field, null);
        cardEffectStrategy.executeTomatoSalad();
        // the last call to game is adjustCardAttack(Brown Rice,1)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(Brown Rice,1)"));
    }

     @Test
    public void tomatSaladHasCorrectEffectForIndexOne() {
        // given the card TomatSalad
        // when the effect is executed
        this.testIndexStrategy.setIndex(1);
        ArrayList<Card> field = new ArrayList<>();

        field.add(new StandardCard("Brown Rice", 1, 1, 1, Player.FINDUS, "Deal 1 damage to oponnent hero."));
        field.add(new StandardCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion."));
        cardEffectStrategy.setGameState(Player.FINDUS, field, null);
        cardEffectStrategy.executeTomatoSalad();
        // the last call to game is adjustCardAttack(Tomato Salad,1)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(Tomato Salad,1)"));
    }

    @Test
    public void pokeBowlHasCorrectEffect() {
        // given the card PokeBowl
        // when the effect is executed
        cardEffectStrategy.executePokeBowl(Player.FINDUS);

        // the last call to game is adjustHeroHealth(Player.FINDUS,2)
        assertThat(spyGame.lastCall(), is("adjustHeroHealth(FINDUS,2)"));
    }

    @Test
    public void noodleSoupHasCorrectEffect() {
        // given the card Noodle Soup
        // when the effect is executed
        cardEffectStrategy.executeNoodleSoup(Player.FINDUS);

        // the last call to game is drawCardFor(FINDUS)
        assertThat(spyGame.lastCall(), is("drawCardFor(FINDUS)"));
    }

    @Test
    public void springRollHasCorrectEffectForIndexZero() {
        // given the card spring roll
        this.testIndexStrategy.setIndex(0);
        ArrayList<Card> field = new ArrayList<>();

        field.add(new StandardCard("Brown Rice", 1, 1, 1, Player.FINDUS, "Deal 1 damage to oponnent hero."));
        field.add(new StandardCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion."));

        // when the effect is executed
        cardEffectStrategy.executeSpringRoll(field);

        // the last call to game is removeCardFromFieldIfDead(Brown Rice)
        assertThat(spyGame.lastCall(), is("removeCardFromFieldIfDead(Brown Rice)"));
    }

    @Test
    public void springRollHasCorrectEffectForIndexOne() {
        // given the card spring roll
        this.testIndexStrategy.setIndex(1);
        ArrayList<Card> field = new ArrayList<>();

        field.add(new StandardCard("Brown Rice", 1, 1, 1, Player.FINDUS, "Deal 1 damage to oponnent hero."));
        field.add(new StandardCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion."));

        // when the effect is executed
        cardEffectStrategy.executeSpringRoll(field);

        // the last call to game is removeCardFromFieldIfDead(Tomato Salad)
        assertThat(spyGame.lastCall(), is("removeCardFromFieldIfDead(Tomato Salad)"));
    }

    @Test
    public void bakedSalmonHasCorrectEffectForIndexZero() {
        // given the card Baked Salmon
        // when the effect is executed
        this.testIndexStrategy.setIndex(0);
        ArrayList<Card> field = new ArrayList<>();

        field.add(new StandardCard("Brown Rice", 1, 1, 1, Player.FINDUS, "Deal 1 damage to oponnent hero."));
        field.add(new StandardCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion."));

        cardEffectStrategy.executeBakedSalmon(field);
        // the last call to game is adjustCardAttack(Brown Rice,2)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(Brown Rice,2)"));
    }

    @Test
    public void bakedSalmonHasCorrectEffectForIndexOne() {
        // given the card Baked Salmon
        // when the effect is executed
        this.testIndexStrategy.setIndex(1);
        ArrayList<Card> field = new ArrayList<>();

        field.add(new StandardCard("Brown Rice", 1, 1, 1, Player.FINDUS, "Deal 1 damage to oponnent hero."));
        field.add(new StandardCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion."));
        cardEffectStrategy.executeBakedSalmon(field);
        // the last call to game is adjustCardAttack(Tomato Salad,2)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(Tomato Salad,2)"));
    }

    // Card effect integration tests
    @Test
    public void peddersenPlaysbrownRiceHasCorrectEffect() {
        // given a game where it ois peddersens turn
        game.endTurn();
        
        // when peddersen plays brown rice
        Card brownRice = game.makeCard("Brown Rice", 1, 1, 2, Player.PEDDERSEN, "Deal 1 damage to opponent hero.");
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
        Card tomatoSalad = game.makeCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion.");
        game.playCard(Player.FINDUS, tomatoSalad, 0);

        // then french fries has +1 attack
        assertThat(frenchFries.getAttack(), is(3));
    }
}
