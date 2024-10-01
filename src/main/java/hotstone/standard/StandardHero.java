package hotstone.standard;

import hotstone.framework.Hero;
import hotstone.framework.Player;

public class StandardHero implements Hero {

    public enum powerAbilityActivation {ACTIVE, INACTIVE};

    private int mana = 3; // sets default mana to 3
    private int health = GameConstants.HERO_MAX_HEALTH; // sets default hero health
    private boolean powerAbility = true; // sets default ability of hero to use power to true
    private Player owner; // owner of hero - constructor method
    private String heroType; // type of the hero
    private String description;

    public StandardHero(Player owner, String type, String description) {
        this.owner = owner;
        this.heroType = type;
        this.description = description;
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
        return this.heroType;
    }
    
    // Getter method - gets owner of hero
    @Override
    public Player getOwner() {
        return this.owner;
    }
    
    // Getter method - gets effect description
     @Override
    public String getEffectDescription() {
        return this.description;
    }

    // returns if hero can use power (boolean)
    @Override
    public boolean canUsePower() {
        return this.powerAbility;
    }
    
    // Setter method - sets power ability to true or false
    public void setPowerAbility(powerAbilityActivation AbilityStatus) {
        
        if (AbilityStatus == powerAbilityActivation.ACTIVE) {this.powerAbility = true;}

        else if (AbilityStatus == powerAbilityActivation.INACTIVE) {this.powerAbility = false;}
    }
}
