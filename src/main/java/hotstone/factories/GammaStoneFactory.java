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
import hotstone.variants.DeckBuildingStrategy.SpanishDeckBuildingStrategy;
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
    public HashMap<Player, HeroStrategy> createHeroStrategy(Player findus, Player peddersen) {
        HashMap<Player,HeroStrategy> map = new HashMap<>();
        map.put(findus, new ThaiChefHeroStrategy());
        map.put(peddersen, new DanishChefHeroStrategy());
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

    @Override
    public CardEffectStrategy createCardEffectStrategy(GameEffectsStrategy gameEffectsStrategy) {
        return null;
    }
    
    @Override
    public GameEffectsStrategy createGameEffectsStrategy(MutableGame game) {
        return null;
    }
    
}
