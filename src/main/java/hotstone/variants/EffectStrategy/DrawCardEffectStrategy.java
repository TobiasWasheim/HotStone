package hotstone.variants.EffectStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;

public class DrawCardEffectStrategy implements EffectStrategy {

    private MutableGame game;
    private int amount;


    public DrawCardEffectStrategy(MutableGame game, int amount) 
    {
        this.game = game;
        this.amount = amount;
    }

    @Override
    public void executeEffect() {
        Player who = game.getPlayerInTurn();
        for (int i = 0; i < amount; i++) {
            game.drawCardFor(who);
        }
    }

}
