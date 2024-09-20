package hotstone.variants;

import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.standard.GameConstants;

public class babyHeroStrategy implements HeroStrategy {

    @Override
    public String getType(Game game) {
        return GameConstants.BABY_HERO_TYPE;
    }

    @Override
    public String getEffectDescription(Game game) {
        return "Cute";
    }

    @Override
    public void usePower(Game game) {
        return;
    }

}
