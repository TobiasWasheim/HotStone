package hotstone.variants.HeroStrategy;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.HeroPowerIndexStrategy;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;

public class FrenchChefHeroStrategy implements HeroStrategy{

    private final HeroPowerIndexStrategy heroPowerIndexStrategy;

    public FrenchChefHeroStrategy(HeroPowerIndexStrategy heroPowerIndexStrategy) {
        this.heroPowerIndexStrategy = heroPowerIndexStrategy;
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
        int fieldSize = stdGame.getFieldSize(player);

        boolean targetMinionAvaliable = fieldSize > 0;

        if(!targetMinionAvaliable){return;}

        executePower(fieldSize, stdGame, player);
    }

    private void executePower(int fieldSize, StandardGame stdGame, Player player) {  
        int index = this.heroPowerIndexStrategy.getIndex(fieldSize);

        // execute power on card
        Card card = stdGame.getCardInField(player, index);
        stdGame.adjustCardHealth(card, -2);
    }
}
