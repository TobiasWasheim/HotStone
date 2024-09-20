package hotstone.framework;

public interface HeroStrategy {

    String getType(Game game);

    String getEffectDescription(Game game);

    void usePower(Game game);


}
