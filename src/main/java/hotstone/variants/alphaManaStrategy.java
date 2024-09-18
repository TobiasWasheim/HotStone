package hotstone.variants;

import hotstone.framework.Game;
import hotstone.framework.ManaStrategy;

public class alphaManaStrategy implements ManaStrategy{

    private Game game;

    public alphaManaStrategy(Game game) {
        this.game = game;
    }

    @Override
    public int manaProduction() {
        return 3;
    }

}
