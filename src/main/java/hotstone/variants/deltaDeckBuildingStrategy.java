package hotstone.variants;

import java.util.ArrayList;
import java.util.Random;

import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.standard.StandardHotStoneGame;

public class deltaDeckBuildingStrategy implements DeckBuildingStrategy {

    @Override
    public ArrayList<Card> buildDeck(Game game, Player who) {
        
        StandardHotStoneGame stdGame = (StandardHotStoneGame) game;
        Random random = new Random();

        ArrayList<Card> deck = new ArrayList<Card>();
        ArrayList<Card> helperDeck = new ArrayList<Card>();
        for (int i = 0; i < 2; i++) {
            helperDeck.add(stdGame.makeCard("Brown Rice", 1, 1, 2, who));
            helperDeck.add(stdGame.makeCard("French Fries", 1, 2, 1, who));
        }

        int index = random.nextInt(0,helperDeck.size());

        // deck.add(helperDeck.remove(index));

        for (int i = 0; i < 2; i++) {
            helperDeck.add(stdGame.makeCard("Green Salad", 2, 2, 3, who));
            helperDeck.add(stdGame.makeCard("Tomato Salad", 2, 3, 2, who));
        }



        index = random.nextInt(0,helperDeck.size());
        // deck.add(helperDeck.remove(index));

        for (int i = 0; i < 2; i++) {
            helperDeck.add(stdGame.makeCard("Poke Bowl", 3, 2, 4, who));
            helperDeck.add(stdGame.makeCard("Pumpkin Soup", 4, 2, 7, who));
            helperDeck.add(stdGame.makeCard("Noodle Soup", 4, 5, 3, who));
        }

        index = random.nextInt(0,helperDeck.size());
        // deck.add(helperDeck.remove(index));

        for (int i = 0; i < 2; i++) {
            helperDeck.add(stdGame.makeCard("Spring Rolls", 5, 3, 7, who));
            helperDeck.add(stdGame.makeCard("Baked Salmon", 5, 8, 2, who));
        }

        return helperDeck;
        
        // while (!helperDeck.isEmpty()) {
        //     index = random.nextInt(0,helperDeck.size());
        //     deck.add(helperDeck.remove(index));
        // }
        // return deck;
    }

}
