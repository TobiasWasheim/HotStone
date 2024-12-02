package hotstone.broker.client;

import frds.broker.ClientProxy;
import frds.broker.Requestor;
import hotstone.broker.common.OperationNames;
import hotstone.framework.Card;
import hotstone.framework.Player;

public class CardClientProxy implements Card, ClientProxy{
    private Requestor requester;
    private String objectID;

    public CardClientProxy(Requestor requestor, String objectID) {
        this.requester = requestor;
        this.objectID = objectID;
    }

    @Override
    public String getName() {
        String name = requester.sendRequestAndAwaitReply(objectID, 
                              OperationNames.CARD_GET_NAME, String.class);
        return name;
    }

    @Override
    public int getManaCost() {
        int manaCost = requester.sendRequestAndAwaitReply(objectID, 
                              OperationNames.CARD_GET_MANA_COST, Integer.class);
        return manaCost;
    }

    @Override
    public int getAttack() {
        int attack = requester.sendRequestAndAwaitReply(objectID, 
                              OperationNames.CARD_GET_ATTACK, Integer.class);
        return attack;
    }

    @Override
    public int getHealth() {
        int health = requester.sendRequestAndAwaitReply(objectID, 
                            OperationNames.CARD_GET_HEALTH, Integer.class);
        return health;
    }

    @Override
    public boolean isActive() {
        boolean active = requester.sendRequestAndAwaitReply(objectID, 
                            OperationNames.CARD_IS_ACTIVE, boolean.class);
        return active;
    }

    @Override
    public Player getOwner() {
        Player owner = requester.sendRequestAndAwaitReply(objectID,
                                OperationNames.CARD_GET_OWNER, Player.class);
        return owner;
    }

    @Override
    public String getEffectDescription() {
        String effectDescription = requester.sendRequestAndAwaitReply(objectID, 
                                    OperationNames.CARD_GET_EFFECT_DESCRIPTION, String.class);
        return effectDescription;
    }

    @Override
    public String getId() {
        return objectID;
    }
}