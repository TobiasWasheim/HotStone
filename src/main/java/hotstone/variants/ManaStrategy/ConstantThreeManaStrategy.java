package hotstone.variants.ManaStrategy;

import hotstone.framework.ManaStrategy;

public class ConstantThreeManaStrategy implements ManaStrategy{

    @Override
    public int manaProduction(int turnNumber) {
        return 3;
    }

}
