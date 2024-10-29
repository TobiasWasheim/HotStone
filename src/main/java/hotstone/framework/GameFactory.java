package hotstone.framework;

import java.util.HashMap;

import hotstone.standard.StandardGame;

public interface GameFactory {
    public DeckBuildingStrategy createDeckBuildingStrategy();

    public HashMap<Player,HeroStrategy> createHeroStrategy(StandardGame game, Player findus, Player peddersen);

    public ManaStrategy createManaStrategy();

    public WinningStrategy createWinningStrategy();
}
