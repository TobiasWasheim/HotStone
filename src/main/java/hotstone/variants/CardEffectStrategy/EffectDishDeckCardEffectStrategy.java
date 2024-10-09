package hotstone.variants.CardEffectStrategy;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.CardEffectStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;

public class EffectDishDeckCardEffectStrategy implements CardEffectStrategy{

    private final MutableGame game;
    private final IndexStrategy indexStrategy;

    public EffectDishDeckCardEffectStrategy(MutableGame game, IndexStrategy indexStrategy) {
        this.indexStrategy = indexStrategy;        
        this.game = game;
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
        
    }

    @Override
    public void destroyRandomMinion(Player who) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void executeBrownRice(Player owner) {
        adjustHeroHealth(Player.computeOpponent(owner), -1);
    }

    public void executeTomatoSalad(ArrayList<Card> field) {
        int bound = field.size();
        int index = indexStrategy.getIndex(bound);

        addAttackToMinion(field.get(index), 1);
    }

}