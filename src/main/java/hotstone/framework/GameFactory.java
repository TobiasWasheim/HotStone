package hotstone.framework;

import java.util.HashMap;

import hotstone.privateinterfaces.MutableGame;

public interface GameFactory {
    public DeckBuildingStrategy createDeckBuildingStrategy();

    public HashMap<Player,HeroStrategy> createHeroStrategy(Player findus, Player peddersen);

    public ManaStrategy createManaStrategy();

    public WinningStrategy createWinningStrategy();

    public CardEffectStrategy createCardEffectStrategy(GameEffectsStrategy gameEffectsStrategy);

    public GameEffectsStrategy createGameEffectsStrategy (MutableGame game);
}
