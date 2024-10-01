package hotstone.TestDoubles;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;

public class FrenchChefStubHeroStrategy implements HeroStrategy{
    int nextIndex = 0;

    public void setNextIndexUsedInPower(int index){
        nextIndex = index;
    }

    @Override
    public String getType() {
        return GameConstants.FRENCH_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Deal 2 damage to opponent.";
    }

    @Override
    public void usePower(Game game) {
        StandardGame stdGame = (StandardGame) game;
        Player player = Player.computeOpponent(stdGame.getPlayerInTurn());
        // execute power on card
        Card card = stdGame.getCardInField(player, nextIndex);
        stdGame.adjustCardHealth(card, -2);
    }
}