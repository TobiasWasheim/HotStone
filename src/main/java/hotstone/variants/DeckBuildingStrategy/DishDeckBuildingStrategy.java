package hotstone.variants.DeckBuildingStrategy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import java.util.Random;

import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;

public class DishDeckBuildingStrategy implements DeckBuildingStrategy {

    private Card deckBuildingStream(ArrayList<Card> deck, int mana) {
        Collections.shuffle(deck);
        Card randomCard = deck.stream()
                                .filter(card -> card.getManaCost() <= mana)
                                .findFirst()
                                .orElse(null);
        return randomCard;
    }

    private ArrayList<Card> initializeDeck(StandardGame stdGame, Player who){
        ArrayList<Card> deck = new ArrayList<Card>();
        for (int i = 0; i < 2; i++) {
            deck.add(stdGame.makeCard("Brown Rice", 1, 1, 2, who, null));
            deck.add(stdGame.makeCard("French Fries", 1, 2, 1, who, null));
            deck.add(stdGame.makeCard("Green Salad", 2, 2, 3, who, null));
            deck.add(stdGame.makeCard("Tomato Salad", 2, 3, 2, who, null));
            deck.add(stdGame.makeCard("Poke Bowl", 3, 2, 4, who, null));
            deck.add(stdGame.makeCard("Pumpkin Soup", 4, 2, 7, who, null));
            deck.add(stdGame.makeCard("Noodle Soup", 4, 5, 3, who, null));
            deck.add(stdGame.makeCard("Spring Rolls", 5, 3, 7, who, null));
            deck.add(stdGame.makeCard("Baked Salmon", 5, 8, 2, who, null));
        }
        return deck;
    }

    @Override
    public ArrayList<Card> buildDeck(StandardGame game, Player who) {
        // StandardGame stdGame = (StandardGame) game;
        ArrayList<Card> initialDeck = initializeDeck(game, who);
        ArrayList<Card> deck = new ArrayList<Card>();

        // for the three first cards in deck, get a random card from deckBuildingStream
        for (int i = 0; i < 3; i++){
            int manaMax = (int) Math.pow(2, i); // maximum mana values are 1, 2, 4
            Card card = deckBuildingStream(initialDeck, manaMax);
            deck.add(card);
            initialDeck.remove(card);
        }
        // add the rest of the initial deck
        deck.addAll(initialDeck);
        return deck;
    }

}
