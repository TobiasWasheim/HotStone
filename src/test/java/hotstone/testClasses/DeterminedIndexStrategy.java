package hotstone.testClasses;

import hotstone.framework.IndexStrategy;

public class DeterminedIndexStrategy implements IndexStrategy{

    private int value;

    @Override
    public int getIndex(int bound) {
        return this.value;
    }

    public void setIndex(int value) {
        this.value = value;
    }
}
