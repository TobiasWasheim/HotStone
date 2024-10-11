package hotstone.factories;

import java.util.HashMap;

import hotstone.framework.CardEffectStrategy;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.GameEffectsStrategy;
import hotstone.framework.GameFactory;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.privateinterfaces.MutableGame;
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

    @Override
    public CardEffectStrategy createCardEffectStrategy(GameEffectsStrategy gameEffectsStrategy) {
        return null;
    }
    @Override
    public GameEffectsStrategy createGameEffectsStrategy(MutableGame game) {
        return null;
    }
}
