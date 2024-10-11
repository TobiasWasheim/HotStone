package hotstone.variants.HeroStrategy;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.GameEffectsStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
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
    public void usePower(GameEffectsStrategy effectsStrategy) {
    }

    @Override
    public void setGameState(Player owner, ArrayList<Card> ownerField, ArrayList<Card> enemyField) {
    }


}
