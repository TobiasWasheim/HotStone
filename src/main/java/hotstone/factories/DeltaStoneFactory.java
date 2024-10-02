package hotstone.factories;

import java.util.HashMap;

import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.GameFactory;
import hotstone.framework.HeroPowerIndexStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.variants.DeckBuildingStrategy.DishDeckBuildingStrategy;
import hotstone.variants.HeroStrategy.BabyHeroStrategy;
import hotstone.variants.ManaStrategy.ConstantFiveManaStrategy;
import hotstone.variants.WinningStrategy.FindusTurnFourWinningStrategy;

public class DeltaStoneFactory implements GameFactory {

    @Override
    public DeckBuildingStrategy createDeckBuildingStrategy() {
        return new DishDeckBuildingStrategy();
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
        return new ConstantFiveManaStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new FindusTurnFourWinningStrategy();
    }

}
