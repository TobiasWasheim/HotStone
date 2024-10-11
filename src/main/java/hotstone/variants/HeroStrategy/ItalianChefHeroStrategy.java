package hotstone.variants.HeroStrategy;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.GameEffectsStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;

public class ItalianChefHeroStrategy implements HeroStrategy{

    private final IndexStrategy heroPowerIndexStrategy;
    private Player owner;
    private ArrayList<Card> ownerField;
    private ArrayList<Card> enemyField;

    public ItalianChefHeroStrategy(IndexStrategy heroPowerIndexStrategy) {
        this.heroPowerIndexStrategy = heroPowerIndexStrategy;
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
    public void usePower(GameEffectsStrategy effectsStrategy) {
        boolean targetMinionAvaliable = ownerField.size() > 0;

        if(!targetMinionAvaliable){return;}
        
        int bound = enemyField.size();
        int index = heroPowerIndexStrategy.getIndex(bound);

        effectsStrategy.adjustMinionAttack(ownerField.get(index), 2);
    }

    @Override
    public void setGameState(Player owner, ArrayList<Card> ownerField, ArrayList<Card> enemyField) {
        this.owner = owner;
        this.ownerField = ownerField;
        this.enemyField = enemyField;
    }

}
