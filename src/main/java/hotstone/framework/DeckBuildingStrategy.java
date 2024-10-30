package hotstone.framework;

import java.util.ArrayList;

import hotstone.standard.StandardGame;

public interface DeckBuildingStrategy {

    ArrayList<Card> buildDeck(StandardGame game, Player who);
}
