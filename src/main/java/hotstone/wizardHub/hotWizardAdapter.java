package hotstone.wizardhub;

import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;
import wizardhub.HotStoneGameTarget;


public class hotWizardAdapter implements HotStoneGameTarget {

    private final MutableGame game;


    public hotWizardAdapter(MutableGame game) {
        this.game = game;
    }

    @Override
    public int getThePlayerInTurn() {
        return playerIndex(game.getPlayerInTurn());
    }

    @Override
    public int getSizeOfField(int playerIndex) {
        return game.getFieldSize(playerIndex(playerIndex));
    }

    @Override
    public void deltaHealthOrRemoveMinion(int playerIndex, int fieldIndex, int healthDelta) {
        
        Card card = game.getCardInField(playerIndex(playerIndex), fieldIndex);
        game.adjustCardHealth(card, healthDelta);
    }

    @Override
    public void deltaAttackMinion(int playerIndex, int fieldIndex, int attackDelta) {
        
        Card card = game.getCardInField(playerIndex(playerIndex), fieldIndex);
        game.adjustCardAttack(card, attackDelta);
    }

    @Override
    public void setTauntCategoryMinion(int playerIndex, int fieldIndex, boolean isTaunt) {}

    @Override
    public void deltaHealthHero(int playerIndex, int healthDelta) {
        
        game.adjustHeroHealth(playerIndex(playerIndex), healthDelta);
    }

    @Override
    public void drawCard(int playerIndex) {
        game.drawCardFor(playerIndex(playerIndex));
    }


    private int playerIndex(Player who) {
        if (who == Player.FINDUS) {return 0;}
        return 1; 
    }

    private Player playerIndex(int playerIndex) {
        if (playerIndex == 0) {return Player.FINDUS;}
        return Player.PEDDERSEN;
    }
}
