package hotstone.decorator;

import hotstone.decorator.logDecorator.printLog;
import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.observer.GameObserver;

public class logDecorator implements Game {

    public enum printLog {ON, OFF};

    private final Game game;
    private final printLog logPrint;

    public logDecorator(Game game, printLog printLog){
        this.game = game;
        this.logPrint = printLog;
    }

    @Override
    public Player getPlayerInTurn() {
        return game.getPlayerInTurn();
    }

    @Override
    public Hero getHero(Player who) {
        return game.getHero(who);
    }

    @Override
    public Player getWinner() {
        return game.getWinner();
    }

    @Override
    public int getTurnNumber() {
        return game.getTurnNumber();
    }

    @Override
    public int getDeckSize(Player who) {
        return game.getDeckSize(who);
    }

    @Override
    public Card getCardInHand(Player who, int indexInHand) {
        return game.getCardInHand(who, indexInHand);
    }

    @Override
    public Iterable<? extends Card> getHand(Player who) {
        return game.getHand(who);
    }

    @Override
    public int getHandSize(Player who) {
        return game.getHandSize(who);
    }

    @Override
    public Card getCardInField(Player who, int indexInField) {
        return game.getCardInField(who, indexInField);
    }

    @Override
    public Iterable<? extends Card> getField(Player who) {
        return game.getField(who);
    }

    @Override
    public int getFieldSize(Player who) {
        return game.getFieldSize(who);
    }

    @Override
    public void endTurn() {
        if(this.logPrint == printLog.ON) {System.out.printf("%s ended turn\n",game.getPlayerInTurn());}
        game.endTurn();
    }

    @Override
    public Status playCard(Player who, Card card, int atIndex) {
        Status status = game.playCard(who, card, atIndex);
        if(this.logPrint == printLog.ON && status == Status.OK) {System.out.println(String.format("%s played %s at index %s", who.toString(), card.getName(), atIndex));}
        return status;
    }

    @Override
    public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
        Status status = game.attackCard(playerAttacking, attackingCard, defendingCard);
        if(this.logPrint == printLog.ON && status == Status.OK) {System.out.println(String.format("%s attacked %s with %s", playerAttacking.toString(), attackingCard.getName(), defendingCard.getName()));}
        return status;
    }

    @Override
    public Status attackHero(Player playerAttacking, Card attackingCard) {
        Status status = game.attackHero(playerAttacking, attackingCard);
        if(this.logPrint == printLog.ON && status == Status.OK) {System.out.println(String.format("%s attacked Hero with %s", playerAttacking.toString(), attackingCard.getName()));}
        return status;
    }

    @Override
    public Status usePower(Player who) {
        Status status = game.usePower(who);
        if(this.logPrint == printLog.ON && status == Status.OK) {System.out.println(String.format("%s used Hero Power", who.toString()));}
        return status;
    }

    @Override
    public void addObserver(GameObserver observer) {
        game.addObserver(observer);
    }

}