package hotstone.variants.EffectStrategy;

import hotstone.framework.Card;
import hotstone.framework.EffectStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;

public class RemoveMinionEffectStrategy implements EffectStrategy{

    private MutableGame game;
    private PlayerTarget playerTarget;
    private IndexStrategy indexStrategy;


    public RemoveMinionEffectStrategy(MutableGame game, PlayerTarget playerTarget, IndexStrategy indexStrategy) 
    {
        this.game = game;
        this.playerTarget = playerTarget;
        this.indexStrategy = indexStrategy;
    }

    @Override
    public void executeEffect() {
        if (playerTarget == PlayerTarget.SELF) {
            Player who = game.getPlayerInTurn();
            int index = indexStrategy.getIndex(game.getFieldSize(who));
            Card card = game.getCardInField(who, index);
            game.adjustCardHealth(card,-card.getHealth());

        } else if (playerTarget == PlayerTarget.OPPONENT) {
            Player who = Player.computeOpponent(game.getPlayerInTurn());
            int index = indexStrategy.getIndex(game.getFieldSize(who));
            Card card = game.getCardInField(who, index);
            game.adjustCardHealth(card,-card.getHealth());
        } 
    }

}
