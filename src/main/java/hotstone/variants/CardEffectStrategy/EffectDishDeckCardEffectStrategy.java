package hotstone.variants.CardEffectStrategy;

import java.util.ArrayList;
import java.util.HashMap;

import hotstone.framework.Card;
import hotstone.framework.CardEffectStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;

public class EffectDishDeckCardEffectStrategy implements CardEffectStrategy{

    private final MutableGame game;
    private final IndexStrategy indexStrategy;
    private final HashMap<String, Runnable> effectMap;
    private Player owner;
    private ArrayList<Card> ownerField;
    private ArrayList<Card> enemyField;

    public EffectDishDeckCardEffectStrategy(MutableGame game, IndexStrategy indexStrategy) {
        this.indexStrategy = indexStrategy;        
        this.game = game;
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
    public void addAttackToMinion(Card card, int amount) {
        game.adjustCardAttack(card, amount);
    }

    @Override
    public void adjustHeroHealth(Player who, int amount) {
        game.adjustHeroHealth(who, amount);
    }

    @Override
    public void drawCards(Player who, int amount) {
        for (int i = 0; i < amount; i++) {
            game.drawCardFor(who);
        }
    }

    @Override
    public void destroyMinion(Card card) {
        game.adjustCardHealth(card, -card.getHealth());
        game.removeCardFromFieldIfDead(card);
    }

    @Override
    public void executeCardEffect(Card card) {
        if (!effectMap.keySet().contains(card.getName())) {return;}
        effectMap.get(card.getName()).run();
    }

    public void executeBrownRice() {
        adjustHeroHealth(Player.computeOpponent(this.owner), -1);
    }

    public void executeTomatoSalad() {
        int bound = ownerField.size();
        int index = indexStrategy.getIndex(bound);

        addAttackToMinion(ownerField.get(index), 1);
    }

    public void executePokeBowl(){
        adjustHeroHealth(this.owner, 2);
    }

    public void executeNoodleSoup() {
        drawCards(this.owner, 1);
    }

    public void executeSpringRolls() {
        int bound = enemyField.size();
        int index = indexStrategy.getIndex(bound);

        destroyMinion(enemyField.get(index));
    }

    public void executeBakedSalmon() {
        int bound = enemyField.size();
        int index = indexStrategy.getIndex(bound);

        addAttackToMinion(enemyField.get(index), 2);
    }

    public void setGameState(Player owner, ArrayList<Card> ownerField, ArrayList<Card> enemyField) {
        this.owner = owner;
        this.ownerField = ownerField;
        this.enemyField = enemyField;
    }
}