package hotstone.framework;

import java.util.HashMap;

public interface GameFactory {
    public DeckBuildingStrategy createDeckBuildingStrategy();

    public HeroPowerIndexStrategy createHeroPowerIndexStrategy();

    public HashMap<Player,HeroStrategy> createHeroStrategy(Player findus, Player peddersen);

    public ManaStrategy createManaStrategy();

    public WinningStrategy createWinningStrategy();

}
