package hotstone.standard;

import hotstone.framework.Hero;
import hotstone.framework.Player;

public class StandardHotStoneHero implements Hero {


    private int mana;
    private boolean powerAbility;

    public StandardHotStoneHero() {
        this.mana = 3;
        this.powerAbility = true;
    }

    public void resetPower() {
        this.powerAbility = true;
    }

    
    public void setMana(int value) {
        this.mana = value;
    }

    public void spendMana(int value) {
        this.mana -= value;
    }

    @Override
    public int getMana() {
        return this.mana;
    }

    @Override
    public int getHealth() {
        return 21;
        // Fake-it=
    }

    @Override
    public boolean canUsePower() {
        if (this.powerAbility) {
            this.powerAbility = false;
            return true;
        }
        return false;
    }

    @Override
    public String getType() {
        return GameConstants.BABY_HERO_TYPE;
    }

    @Override
    public Player getOwner() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getOwner'");
    }

    @Override
    public String getEffectDescription() {
        // FAKE-IT
        return "Cute";
    }

}
