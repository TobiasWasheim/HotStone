package hotstone.variants;

import java.util.ArrayList;
import java.util.Random;

import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;

public class deltaDeckBuildingStrategy implements DeckBuildingStrategy {

    @Override
    public ArrayList<Card> buildDeck(Game game, Player who) {
        
        StandardGame stdGame = (StandardGame) game;
        Random random = new Random();


        // ** has a lot of duplicate code - refactoring next iteration**

        ArrayList<Card> deck = new ArrayList<Card>();
        ArrayList<Card> helperDeck = new ArrayList<Card>();

        // Add the two cards with mana cost 1 to helperdeck

        for (int i = 0; i < 2; i++) {
            helperDeck.add(stdGame.makeCard("Brown Rice", 1, 1, 2, who));
            helperDeck.add(stdGame.makeCard("French Fries", 1, 2, 1, who));
        }

        // add a random card from helperdeck to deck

        int index = random.nextInt(0,helperDeck.size());
        deck.add(helperDeck.remove(index));

        // add the two cards with mana cost 2 to testhelper 

        for (int i = 0; i < 2; i++) {
            helperDeck.add(stdGame.makeCard("Green Salad", 2, 2, 3, who));
            helperDeck.add(stdGame.makeCard("Tomato Salad", 2, 3, 2, who));
        }


        // add a random card from helperdeck to deck

        index = random.nextInt(0,helperDeck.size());
        deck.add(helperDeck.remove(index));

        // add cards that cost 4 mana or less to deckhelper

        for (int i = 0; i < 2; i++) {
            helperDeck.add(stdGame.makeCard("Poke Bowl", 3, 2, 4, who));
            helperDeck.add(stdGame.makeCard("Pumpkin Soup", 4, 2, 7, who));
            helperDeck.add(stdGame.makeCard("Noodle Soup", 4, 5, 3, who));
        }

        // add a random card from helperdeck to deck

        index = random.nextInt(0,helperDeck.size());
        deck.add(helperDeck.remove(index));

        // add the last cards to helperdeck

        for (int i = 0; i < 2; i++) {
            helperDeck.add(stdGame.makeCard("Spring Rolls", 5, 3, 7, who));
            helperDeck.add(stdGame.makeCard("Baked Salmon", 5, 8, 2, who));
        }

        // add the last cards to deck 
        
        while (!helperDeck.isEmpty()) {
            index = random.nextInt(0,helperDeck.size());
            deck.add(helperDeck.remove(index));
        }
        return deck;
    }

}
