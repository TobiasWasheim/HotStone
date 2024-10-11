package hotstone.factories;

import java.util.ArrayList;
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
    public HashMap<Player, HeroStrategy> createHeroStrategy(Player findus, Player peddersen) {
        ArrayList<HeroStrategy> findusHeroList = new ArrayList<>();
        findusHeroList.add(new ThaiChefHeroStrategy());
        findusHeroList.add(new DanishChefHeroStrategy());
        findusHeroList.add(new FrenchChefHeroStrategy(createIndexStrategy()));
        findusHeroList.add(new ItalianChefHeroStrategy(createIndexStrategy()));

        ArrayList<HeroStrategy> peddersenHeroList = new ArrayList<>();
        peddersenHeroList.add(new ThaiChefHeroStrategy());
        peddersenHeroList.add(new DanishChefHeroStrategy());
        peddersenHeroList.add(new FrenchChefHeroStrategy(createIndexStrategy()));
        peddersenHeroList.add(new ItalianChefHeroStrategy(createIndexStrategy()));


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

    @Override
    public CardEffectStrategy createCardEffectStrategy(GameEffectsStrategy gameEffectsStrategy) {
        return new EffectDishDeckCardEffectStrategy(gameEffectsStrategy, createIndexStrategy());
    }
    
    @Override
    public GameEffectsStrategy createGameEffectsStrategy(MutableGame game) {
        return new EffectStrategy(game);
    }
    
}