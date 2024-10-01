package hotstone.TestDoubles;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;

public class ItalianChefStubHeroStrategy implements HeroStrategy{
    private int nextIndex = 0;

    public void setNextIndexUsedInPower(int index){
        nextIndex = index;
    }

    @Override
    public String getType() {
        return GameConstants.ITALIAN_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Add 2 attack to minion.";
    }

    @Override
    public void usePower(Game game) {
        StandardGame stdGame = (StandardGame) game;
        Player player = stdGame.getPlayerInTurn();

        // execute power on card
        Card card = stdGame.getCardInField(player, nextIndex);
        stdGame.adjustCardAttack(card, +2);
    }

}
