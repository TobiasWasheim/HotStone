package hotstone.variants;

import hotstone.framework.ManaStrategy;

public class ConstantFiveManaStrategy implements ManaStrategy{

    @Override
    public int manaProduction(int turnNumber) {
        return 5;
    }

}
