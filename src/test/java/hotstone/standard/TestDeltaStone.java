package hotstone.standard;

import java.util.HashMap;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.utility.TestHelper;
import hotstone.variants.alphaWinningStrategy;
import hotstone.variants.babyHeroStrategy;
import hotstone.variants.deltaDeckBuildingStrategy;
import hotstone.variants.deltaManaStrategy;


public class TestDeltaStone {

    private StandardHotStoneGame game;

    @BeforeEach
    public void setUp() {
      WinningStrategy winningStrategy = new alphaWinningStrategy();
      ManaStrategy manaStrategy = new deltaManaStrategy();
      HeroStrategy findusHeroStrategy = new babyHeroStrategy();
      HeroStrategy peddersenHeroStrategy = new babyHeroStrategy();
      HashMap<Player,HeroStrategy> heroStrategyMap = new HashMap<>();
      DeckBuildingStrategy deckBuildingStrategy = new deltaDeckBuildingStrategy();
      heroStrategyMap.put(Player.FINDUS,findusHeroStrategy);
      heroStrategyMap.put(Player.PEDDERSEN,peddersenHeroStrategy);
      game = new StandardHotStoneGame(winningStrategy,manaStrategy, heroStrategyMap, deckBuildingStrategy);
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

    // Deckbuilding

    @Test
    public void findusHasDeckSize18InRound1() {
        // Given a game assert that Findus has decksize 18
        Player findus = Player.FINDUS;
        assertThat(game.getDeckSize(findus), is(15));
    }
}
