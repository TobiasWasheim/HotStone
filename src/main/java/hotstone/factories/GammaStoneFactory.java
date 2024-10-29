package hotstone.factories;

import java.util.HashMap;

import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.framework.GameFactory;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.standard.StandardGame;
import hotstone.variants.DeckBuildingStrategy.SpanishDeckBuildingStrategy;
import hotstone.variants.EffectStrategy.AdjustHeroHealthEffectStrategy;
import hotstone.variants.EffectStrategy.SummonCardEffectStrategy;
import hotstone.variants.HeroStrategy.DanishChefHeroStrategy;
import hotstone.variants.HeroStrategy.ThaiChefHeroStrategy;
import hotstone.variants.ManaStrategy.ConstantThreeManaStrategy;
import hotstone.variants.WinningStrategy.FieldEmptyWinningStrategy;

public class GammaStoneFactory implements GameFactory {
    
    @Override
    public DeckBuildingStrategy createDeckBuildingStrategy() {
        return new SpanishDeckBuildingStrategy();
    }

    @Override
    public HashMap<Player, HeroStrategy> createHeroStrategy(StandardGame game, Player findus, Player peddersen) {
        HashMap<Player,HeroStrategy> map = new HashMap<>();
        map.put(findus, new ThaiChefHeroStrategy(new AdjustHeroHealthEffectStrategy(game, PlayerTarget.OPPONENT, -2)));
        map.put(peddersen, new DanishChefHeroStrategy(new SummonCardEffectStrategy(game, PlayerTarget.SELF, "Sovs", 1, 1)));
        return map;
    }

    @Override
    public ManaStrategy createManaStrategy() {
        return new ConstantThreeManaStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new FieldEmptyWinningStrategy();
    }
    
}
