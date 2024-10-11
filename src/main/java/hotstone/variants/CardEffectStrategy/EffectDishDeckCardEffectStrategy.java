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

    public EffectDishDeckCardEffectStrategy(MutableGame game, IndexStrategy indexStrategy) throws NoSuchMethodException {
        this.indexStrategy = indexStrategy;        
        this.game = game;
        this.effectMap = new HashMap<>();
        // effectMap.put("Brown Rice",() -> executeBrownRice());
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
        game.adjustCardHealth(card, card.getHealth());
        game.removeCardFromFieldIfDead(card);
    }

    @Override
    public void executeCardEffect(Card card) {
        // effectMap.get(card.getName()).run();
    }

    public void executeBrownRice(Player owner) {
        adjustHeroHealth(Player.computeOpponent(owner), -1);
    }

    public void executeTomatoSalad(ArrayList<Card> field) {
        int bound = field.size();
        int index = indexStrategy.getIndex(bound);

        addAttackToMinion(field.get(index), 1);
    }

    public void executePokeBowl(Player owner){
        adjustHeroHealth(owner, 2);
    }

    public void executeNoodleSoup(Player owner) {
        drawCards(owner, 1);
    }

    public void executeSpringRoll(ArrayList<Card> field) {
        int bound = field.size();
        int index = indexStrategy.getIndex(bound);

        destroyMinion(field.get(index));
    }

    public void executeBakedSalmon(ArrayList<Card> field) {
        int bound = field.size();
        int index = indexStrategy.getIndex(bound);

        addAttackToMinion(field.get(index), 2);
    }
}