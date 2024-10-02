package hotstone.variants.HeroPowerIndexStrategy;

import hotstone.framework.HeroPowerIndexStrategy;

public class DeterminedHeroPowerIndexStrategy implements HeroPowerIndexStrategy{

    private int value;

    @Override
    public int getIndex(int bound) {
        return this.value;
    }

    public void setIndex(int value) {
        this.value = value;
    }
}
