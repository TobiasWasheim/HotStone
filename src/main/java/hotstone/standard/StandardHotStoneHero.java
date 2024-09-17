package hotstone.standard;

import hotstone.framework.Hero;
import hotstone.framework.Player;

public class StandardHotStoneHero implements Hero {

    private int mana;
    private int health;
    private boolean powerAbility;
    private Player owner;

    public StandardHotStoneHero(Player owner) {
        this.mana = 3;
        this.health = GameConstants.HERO_MAX_HEALTH;
        this.powerAbility = true;
        this.owner = owner;
    }

    // Setter method - adjust health from a delta value
    public void adjustHealth(int value) {
        this.health += value;
    }

    // Setter method - sets mana
    public void setMana(int value) {
        this.mana = value;
    }
    // Setter method - changes the value of mana by "value" 
    public void spendMana(int value) {
        this.mana -= value;
    }

    // Getter method - gets mana
    @Override
    public int getMana() {
        return this.mana;
    }

    // Getter method - gets health
    @Override
    public int getHealth() {
        return this.health;
    }

    // Getter method - gets type of hero
    @Override
    public String getType() {
        return GameConstants.BABY_HERO_TYPE;
    }
    
    // Getter method - gets owner of hero
    @Override
    public Player getOwner() {
        return this.owner;
    }
    
    // Getter method - gets effect description
     @Override
    public String getEffectDescription() {
        // FAKE-IT
        return "Cute";
    }

    // returns if hero can use power (boolean)
    @Override
    public boolean canUsePower() {
        if (this.powerAbility) {
            this.powerAbility = false;
            return true;
        }
        return false;
    }
    
    // Setter method - sets power ability to true or false
    public void setPowerAbility(boolean status) {
        this.powerAbility = status;
    }
}
