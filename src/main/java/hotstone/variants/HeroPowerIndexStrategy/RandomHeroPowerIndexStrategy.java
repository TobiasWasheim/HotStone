package hotstone.variants.HeroPowerIndexStrategy;

import java.util.Random;

import hotstone.framework.HeroPowerIndexStrategy;

public class RandomHeroPowerIndexStrategy implements HeroPowerIndexStrategy {

    @Override
    public int getIndex(int bound) {
        Random value = new Random();
        return value.nextInt(0,bound);  
    }

}
