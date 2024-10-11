package hotstone.variants.HeroStrategy;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.GameEffectsStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;

public class ThaiChefHeroStrategy implements HeroStrategy{

    private Player owner;
    private ArrayList<Card> ownerField;
    private ArrayList<Card> enemyField;

    @Override
    public String getType() {
        return GameConstants.THAI_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Deal 2 damage to opponent hero";
    }

    @Override
    public void usePower(GameEffectsStrategy effectsStrategy) {
        effectsStrategy.adjustHeroHealth(Player.computeOpponent(owner), -2);
    }

    @Override
    public void setGameState(Player owner, ArrayList<Card> ownerField, ArrayList<Card> enemyField) {
        this.owner = owner;
        this.ownerField = ownerField;
        this.enemyField = enemyField;
    }
    
}
