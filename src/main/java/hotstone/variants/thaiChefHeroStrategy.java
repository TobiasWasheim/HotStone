package hotstone.variants;

import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;

public class ThaiChefHeroStrategy implements HeroStrategy{

    @Override
    public String getType(Game game) {
        return GameConstants.THAI_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription(Game game) {
        return "Deal 2 damage to opponent hero";
    }

    @Override
    public void usePower(Game game) {
        StandardGame stdGame = (StandardGame) game;
        Player opponent = Player.computeOpponent(stdGame.getPlayerInTurn());
        stdGame.adjustHeroHealth(opponent, -2);
        return;
    }
    
}
