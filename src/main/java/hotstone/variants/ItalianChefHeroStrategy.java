package hotstone.variants;

import java.util.Random;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;

public class ItalianChefHeroStrategy implements HeroStrategy{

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
        // generate random index
        Random random = new Random();
        Player player = Player.computeOpponent(stdGame.getPlayerInTurn());
        int fieldSize = stdGame.getFieldSize(player);

        if(fieldSize < 1){return;}

        int index = random.nextInt(0,fieldSize);

        // execute power on card
        Card card = stdGame.getCardInField(player, index);
        stdGame.adjustCardAttack(card, -2);
    }

}
