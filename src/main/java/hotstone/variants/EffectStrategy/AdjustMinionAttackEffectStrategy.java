package hotstone.variants.EffectStrategy;

import hotstone.framework.Card;
import hotstone.framework.EffectStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;

public class AdjustMinionAttackEffectStrategy implements EffectStrategy{

    public enum PlayerTarget {SELF, OPPONENT};

    private MutableGame game;
    private int value;
    private PlayerTarget playerTarget;
    private IndexStrategy indexStrategy;


    public AdjustMinionAttackEffectStrategy(MutableGame game, PlayerTarget playerTarget, 
                                            int value, IndexStrategy indexStrategy) 
    {
        this.game = game;
        this.value = value;
        this.playerTarget = playerTarget;
        this.indexStrategy = indexStrategy;
    }

    @Override
    public void executeEffect() {
        Player player = game.getPlayerInTurn();


        if (playerTarget == PlayerTarget.SELF) {
            Player who = player;
            int index = indexStrategy.getIndex(game.getFieldSize(who));
            Card card = game.getCardInField(who, index);
            game.adjustCardAttack(card, value);

        } else if (playerTarget == PlayerTarget.OPPONENT) {
            Player who = Player.computeOpponent(player);
            int index = indexStrategy.getIndex(game.getFieldSize(who));
            Card card = game.getCardInField(who, index);
            game.adjustCardAttack(card, value);
        } 
        
    }

    
}
