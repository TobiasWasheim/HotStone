package hotstone.variants;

import hotstone.framework.Game;
import hotstone.framework.ManaStrategy;

public class ConstantFiveManaStrategy implements ManaStrategy{

    @Override
    public int manaProduction(Game game) {
        return 5;
    }

}
