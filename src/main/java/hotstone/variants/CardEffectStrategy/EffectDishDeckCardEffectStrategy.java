package hotstone.variants.CardEffectStrategy;

import java.util.ArrayList;
import java.util.HashMap;

import hotstone.framework.Card;
import hotstone.framework.CardEffectStrategy;
import hotstone.framework.GameEffectsStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;

public class EffectDishDeckCardEffectStrategy implements CardEffectStrategy{

    private final GameEffectsStrategy effectsStrategy;
    private final IndexStrategy indexStrategy;
    private final HashMap<String, Runnable> effectMap;
    private Player owner;
    private ArrayList<Card> ownerField;
    private ArrayList<Card> enemyField;


    public EffectDishDeckCardEffectStrategy(GameEffectsStrategy effectsStrategy, IndexStrategy indexStrategy) {
        this.indexStrategy = indexStrategy;     
        this.effectsStrategy = effectsStrategy;   
        this.effectMap = new HashMap<>();
        effectMap.put("Brown Rice", () -> this.executeBrownRice());
        effectMap.put("Tomato Salad", () -> this.executeTomatoSalad());
        effectMap.put("Poke Bowl",() -> this.executePokeBowl());
        effectMap.put("Noodle Soup", () -> this.executeNoodleSoup());
        effectMap.put("Spring Rolls", () -> this.executeSpringRolls());
        effectMap.put("Baked Salmon", () -> this.executeBakedSalmon());
        this.owner = null;
        this.ownerField = null;
        this.enemyField = null;
    }

    @Override
    public void executeCardEffect(Card card) {
        if (!effectMap.keySet().contains(card.getName())) {return;}
        effectMap.get(card.getName()).run();
    }

    public void executeBrownRice() {
        effectsStrategy.adjustHeroHealth(Player.computeOpponent(this.owner), -1);
    }

    public void executeTomatoSalad() {
        boolean targetMinionAvaliable = ownerField.size() > 0;
        if(!targetMinionAvaliable){return;}
        
        int bound = ownerField.size();
        int index = indexStrategy.getIndex(bound);

        effectsStrategy.adjustMinionAttack(ownerField.get(index), 1);
    }

    public void executePokeBowl(){
        effectsStrategy.adjustHeroHealth(this.owner, 2);
    }

    public void executeNoodleSoup() {
        effectsStrategy.drawCards(this.owner, 1);
    }

    public void executeSpringRolls() {
    boolean targetMinionAvaliable = enemyField.size() > 0;
        if(!targetMinionAvaliable){return;}

        int bound = enemyField.size();
        int index = indexStrategy.getIndex(bound);

        effectsStrategy.destroyMinion(enemyField.get(index));
    }

    public void executeBakedSalmon() {
        boolean targetMinionAvaliable = enemyField.size() > 0;
        if(!targetMinionAvaliable){return;}

        int bound = enemyField.size();
        int index = indexStrategy.getIndex(bound);

        effectsStrategy.adjustMinionAttack(enemyField.get(index), 2);
    }

    public void setGameState(Player owner, ArrayList<Card> ownerField, ArrayList<Card> enemyField) {
        this.owner = owner;
        this.ownerField = ownerField;
        this.enemyField = enemyField;
    }
}