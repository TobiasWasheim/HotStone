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
import hotstone.variants.HeroPowerIndexStrategy.RandomHeroPowerIndexStrategy;
import hotstone.variants.HeroStrategy.FrenchChefHeroStrategy;
import hotstone.variants.HeroStrategy.ItalianChefHeroStrategy;
import hotstone.variants.ManaStrategy.ConstantThreeManaStrategy;
import hotstone.variants.WinningStrategy.FindusTurnFourWinningStrategy;

public class EpsilonStoneFactory implements GameFactory{

    @Override
    public DeckBuildingStrategy createDeckBuildingStrategy() {
        return new SpanishDeckBuildingStrategy();
    }

    @Override
    public HeroPowerIndexStrategy createHeroPowerIndexStrategy() {
        return new RandomHeroPowerIndexStrategy();
    }

    @Override
    public HashMap<Player, HeroStrategy> createHeroStrategy(Player findus, Player peddersen) {
        HashMap<Player,HeroStrategy> map = new HashMap<>();
        map.put(findus, new FrenchChefHeroStrategy(this.createHeroPowerIndexStrategy()));
        map.put(peddersen, new ItalianChefHeroStrategy(this.createHeroPowerIndexStrategy()));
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
