package hotstone.testClasses;

import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;

public class SpyGame implements MutableGame{
    private String lastCall = "";

    @Override
    public void adjustHeroHealth(Player who, int amount) {
        lastCall = String.format("adjustHeroHealth(%s,%s)",who.toString(),amount);
    }

    @Override
    public void adjustCardHealth(Card card, int amount) {
        lastCall = String.format("adjustCardHealth(%s,%s)", card.getName(), amount);
    }

    @Override
    public void adjustCardAttack(Card card, int amount) {
        lastCall = String.format("adjustCardAttack(%s,%s)",card.getName(),amount);
    }

    @Override
    public void adjustHealthOf(Card card, int amount) {
        // Not implemented
    }

    @Override
    public void deactivateCard(Card card) {
        // Not implemented
    }

    @Override
    public void removeCardFromFieldIfDead(Card card) {
        lastCall = String.format("removeCardFromFieldIfDead(%s)", card.getName());
    }

    @Override
    public void activateCardsInFieldFor(Player who) {
        // Not implemented
    }

    @Override
    public void drawCardFor(Player who) {
        lastCall = String.format("drawCardFor(%s)",who.toString());
    }

    @Override
    public void increaseTurnNumberBy(int value) {
        // Not implemented
    }

    @Override
    public void resetHeroPowerFor(Player who) {
        // Not implemented
    }

    @Override
    public void resetManaFor(Player who) {
        // Not implemented
    }

    @Override
    public void removeCardFromHand(Player who, Card card) {
        // Not implemented
    }

    @Override
    public void changeAvailableManaFor(Player who, Card card) {
        // Not implemented
    }

    @Override
    public void addCardToField(Player who, Card card, int index) {
        // Not implemented
    }

    public String lastCall(){
        return lastCall;
    }
}
