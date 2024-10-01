package hotstone.standard;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;

import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.variants.AlternatingWinningStrategy;
import hotstone.variants.BabyHeroStrategy;
import hotstone.variants.ConstantThreeManaStrategy;
import hotstone.variants.FieldEmptyWinningStrategy;
import hotstone.variants.HealthZeroWinningStrategy;
import hotstone.variants.SpanishDeckBuildingStrategy;

public class TestEpsilonStone {
private StandardGame game;

    /** Fixture for EpsilonStone testing. */
    @BeforeEach
    public void setUp() {
        WinningStrategy healthWinningStrategy = new HealthZeroWinningStrategy();
        WinningStrategy fieldWinningStrategy = new FieldEmptyWinningStrategy();
        WinningStrategy winningStrategy = new AlternatingWinningStrategy(healthWinningStrategy, fieldWinningStrategy);
        ManaStrategy manaStrategy = new ConstantThreeManaStrategy();
        HeroStrategy findusHeroStrategy = new BabyHeroStrategy();
        HeroStrategy peddersenHeroStrategy = new BabyHeroStrategy();
        HashMap<Player,HeroStrategy> heroStrategyMap = new HashMap<>();
        heroStrategyMap.put(Player.FINDUS,findusHeroStrategy);
        heroStrategyMap.put(Player.PEDDERSEN,peddersenHeroStrategy);
        DeckBuildingStrategy deckBuildingStrategy = new SpanishDeckBuildingStrategy();
        game = new StandardGame(winningStrategy,manaStrategy, heroStrategyMap, deckBuildingStrategy);
    }
}
