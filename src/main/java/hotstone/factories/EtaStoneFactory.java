package hotstone.factories;

import java.util.HashMap;

import hotstone.framework.CardEffectStrategy;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.GameEffectsStrategy;
import hotstone.framework.GameFactory;
import hotstone.framework.HeroStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.privateinterfaces.MutableGame;
import hotstone.variants.CardEffectStrategy.EffectDishDeckCardEffectStrategy;
import hotstone.variants.DeckBuildingStrategy.EffectDishDeckBuildingStrategy;
import hotstone.variants.GameEffectsStrategy.EffectStrategy;
import hotstone.variants.HeroStrategy.BabyHeroStrategy;
import hotstone.variants.IndexStrategy.RandomIndexStrategy;
import hotstone.variants.ManaStrategy.ConstantFiveManaStrategy;
import hotstone.variants.WinningStrategy.FindusTurnFourWinningStrategy;

public class EtaStoneFactory implements GameFactory {

    @Override
    public DeckBuildingStrategy createDeckBuildingStrategy() {
        return new EffectDishDeckBuildingStrategy();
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

    public IndexStrategy createIndexStrategy() {
        return new RandomIndexStrategy();
    }

    public CardEffectStrategy createCardEffectStrategy(GameEffectsStrategy gameEffectsStrategy) {
        return new EffectDishDeckCardEffectStrategy(gameEffectsStrategy, createIndexStrategy());
    }
    @Override
    public GameEffectsStrategy createGameEffectsStrategy(MutableGame game) {
        return new EffectStrategy(game);
    }
}
