package hotstone.factories;

import java.util.HashMap;

import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.framework.GameFactory;
import hotstone.framework.HeroStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.standard.StandardGame;
import hotstone.variants.DeckBuildingStrategy.SpanishDeckBuildingStrategy;
import hotstone.variants.EffectStrategy.AdjustHeroHealthEffectStrategy;
import hotstone.variants.EffectStrategy.AdjustMinionAttackEffectStrategy;
import hotstone.variants.HeroStrategy.FrenchChefHeroStrategy;
import hotstone.variants.HeroStrategy.ItalianChefHeroStrategy;
import hotstone.variants.IndexStrategy.RandomIndexStrategy;
import hotstone.variants.ManaStrategy.ConstantThreeManaStrategy;
import hotstone.variants.WinningStrategy.FindusTurnFourWinningStrategy;

public class EpsilonStoneFactory implements GameFactory{

    @Override
    public DeckBuildingStrategy createDeckBuildingStrategy() {
        return new SpanishDeckBuildingStrategy();
    }

    public IndexStrategy createHeroPowerIndexStrategy() {
        return new RandomIndexStrategy();
    }

    @Override
    public HashMap<Player, HeroStrategy> createHeroStrategy(StandardGame game, Player findus, Player peddersen) {
        HashMap<Player,HeroStrategy> map = new HashMap<>();
        map.put(findus, new FrenchChefHeroStrategy(new AdjustHeroHealthEffectStrategy(game, PlayerTarget.OPPONENT, -2),
                                                    this.createHeroPowerIndexStrategy()));
        map.put(peddersen, new ItalianChefHeroStrategy(new AdjustMinionAttackEffectStrategy(game, PlayerTarget.SELF, 2, new RandomIndexStrategy()),
                                                        this.createHeroPowerIndexStrategy()));
        return map;
    }

    @Override
    public ManaStrategy createManaStrategy() {
        return new ConstantThreeManaStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new FindusTurnFourWinningStrategy();
    }
 
}
