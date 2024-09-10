package hotstone.standard;

import hotstone.framework.Hero;
import hotstone.framework.Player;

public class StandardHotStoneHero implements Hero {


    private int mana;

    public StandardHotStoneHero() {
        this.mana = 3;
    }

    
    public void setMana(int value) {
        this.mana = value;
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'canUsePower'");
    }

    @Override
    public String getType() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getType'");
    }

    @Override
    public Player getOwner() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getOwner'");
    }

    @Override
    public String getEffectDescription() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEffectDescription'");
    }

}
