package hotstone.standard;

import java.util.UUID;

import hotstone.framework.Card;
import hotstone.framework.EffectStrategy;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableCard;
import hotstone.variants.EffectStrategy.NoEffectStrategy;

public class StandardCard implements Card, MutableCard {

    private String name;
    private int manaCost;
    private int attack;
    private int health;
    private Player owner;
    private boolean active = false; // setter and getter methods, default value is cards are inactive
    private String effectDescription;
    private final EffectStrategy effectStrategy;
    private String id;

    public StandardCard(String name, int manaCost, int attack, int health, Player owner, String effectDescription, EffectStrategy effectStrategy){
        this.name=name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health; 
        this.owner = owner;
        this.effectDescription = effectDescription;
        this.effectStrategy = effectStrategy;

        // Create a random ID
        this.id = UUID.randomUUID().toString();
    }

    public StandardCard(String name, int manaCost, int attack, int health, Player owner, String effectDescription){
        this.name=name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health; 
        this.owner = owner;
        this.effectDescription = effectDescription;
        this.effectStrategy = new NoEffectStrategy();

        // Create a random ID
        this.id = UUID.randomUUID().toString();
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
        return effectDescription;
    }

    // Adjusts health of card
    @Override
    public void adjustHealth(int value) {
        this.health += value;
    }

    @Override
    public void adjustAttack(int value) {
        this.attack += value;
    }

    // Make card inactive
    @Override
    public void inactive() {
        this.active = false;
    }

    // Activate card
    @Override
    public void activate() {
        this.active = true;
    }

    // Getter method - returns if card is active or not
    @Override
    public boolean isActive() {
        return this.active;
    }
    @Override
    public void executeEffect() {
        effectStrategy.executeEffect();
    }

    @Override
    public String getId() {
        return id;
    }
}
