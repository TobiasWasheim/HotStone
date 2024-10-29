package hotstone.variants.HeroStrategy;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.HeroStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;

public class ItalianChefHeroStrategy implements HeroStrategy{

    private final IndexStrategy heroPowerIndexStrategy;
    private Player owner;
    private ArrayList<Card> ownerField;
    private ArrayList<Card> enemyField;

    public ItalianChefHeroStrategy(IndexStrategy heroPowerIndexStrategy) {
        this.heroPowerIndexStrategy = heroPowerIndexStrategy;
    }


    @Override
    public String getType() {
        return GameConstants.ITALIAN_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Add 2 attack to minion.";
    }

    @Override
    public void usePower() {
    }


}
