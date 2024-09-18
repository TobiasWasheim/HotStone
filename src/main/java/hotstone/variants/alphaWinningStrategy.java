package hotstone.variants;

import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;

public class alphaWinningStrategy implements WinningStrategy{

    private final Game game;

    public alphaWinningStrategy(Game game) {
       this.game = game; 
    }

    @Override
    public Player getWinner() {
        // After turn 4 Findus is automatically the winner
        if (game.getTurnNumber()>=8) {return Player.FINDUS;}
        
        // If any player's hero goes to or below 0 health, the other player should win
        if (game.getHero(Player.FINDUS).getHealth() <= 0) {return Player.PEDDERSEN;}
        if (game.getHero(Player.PEDDERSEN).getHealth() <= 0) {return Player.FINDUS;}

        // return null of the winner is not found yet
        return null;
    }

}
