package hotstone.standard;

import hotstone.framework.Card;
import hotstone.framework.Player;

public class StandardHotStoneCard implements Card {

    private String name;
    private int manaCost;
    private int attack;
    private int health;
    private Player owner;
    private boolean active;

    public StandardHotStoneCard(String name, int manaCost, int attack, int health, Player owner){
        this.name=name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health; 
        this.owner = owner;
        this.active = false;
    }

    // Getter method - gets name of card
    @Override
    public String getName() {
        return this.name;
    }

    // Getter method - gets manacost of card
    @Override
    public int getManaCost() {
        return this.manaCost;
    }

    // Getter method - gets attackvalue of card
    @Override
    public int getAttack() {
        return this.attack;
    }

    // Getter method - gets health of card
    @Override
    public int getHealth() {
        return this.health;
    }

    // Getter method - gets owner of card
    @Override
    public Player getOwner() { 
        return this.owner;
    }

    // Getter method - gets effect description of card
    @Override
    public String getEffectDescription() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEffectDescription'");
    }

    // Adjusts health of card
    public void adjustHealth(int value) {
        this.health += value;
    }

    // Make card inactive
    public void inactive() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

    @Override
    public boolean isActive() {
        return this.active;
    }
}
