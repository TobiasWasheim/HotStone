package hotstone.standard;

import hotstone.framework.Card;
import hotstone.framework.Player;

public class StandardHotStoneCard implements Card {

    private String name;
    private int manaCost;
    private int attack;
    private int health;
    private Player owner;

    public StandardHotStoneCard(String name, int manaCost, int attack, int health, Player owner){
        this.name=name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health; 
        this.owner = owner;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getManaCost() {
        return this.manaCost;
    }

    @Override
    public int getAttack() {
        return this.attack;
    }

    @Override
    public int getHealth() {
        return this.health;
    }

    public void adjustHealth(int value) {
        this.health += value;
    }

    @Override
    public boolean isActive() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isActive'");
    }

    @Override
    public Player getOwner() {
        return this.owner;
    }

    @Override
    public String getEffectDescription() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEffectDescription'");
    }
    
}
