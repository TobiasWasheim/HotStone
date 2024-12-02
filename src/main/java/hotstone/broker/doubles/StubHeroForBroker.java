package hotstone.broker.doubles;

import frds.broker.Servant;
import hotstone.framework.Hero;
import hotstone.framework.Player;

public class StubHeroForBroker implements Hero, Servant{

    @Override
    public int getMana() {
        return 42;
    }

    @Override
    public int getHealth() {
        return 137;
    }

    @Override
    public boolean canUsePower() {
        return true;
    }

    @Override
    public String getType() {
        return "Hello World";
  }

    @Override
    public Player getOwner() {
        return Player.FINDUS;
    }

    @Override
    public String getEffectDescription() {
        return "Entanglement";
    }

    @Override
    public String getId() {
        return "Fake-ID";
    }

}
