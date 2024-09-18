package hotstone.variants;

import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.standard.GameConstants;

public class thaiChefHeroStrategy implements HeroStrategy{

    @Override
    public String getType(Game game) {
        return GameConstants.THAI_CHEF_HERO_TYPE;
    }
    
}
