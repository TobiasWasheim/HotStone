package hotstone.testClasses;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.observer.GameObserver;
import hotstone.privateinterfaces.MutableGame;
import hotstone.standard.StandardCard;
import hotstone.standard.StandardHero;
import hotstone.variants.EffectStrategy.NoEffectStrategy;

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

    @Override
    public Player getPlayerInTurn() {
        // Fake-it
        return Player.FINDUS;
    }

    @Override
    public Hero getHero(Player who) {
        // Fake-it
        return new StandardHero(Player.FINDUS,"","");
       
    }

    @Override
    public Player getWinner() {
        // Fake-it
        return Player.FINDUS;
    }

    @Override
    public int getTurnNumber() {
        // Fake-it
        return 0;
    }

    @Override
    public int getDeckSize(Player who) {
        // Fake-it
        return 0;
    }

    @Override
    public Card getCardInHand(Player who, int indexInHand) {
        return new StandardCard("", 0, 0, 0, Player.FINDUS, "", new NoEffectStrategy());
    }

    @Override
    public Iterable<? extends Card> getHand(Player who) {
        // Fake-it
        return new ArrayList<Card>();
    }

    @Override
    public int getHandSize(Player who) {
        // Fake-it
        return 0;
    }

    @Override
    public Card getCardInField(Player who, int indexInField) {
        // Fake-it
        return new StandardCard("", 0, 0, 0, Player.FINDUS, "", new NoEffectStrategy());
    }

    @Override
    public Iterable<? extends Card> getField(Player who) {
        // Fake-it
        return new ArrayList<Card>();
    }

    @Override
    public int getFieldSize(Player who) {
        // Fake-it
        return 10;
    }

    @Override
    public void endTurn() {
        // Fake-it
    }

    @Override
    public Status playCard(Player who, Card card, int atIndex) {
        // Fake-it
        return Status.OK;
    }

    @Override
    public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
        // Fake-it
        return Status.OK;
    }

    @Override
    public Status attackHero(Player playerAttacking, Card attackingCard) {
        // Fake-it
        return Status.OK;
    }

    @Override
    public Status usePower(Player who) {
        // Fake-it 
        return Status.OK;
    }

    @Override
    public void addObserver(GameObserver observer) {
    }
}
