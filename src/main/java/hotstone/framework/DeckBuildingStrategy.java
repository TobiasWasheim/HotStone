package hotstone.framework;

import java.util.ArrayList;

public interface DeckBuildingStrategy {

    ArrayList<Card> buildDeck(Game game, Player who);
}
