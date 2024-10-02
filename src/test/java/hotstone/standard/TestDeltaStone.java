package hotstone.standard;

import java.util.ArrayList;
import java.util.HashMap;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.utility.TestHelper;
import hotstone.variants.DeckBuildingStrategy.DishDeckBuildingStrategy;
import hotstone.variants.HeroStrategy.BabyHeroStrategy;
import hotstone.variants.ManaStrategy.ConstantFiveManaStrategy;
import hotstone.variants.WinningStrategy.FindusTurnFourWinningStrategy;


public class TestDeltaStone {

    private StandardGame game;

    // Fixture for DeltaStone testing
    @BeforeEach
    public void setUp() {
      WinningStrategy winningStrategy = new FindusTurnFourWinningStrategy();
      ManaStrategy manaStrategy = new ConstantFiveManaStrategy();
      HeroStrategy findusHeroStrategy = new BabyHeroStrategy();
      HeroStrategy peddersenHeroStrategy = new BabyHeroStrategy();
      HashMap<Player,HeroStrategy> heroStrategyMap = new HashMap<>();
      DeckBuildingStrategy deckBuildingStrategy = new DishDeckBuildingStrategy();
      heroStrategyMap.put(Player.FINDUS,findusHeroStrategy);
      heroStrategyMap.put(Player.PEDDERSEN,peddersenHeroStrategy);
      game = new StandardGame(winningStrategy,manaStrategy, heroStrategyMap, deckBuildingStrategy);
  }

    @Test
    public void findusHasFiveManaInRound1And2And3() {
        // Given a game and it's Findus turn 
        Player findus = game.getPlayerInTurn();
        // Assert that mana is 5 in round 1, 2, and 3
        for (int i = 1; i < 3; i++) {
            assertThat(game.getMana(findus),is(5));
            TestHelper.advanceGameNRounds(game, 1);
        }
    }
    
    @Test
    public void peddersenHasFiveManaInRound1And2And3() {
        // Given a game and it's Findus turn 
        game.endTurn();
        Player peddersen = game.getPlayerInTurn();
        // Assert that mana is 5 in round 1, 2, and 3
        for (int i = 1; i < 3; i++) {
            assertThat(game.getMana(peddersen),is(5));
            TestHelper.advanceGameNRounds(game, 1);
        }
    }

    @Test
    public void findusPlaysCardInRoundOneAndHasFiveManaInRoundTwo() {
        // Given a game where findus plays a card in round one
        Card card = game.getCardInHand(Player.FINDUS, 0);
        game.playCard(Player.FINDUS, card, 0);

        // Then next turn he should have 5 mana again
        TestHelper.advanceGameNRounds(game, 1);
        assertThat(game.getMana(Player.FINDUS), is(5));
    }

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
}
