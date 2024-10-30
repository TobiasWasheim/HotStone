package hotstone.variants.DeckBuildingStrategy;

import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;

public class SpanishDeckBuildingStrategy implements DeckBuildingStrategy {

    @Override
    public ArrayList<Card> buildDeck(StandardGame game, Player who) {
        ArrayList<Card> deck = new ArrayList<>();

        deck.add(game.makeCard(GameConstants.UNO_CARD, 1, 1, 1, who, null));
        deck.add(game.makeCard(GameConstants.DOS_CARD, 2, 2, 2, who, null));
        deck.add(game.makeCard(GameConstants.TRES_CARD, 3,3,3, who, null));
        deck.add(game.makeCard(GameConstants.CUATRO_CARD, 2,3,1, who, null));
        deck.add(game.makeCard(GameConstants.CINCO_CARD, 3,5,1, who, null));
        deck.add(game.makeCard(GameConstants.SEIS_CARD, 2,1,3, who, null));
        deck.add(game.makeCard(GameConstants.SIETE_CARD,3,2,4, who, null));

        return deck;
    }

}
