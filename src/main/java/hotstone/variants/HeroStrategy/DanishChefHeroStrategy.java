package hotstone.variants.HeroStrategy;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.GameEffectsStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;

public class DanishChefHeroStrategy implements HeroStrategy {

    private Player owner;
    private ArrayList<Card> ownerField;
    private ArrayList<Card> enemyField;

    public DanishChefHeroStrategy() {
        this.owner = null;
        this.ownerField = null;
        this.enemyField = null;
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
    public void usePower(GameEffectsStrategy effectsStrategy) {
        effectsStrategy.summonMinion(this.owner, "Sovs", 1, 1, 1, this.owner, null);
    }
    
    @Override
    public void setGameState(Player owner, ArrayList<Card> ownerField, ArrayList<Card> enemyField) {
        this.owner = owner;
        this.ownerField = ownerField;
        this.enemyField = enemyField;
    }
}
