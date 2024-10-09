package hotstone.variants.IndexStrategy;

import java.util.Random;

import hotstone.framework.IndexStrategy;

public class RandomIndexStrategy implements IndexStrategy {

    @Override
    public int getIndex(int bound) {
        Random value = new Random();
        return value.nextInt(0,bound);  
    }

}
