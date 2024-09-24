package hotstone.variants;

import hotstone.framework.Game;
import hotstone.framework.ManaStrategy;

public class LinearManaStrategy implements ManaStrategy {

    @Override
    public int manaProduction(Game game) {
        double turnNumber = (double) game.getTurnNumber();
        int mana = (int) Math.ceil((turnNumber+1)/2);
        return Math.min(mana,7);
    }

}
