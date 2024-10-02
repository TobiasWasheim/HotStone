package hotstone.factories;

import java.util.HashMap;

import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.GameFactory;
import hotstone.framework.HeroPowerIndexStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.variants.DeckBuildingStrategy.SpanishDeckBuildingStrategy;
import hotstone.variants.HeroStrategy.BabyHeroStrategy;
import hotstone.variants.ManaStrategy.ConstantThreeManaStrategy;
import hotstone.variants.WinningStrategy.AlternatingWinningStrategy;
import hotstone.variants.WinningStrategy.FieldEmptyWinningStrategy;
import hotstone.variants.WinningStrategy.HealthZeroWinningStrategy;

public class ZetaStoneFactory implements GameFactory{

    @Override
    public DeckBuildingStrategy createDeckBuildingStrategy() {
        return new SpanishDeckBuildingStrategy();
    }

    @Override
    public HeroPowerIndexStrategy createHeroPowerIndexStrategy() {
        return null;
    }

    @Override
    public HashMap<Player, HeroStrategy> createHeroStrategy(Player findus, Player peddersen) {
        HashMap<Player,HeroStrategy> map = new HashMap<>();
        map.put(findus, new BabyHeroStrategy());
        map.put(peddersen, new BabyHeroStrategy());
        return map;
    }

    @Override
    public ManaStrategy createManaStrategy() {
        return new ConstantThreeManaStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new AlternatingWinningStrategy(new HealthZeroWinningStrategy(), new FieldEmptyWinningStrategy());
    }

}
