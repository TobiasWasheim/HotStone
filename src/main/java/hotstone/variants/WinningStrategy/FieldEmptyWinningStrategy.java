package hotstone.variants.WinningStrategy;

import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;

public class FieldEmptyWinningStrategy implements WinningStrategy{

    @Override
    public Player getWinner(Game game) {

        if (game.getTurnNumber() < 6) {
            return null;
        }

        int findusFieldSize = game.getFieldSize(Player.FINDUS);
        int peddersenFieldSize = game.getFieldSize(Player.PEDDERSEN);

        if (findusFieldSize == 0) {
            return Player.PEDDERSEN;
        } else if (peddersenFieldSize == 0) {
            return Player.FINDUS;
        }
        return null;
    }

}
