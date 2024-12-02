package hotstone.broker.client;

import frds.broker.ClientProxy;
import frds.broker.Requestor;
import hotstone.broker.common.OperationNames;
import hotstone.framework.Hero;
import hotstone.framework.Player;

public class HeroClientProxy implements Hero, ClientProxy{
    private final Requestor requester;
    private final String objectID;

    public HeroClientProxy(Requestor requestor, String objectID) {
        this.requester = requestor;
        this.objectID = objectID;
    }

    @Override
    public int getMana() {
        int mana = requester.sendRequestAndAwaitReply(objectID, OperationNames.HERO_GET_MANA, Integer.class);
        return mana;
    }

    @Override
    public int getHealth() {
        int health = requester.sendRequestAndAwaitReply(objectID, OperationNames.HERO_GET_HEALTH, Integer.class);
        return health;
    }

    @Override
    public boolean canUsePower() {
        boolean canUsePower = requester.sendRequestAndAwaitReply(objectID, OperationNames.HERO_CAN_USE_POWER, boolean.class);
        return canUsePower;
    }

    @Override
    public String getType() {
        String type = requester.sendRequestAndAwaitReply(objectID, OperationNames.HERO_GET_TYPE, String.class);
        return type;
    }

    @Override
    public Player getOwner() {
        Player owner = requester.sendRequestAndAwaitReply(objectID, OperationNames.HERO_GET_OWNER, Player.class);
        return owner;
    }

    @Override
    public String getEffectDescription() {
        String effectDescription = requester.sendRequestAndAwaitReply(objectID, OperationNames.HERO_GET_EFFECT_DESCRIPTION, String.class);
        return effectDescription;
    }

    @Override
    public String getId() {
        return objectID;
    }

}
