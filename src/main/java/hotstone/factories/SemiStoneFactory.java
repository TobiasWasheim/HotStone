package hotstone.factories;

import java.util.ArrayList;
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
import hotstone.variants.DeckBuildingStrategy.EffectDishDeckBuildingStrategy;
import hotstone.variants.EffectStrategy.AdjustHeroHealthEffectStrategy;
import hotstone.variants.EffectStrategy.AdjustMinionAttackEffectStrategy;
import hotstone.variants.EffectStrategy.SummonCardEffectStrategy;
import hotstone.variants.HeroStrategy.DanishChefHeroStrategy;
import hotstone.variants.HeroStrategy.FrenchChefHeroStrategy;
import hotstone.variants.HeroStrategy.ItalianChefHeroStrategy;
import hotstone.variants.HeroStrategy.ThaiChefHeroStrategy;
import hotstone.variants.IndexStrategy.RandomIndexStrategy;
import hotstone.variants.ManaStrategy.LinearManaStrategy;
import hotstone.variants.WinningStrategy.HealthZeroWinningStrategy;

public class SemiStoneFactory implements GameFactory {

    @Override
    public DeckBuildingStrategy createDeckBuildingStrategy() {
        return new EffectDishDeckBuildingStrategy();
    }

    public IndexStrategy createIndexStrategy() {
        return new RandomIndexStrategy();
    }

    @Override
    public HashMap<Player, HeroStrategy> createHeroStrategy(StandardGame game, Player findus, Player peddersen) {
        ArrayList<HeroStrategy> findusHeroList = new ArrayList<>();
        findusHeroList.add(new ThaiChefHeroStrategy(new AdjustHeroHealthEffectStrategy(game, PlayerTarget.OPPONENT, -2)));
        findusHeroList.add(new DanishChefHeroStrategy(new SummonCardEffectStrategy(game, PlayerTarget.SELF, "Sovs", 1, 1)));
        findusHeroList.add(new FrenchChefHeroStrategy(new AdjustHeroHealthEffectStrategy(game, PlayerTarget.OPPONENT, -2), 
                                                        createIndexStrategy()));
        findusHeroList.add(new ItalianChefHeroStrategy(new AdjustMinionAttackEffectStrategy(game, PlayerTarget.SELF, 2, new RandomIndexStrategy()),
                                                        createIndexStrategy()));

        ArrayList<HeroStrategy> peddersenHeroList = new ArrayList<>();
        peddersenHeroList.add(new ThaiChefHeroStrategy(new AdjustHeroHealthEffectStrategy(game, PlayerTarget.OPPONENT, -2)));
        peddersenHeroList.add(new DanishChefHeroStrategy(new SummonCardEffectStrategy(game, PlayerTarget.SELF, "Sovs", 1, 1)));
        peddersenHeroList.add(new FrenchChefHeroStrategy(new AdjustHeroHealthEffectStrategy(game, PlayerTarget.OPPONENT, -2), 
                                                            createIndexStrategy()));
        peddersenHeroList.add(new ItalianChefHeroStrategy(new AdjustMinionAttackEffectStrategy(game, PlayerTarget.SELF, 2, new RandomIndexStrategy()),
                                                            createIndexStrategy()));


        IndexStrategy indexStrategy = createIndexStrategy();
        int findusIndex = indexStrategy.getIndex(3);
        int peddersenIndex = indexStrategy.getIndex(3);

        HashMap<Player,HeroStrategy> map = new HashMap<>();
        map.put(findus, findusHeroList.get(findusIndex));
        map.put(peddersen, peddersenHeroList.get(peddersenIndex));
        return map;
    }

    @Override
    public ManaStrategy createManaStrategy() {
        return new LinearManaStrategy();
    }

    @Override
    public WinningStrategy createWinningStrategy() {
        return new HealthZeroWinningStrategy();
    }
    
}