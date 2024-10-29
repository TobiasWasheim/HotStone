package hotstone.variants.EffectStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;
import hotstone.variants.EffectStrategy.AdjustHeroHealthEffectStrategy.PlayerTarget;

public class AdjustHeroHealthEffectStrategy implements EffectStrategy {

    public enum PlayerTarget {SELF, OPPONENT};

    private MutableGame game;
    private int value;
    private PlayerTarget playerTarget;


    public AdjustHeroHealthEffectStrategy(MutableGame game, PlayerTarget playerTarget, int value) {
        this.game = game;
        this.value = value;
        this.playerTarget = playerTarget;
    }

    @Override
    public void executeEffect() {
        Player player = game.getPlayerInTurn();

        if (playerTarget == PlayerTarget.SELF) {
            Player who = player;
            game.adjustHeroHealth(who, value);
        } else if (playerTarget == PlayerTarget.OPPONENT) {
             Player who = Player.computeOpponent(player);
             game.adjustHeroHealth(who, value);
        } 
    }
}
