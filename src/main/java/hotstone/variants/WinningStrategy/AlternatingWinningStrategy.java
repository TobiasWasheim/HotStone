package hotstone.variants.WinningStrategy;

import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;

public class AlternatingWinningStrategy implements WinningStrategy {
    private WinningStrategy healthZeroWinningStrategy, fieldEmptyWinningStrategy, currentStrategy;


    public AlternatingWinningStrategy(WinningStrategy healthZeroWinningStrategy, WinningStrategy fieldEmptyWinningStrategy) {
        this.healthZeroWinningStrategy = healthZeroWinningStrategy;
        this.fieldEmptyWinningStrategy = fieldEmptyWinningStrategy;
        this.currentStrategy = null;
    }

    @Override
    public Player getWinner(Game game) {
        if(game.getTurnNumber()>=12){
            this.currentStrategy = this.healthZeroWinningStrategy;
        }
        else{
            this.currentStrategy = this.fieldEmptyWinningStrategy;
        }
        return this.currentStrategy.getWinner(game);
    }

}
