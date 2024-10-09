package hotstone.testClasses;

import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;

public class SpyGame implements MutableGame{
    private String lastCall = "";

    @Override
    public void adjustHeroHealth(Player player, int amount) {
        lastCall = String.format("adjustHeroHealth(%s,%s)",player.toString(),amount);
    }

    @Override
    public void adjustCardHealth(Card card, int amount) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void adjustCardAttack(Card card, int amount) {
        lastCall = String.format("adjustCardAttack(%s,%s)",card.getName(),amount);
    }

    @Override
    public void adjustHealthOf(Card card, int amount) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void deactivateCard(Card card) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void removeCardFromFieldIfDead(Card card) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void activateCardsInFieldFor(Player who) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void drawCardFor(Player who) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void increaseTurnNumberBy(int value) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void resetHeroPowerFor(Player who) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void resetManaFor(Player who) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void removeCardFromHand(Player who, Card card) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void changeAvailableManaFor(Player who, Card card) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void addCardToField(Player who, Card card, int index) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String lastCall(){
        return lastCall;
    }
}
