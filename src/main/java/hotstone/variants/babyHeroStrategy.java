package hotstone.variants;

import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.standard.GameConstants;

public class BabyHeroStrategy implements HeroStrategy {

    @Override
    public String getType() {
        return GameConstants.BABY_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Cute";
    }

    @Override
    public void usePower(Game game) {
        return;
    }

}
