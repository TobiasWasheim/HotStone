package hotstone.variants.WinningStrategy;

import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;

public class HealthZeroWinningStrategy implements WinningStrategy{

    @Override
    public Player getWinner(Game game) {
        // If any player's hero goes to or below 0 health, the other player should win
        if (game.getHero(Player.FINDUS).getHealth() <= 0) {return Player.PEDDERSEN;}
        if (game.getHero(Player.PEDDERSEN).getHealth() <= 0) {return Player.FINDUS;}

        // return null of the winner is not found yet
        return null;
    }

}
