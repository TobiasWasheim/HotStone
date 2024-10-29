package hotstone.variants.HeroStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.standard.GameConstants;

public class ItalianChefHeroStrategy implements HeroStrategy{

    private final IndexStrategy heroPowerIndexStrategy;
    private final EffectStrategy effectStrategy;

    public ItalianChefHeroStrategy(EffectStrategy effectStrategy, IndexStrategy heroPowerIndexStrategy) {
        this.heroPowerIndexStrategy = heroPowerIndexStrategy;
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
