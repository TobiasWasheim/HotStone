package hotstone.variants.HeroStrategy;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;

public class DanishChefHeroStrategy implements HeroStrategy {

    @Override
    public String getType() {
        return GameConstants.DANISH_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription() {
        return "Summon Sovs card";
    }

    @Override
    public void usePower(Game game) {
        StandardGame stdGame = (StandardGame) game;
        Player player = stdGame.getPlayerInTurn();
        Card sovs = stdGame.makeCard("Sovs", 1, 1, 1, player, null);
        game.playCard(player, sovs, 0);
        return;
    }
    
}
