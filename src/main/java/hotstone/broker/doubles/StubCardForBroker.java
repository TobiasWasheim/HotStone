package hotstone.broker.doubles;

import frds.broker.Servant;
import hotstone.framework.Card;
import hotstone.framework.Player;

public class StubCardForBroker implements Card, Servant{

    @Override
    public String getName() {
        return "Alice";
    }

    @Override
    public int getManaCost() {
        return 136;
    }

    @Override
    public int getAttack() {
        return 285;
    }

    @Override
    public int getHealth() {
        return 2024;
    }

    @Override
    public boolean isActive() {
        return false;
    }

    @Override
    public Player getOwner() {
        return Player.PEDDERSEN;
    }

    @Override
    public String getEffectDescription() {
        return "Quantum tunneling";
    }

    @Override
    public String getId() {
        return "Fake-ID";
    }


}