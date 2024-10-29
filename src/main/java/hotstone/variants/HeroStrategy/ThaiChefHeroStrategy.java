package hotstone.variants.HeroStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.standard.GameConstants;

public class ThaiChefHeroStrategy implements HeroStrategy{
    private final EffectStrategy effectStrategy;

    public ThaiChefHeroStrategy(EffectStrategy effectStrategy) {
        this.effectStrategy = effectStrategy;
    }

    @Override
    public String getType() {
        return GameConstants.THAI_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Deal 2 damage to opponent hero";
    }

    @Override
    public void usePower() {
        effectStrategy.executeEffect();
    }

    

    
}
