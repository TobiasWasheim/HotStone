package hotstone.variants.EffectStrategy;

import hotstone.framework.Card;
import hotstone.framework.EffectStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.standard.StandardGame;

public class SummonCardEffectStrategy implements EffectStrategy{

    private StandardGame game;
    private PlayerTarget playerTarget;
    private final String name;
    private final int attack;
    private final int health;


    public SummonCardEffectStrategy(StandardGame game, PlayerTarget playerTarget, 
                                    String name, int attack, int health) 
    {
        this.game = game;
        this.playerTarget = playerTarget;
        this.name = name;
        this.attack = attack;
        this.health = health;
    }

    @Override
    public void executeEffect() {
        if (playerTarget == PlayerTarget.SELF) {
            Player player = game.getPlayerInTurn();
            Card card = game.makeCard(name, 0, attack, health, player, "");
            Status status = game.playCard(player, card, 0);
            System.out.println(status);
        }
        else if (playerTarget == PlayerTarget.OPPONENT) {
            Player player = Player.computeOpponent(game.getPlayerInTurn());
            Card card = game.makeCard(name, 0, attack, health, player, "");
            game.playCard(player, card, 0);
        }
    }

}
