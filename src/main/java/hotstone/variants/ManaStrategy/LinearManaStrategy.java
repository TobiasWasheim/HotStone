package hotstone.variants.ManaStrategy;

import hotstone.framework.ManaStrategy;

public class LinearManaStrategy implements ManaStrategy {

    @Override
    public int manaProduction(int turnNumber) {
        int mana = (int) Math.ceil( (double) (turnNumber+1)/2);
        return Math.min(mana,7);
    }

}
