package hotstone.variants.HeroStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.standard.GameConstants;

public class DanishChefHeroStrategy implements HeroStrategy {

    private final EffectStrategy effectStrategy;

    public DanishChefHeroStrategy(EffectStrategy effectStrategy) {
        this.effectStrategy = effectStrategy;
    }

    @Override
    public String getType() {
        return GameConstants.DANISH_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Summon Sovs card";
    }

    @Override
    public void usePower() {
        effectStrategy.executeEffect();
    }
    
}
