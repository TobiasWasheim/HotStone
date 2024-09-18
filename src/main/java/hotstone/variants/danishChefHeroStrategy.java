package hotstone.variants;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.HeroStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardHotStoneGame;

public class danishChefHeroStrategy implements HeroStrategy {

    @Override
    public String getType(Game game) {
        return GameConstants.DANISH_CHEF_HERO_TYPE;
    }

    @Override
    public String getEffectDescription(Game game) {
        return "Summon Sovs card";
    }

    @Override
    public void usePower(Game game) {
        StandardHotStoneGame stdGame = (StandardHotStoneGame) game;
        Player player = stdGame.getPlayerInTurn();
        Card sovs = stdGame.makeCard("Sovs", 1, 1, 1, player);
        game.playCard(player, sovs, 0);
        return;
    }
    
}
