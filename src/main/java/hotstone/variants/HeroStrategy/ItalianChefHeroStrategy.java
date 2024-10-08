package hotstone.variants.HeroStrategy;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.HeroPowerIndexStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;

public class ItalianChefHeroStrategy implements HeroStrategy{

    private final HeroPowerIndexStrategy heroPowerIndexStrategy;

    public ItalianChefHeroStrategy(HeroPowerIndexStrategy heroPowerIndexStrategy) {
        this.heroPowerIndexStrategy = heroPowerIndexStrategy;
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
        int fieldSize = stdGame.getFieldSize(player);

        boolean targetMinionAvaliable = fieldSize > 0;

        if(!targetMinionAvaliable){return;}

        executePower(fieldSize, stdGame, player);
    }

    private void executePower(int fieldSize, StandardGame stdGame, Player player) {
        int index = this.heroPowerIndexStrategy.getIndex(fieldSize);

        // execute power on card
        Card card = stdGame.getCardInField(player, index);
        stdGame.adjustCardAttack(card, 2);
    }

}
