package hotstone.framework;

import java.util.ArrayList;

public interface HeroStrategy {

    String getType();

    String getEffectDescription();

    void usePower(GameEffectsStrategy effectsStrategy);

    void setGameState(Player owner, ArrayList<Card> ownerField, ArrayList<Card> enemyField);
}
