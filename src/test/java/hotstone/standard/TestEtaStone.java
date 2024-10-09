package hotstone.standard;

import java.util.ArrayList;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.DeltaStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.testClasses.SpyGame;
import hotstone.utility.TestHelper;


public class TestEtaStone {

    private StandardGame game;
    private SpyGame spyGame;

    // Fixture for DeltaStone testing
    @BeforeEach
    public void setUp() {
      game = new StandardGame(new DeltaStoneFactory());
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

    @Test
    public void findusPlaysBrownRiceAndPeddersenHeroTakesOneDamage(){
        // given the card BrownRice
        // when the effect is executed

        // the last call to game is adjustHeroHealth(Player.PEDDERSEN,-1)
        assertThat(spyGame.lastCall(), is("adjustHeroHealth(Player.PEDDERSEN,-1)"));
    }
}
