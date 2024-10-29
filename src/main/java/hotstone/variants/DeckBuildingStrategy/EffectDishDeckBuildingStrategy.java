package hotstone.variants.DeckBuildingStrategy;

import java.util.ArrayList;
import java.util.Collections;

import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
import hotstone.variants.EffectStrategy.AdjustHeroHealthEffectStrategy;
import hotstone.variants.EffectStrategy.AdjustMinionAttackEffectStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.variants.EffectStrategy.DrawCardEffectStrategy;
import hotstone.variants.EffectStrategy.RemoveMinionEffectStrategy;
import hotstone.variants.IndexStrategy.RandomIndexStrategy;

public class EffectDishDeckBuildingStrategy implements DeckBuildingStrategy{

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
            deck.add(stdGame.makeCard("Brown Rice", 1, 1, 2, who, "Deal 1 damage to opponent hero.", 
                                        new AdjustHeroHealthEffectStrategy(stdGame,PlayerTarget.OPPONENT,-1)));
            deck.add(stdGame.makeCard("French Fries", 1, 2, 1, who, null));
            deck.add(stdGame.makeCard("Green Salad", 2, 2, 3, who, null));
            deck.add(stdGame.makeCard("Tomato Salad", 2, 3, 2, who, "Add +1 attack to random minion.",
                                        new AdjustMinionAttackEffectStrategy(stdGame, PlayerTarget.SELF, 1, new RandomIndexStrategy())));
            deck.add(stdGame.makeCard("Poke Bowl", 3, 2, 4, who, "Restore +2 health to hero.",
                                        new AdjustHeroHealthEffectStrategy(stdGame, PlayerTarget.SELF, 2)));
            deck.add(stdGame.makeCard("Pumpkin Soup", 4, 2, 7, who, null));
            deck.add(stdGame.makeCard("Noodle Soup", 4, 5, 3, who, "Draw a card.",
                                        new DrawCardEffectStrategy(stdGame, 1)));
            deck.add(stdGame.makeCard("Spring Rolls", 5, 3, 7, who, "Destroy a random opponent minion.",
                                        new RemoveMinionEffectStrategy(stdGame, PlayerTarget.OPPONENT, new RandomIndexStrategy())));
            deck.add(stdGame.makeCard("Baked Salmon", 5, 8, 2, who, "Add +2 attack to random opponent minion.",
                                        new AdjustMinionAttackEffectStrategy(stdGame, PlayerTarget.OPPONENT, 2, new RandomIndexStrategy())));
        }
        return deck;
    }
    
    @Override
    public ArrayList<Card> buildDeck(Game game, Player who) {
        StandardGame stdGame = (StandardGame) game;
        ArrayList<Card> initialDeck = initializeDeck(stdGame, who);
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
