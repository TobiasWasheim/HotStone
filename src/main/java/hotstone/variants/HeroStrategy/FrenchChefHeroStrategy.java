package hotstone.variants.HeroStrategy;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.GameEffectsStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;

public class FrenchChefHeroStrategy implements HeroStrategy{

    private final IndexStrategy heroPowerIndexStrategy;
    private Player owner;
    private ArrayList<Card> ownerField;
    private ArrayList<Card> enemyField;

    public FrenchChefHeroStrategy(IndexStrategy heroPowerIndexStrategy) {
        this.heroPowerIndexStrategy = heroPowerIndexStrategy;
    }

    @Override
    public String getType() {
        return GameConstants.FRENCH_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Deal 2 damage to opponent.";
        }

    @Override
    public void usePower(GameEffectsStrategy effectsStrategy) {
        boolean targetMinionAvaliable = enemyField.size() > 0;
        if(!targetMinionAvaliable){return;}

        int bound = enemyField.size();
        int index = heroPowerIndexStrategy.getIndex(bound);

        effectsStrategy.adjustMinionHealth(enemyField.get(index), -2);
    }

    @Override
    public void setGameState(Player owner, ArrayList<Card> ownerField, ArrayList<Card> enemyField) {
        this.owner = owner;
        this.ownerField = ownerField;
        this.enemyField = enemyField;
    }
}
