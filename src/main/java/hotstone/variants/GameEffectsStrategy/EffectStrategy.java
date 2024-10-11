package hotstone.variants.GameEffectsStrategy;

import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;
import hotstone.standard.StandardGame;

public class EffectStrategy implements hotstone.framework.GameEffectsStrategy{

    private final MutableGame game;

    public EffectStrategy(MutableGame game) {
        this.game = game;
    }


    @Override
    public void adjustMinionAttack(Card card, int amount) {
        game.adjustCardAttack(card, amount);
    }

    @Override
    public void adjustMinionHealth(Card card, int amount) {
        game.adjustCardHealth(card, amount);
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
    public void summonMinion(Player who, String cardName, int mana, int attack, int health, Player owner, String description) {
        StandardGame stdGame = (StandardGame) game;
        Card card = stdGame.makeCard(cardName, mana, attack, health, owner, description);
        stdGame.playCard(who, card, 0);
    }

}
