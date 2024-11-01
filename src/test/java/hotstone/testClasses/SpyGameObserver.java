package hotstone.testClasses;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.observer.GameObserver;

public class SpyGameObserver implements GameObserver {

    private String lastCall = "";
    private ArrayList<String> lastCallList = new ArrayList<>();


    public ArrayList<String> callList() {
        return lastCallList;
    }

    public void resetCallList() {
        lastCallList.clear();
    }

    @Override
    public void onPlayCard(Player who, Card card, int atIndex) {
        lastCall = String.format("onPlayCard(%s,%s,%s)",who.toString(), card.getName(), atIndex);
        lastCallList.add(lastCall);
    }

    @Override
    public void onChangeTurnTo(Player playerBecomingActive) {
        lastCall = String.format("onChangeTurnTo(%s)", playerBecomingActive.toString());
        lastCallList.add(lastCall);
    }

    @Override
    public void onAttackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
        lastCall = String.format("onAttackCard(%s,%s,%s)",
                                    playerAttacking.toString(),
                                    attackingCard.getName(),
                                    defendingCard.getName());
        lastCallList.add(lastCall);
    }

    @Override
    public void onAttackHero(Player playerAttacking, Card attackingCard) {
        lastCall = String.format("onAttackHero(%s,%s)",
                                    playerAttacking.toString(),
                                    attackingCard.getName());
        lastCallList.add(lastCall);
    }

    @Override
    public void onUsePower(Player who) {
        lastCall = String.format("onUsePower(%s)",who.toString());
        lastCallList.add(lastCall);
    }

    @Override
    public void onCardDraw(Player who, Card drawnCard) {
        lastCall = String.format("onCardDraw(%s,%s)",who.toString(),drawnCard.getName());
        lastCallList.add(lastCall);
    }

    @Override
    public void onCardUpdate(Card card) {
        lastCall = String.format("onCardUpdate(%s)",card.getName());
        lastCallList.add(lastCall);
    }

    @Override
    public void onCardRemove(Player who, Card card) {
        lastCall = String.format("onCardRemove(%s,%s)",who.toString(),card.getName());
        lastCallList.add(lastCall);
    }

    @Override
    public void onHeroUpdate(Player who) {
        lastCall = String.format("onHeroUpdate(%s)",who.toString());
        lastCallList.add(lastCall);
    }

    @Override
    public void onGameWon(Player playerWinning) {
        lastCall = String.format("onGameWon(%s)",playerWinning.toString());
        lastCallList.add(lastCall);
    }

}
