package hotstone.variants.HeroStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.standard.GameConstants;

public class FrenchChefHeroStrategy implements HeroStrategy{

    private final EffectStrategy effectStrategy;

    public FrenchChefHeroStrategy(EffectStrategy effectStrategy) {
        this.effectStrategy = effectStrategy;
    }

    @Override
    public String getType() {
        return GameConstants.FRENCH_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Deal 2 damage to opponent minion.";
        }

    @Override
    public void usePower() {  
        effectStrategy.executeEffect();      
    }
}
