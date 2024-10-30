package hotstone.variants.HeroStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.standard.GameConstants;

public class ItalianChefHeroStrategy implements HeroStrategy{

    private final EffectStrategy effectStrategy;

    public ItalianChefHeroStrategy(EffectStrategy effectStrategy) {
        this.effectStrategy = effectStrategy;
    }


    @Override
    public String getType() {
        return GameConstants.ITALIAN_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Add 2 attack to minion.";
    }

    @Override
    public void usePower() {
        effectStrategy.executeEffect();
    }


}
