/*
 * Copyright (C) 2022-2024. Henrik Bærbak Christensen, Aarhus University.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 *
 * You may obtain a copy of the License at
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package hotstone.standard;

import java.util.ArrayList;
import java.util.HashMap;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
/** This is the 'temporary test stub' in TDD
 * terms: the initial empty but compilable implementation
 * of the game interface.
 *
 * It already includes a bit of FAKE-IT code for the first
 * test case about hand management and player in turn.
 *
 * Start solving the AlphaStone exercise by
 * following the TDD rhythm: pick a one-step-test
 * from your test list, quickly add a test,
 * run it to see it fail, and then modify this
 * implementing class (and supporting classes)
 * to make your test case run. Refactor and repeat.
 *
 * While this is the implementation of Game for
 * the AlphaStone game, you will constantly
 * refactor it over the course of the exercises
 * to become the 'core implementation' which will
 * enable a lot of game variants. This is also
 * why it is not called 'AlphaGame'.
 */

// ny kommentar

// test

public class StandardHotStoneGame implements Game {
  
  // Player turn 
  private int turnNumber;
  
  // Decks of Findus and Peddersen
  private HashMap<Player,ArrayList<Card>> deckMap;

  // Hands of Findus and Peddersen
  private HashMap<Player,ArrayList<Card>> handMap;

  // Field of Findus and Peddersen
  private HashMap<Player,ArrayList<Card>> fieldMap;

  // Heroes of Findus and Peddersen
  private HashMap<Player,Hero> heroMap;


  public StandardHotStoneGame() {
    // Turn number
    this.turnNumber = 0;

    // Peddersen and Findus initial deck at game start (7 cards)

    this.deckMap = new HashMap<>();
    this.handMap = new HashMap<>();
    this.fieldMap = new HashMap<>();
    this.heroMap = new HashMap<>();

    for (Player p : Player.values()) {
        // Add Player -> Hand
        this.handMap.put(p,new ArrayList<>());

        //Add Player -> Deck
        this.deckMap.put(p,new ArrayList<>());

        // Add Player -> Field
        this.fieldMap.put(p,new ArrayList<>());

        // Make Deck with seven cards
        ArrayList<Card> deck = deckMap.get(p);
        deck.add(new StandardHotStoneCard(GameConstants.UNO_CARD, 1, 1, 1, p));
        deck.add(new StandardHotStoneCard(GameConstants.DOS_CARD, 2, 2, 2, p));
        deck.add(new StandardHotStoneCard(GameConstants.TRES_CARD, 3,3,3, p));
        deck.add(new StandardHotStoneCard(GameConstants.CUATRO_CARD, 2,3,1, p));
        deck.add(new StandardHotStoneCard(GameConstants.CINCO_CARD, 3,5,1, p));
        deck.add(new StandardHotStoneCard(GameConstants.SEIS_CARD, 2,1,3, p));
        deck.add(new StandardHotStoneCard(GameConstants.SIETE_CARD,3,2,4, p));

        //Give both players first three cards
        ArrayList<Card> hand = handMap.get(p);
        for (int i = 0; i < 3; i++) {
          hand.add(0,deck.get(0));
          deck.remove(0);
        }

        // Give both players a hero
        heroMap.put(p, new StandardHotStoneHero());
      }
    }


  @Override
  public Player getPlayerInTurn() {
    return Player.values()[this.getTurnNumber()%2];
  } 

  @Override
  public Hero getHero(Player who) {
    Player p = this.getPlayerInTurn();
    return this.heroMap.get(p);
  }

  public int getMana(Player who) {
    Hero hero = this.getHero(who);
    return hero.getMana();
  }

  @Override
  public Player getWinner() {
    return null;
  }

  @Override
  public int getTurnNumber() {
    return this.turnNumber;
  }

  @Override
  public int getDeckSize(Player who) {
    return 0;
  }

  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    ArrayList<Card> hand = handMap.get(who);
    return hand.get(indexInHand);
  }

  @Override
  public Iterable<? extends Card> getHand(Player who) {
    return null;
  }

  @Override
  public int getHandSize(Player who) {
    ArrayList<Card> hand = handMap.get(who);
    return hand.size();
  }


  @Override
  public Card getCardInField(Player who, int indexInField) {
    ArrayList<Card> field = this.fieldMap.get(who);
    return field.get(indexInField);
  }

  @Override
  public Iterable<? extends Card> getField(Player who) {
    return null;
  }

  @Override
  public int getFieldSize(Player who) {
    return 0;
  }

  @Override
  public void endTurn() {
    this.turnNumber += 1;
    Player p = this.getPlayerInTurn();
    ArrayList<Card> deck = this.deckMap.get(p);
    ArrayList<Card> hand = this.handMap.get(p);
    hand.add(0,deck.get(0));
    deck.remove(0);


    StandardHotStoneHero hero = (StandardHotStoneHero) this.heroMap.get(p);

    // resets power and mana for player when turn ends
    hero.resetPower();
    hero.setMana(3);

  }


  @Override
  public Status playCard(Player who, Card card, int atIndex) {
    StandardHotStoneHero hero = (StandardHotStoneHero) this.getHero(who);
    int mana = hero.getMana();

    // Check if mana cost is too high
    if (card.getManaCost() > mana) {return Status.NOT_ENOUGH_MANA;}

    // remove from hand and pay mana cost
    ArrayList<Card> hand = this.handMap.get(who);
    hand.remove(card);
    hero.setMana(mana-card.getManaCost());

    //add card to field 
    ArrayList<Card> field = this.fieldMap.get(who);
    field.add(0,card);

    return Status.OK;
  }


  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    ArrayList<Card> attackingField = fieldMap.get(playerAttacking);
    ArrayList<Card> defendingField = fieldMap.get(defendingCard.getOwner());
    StandardHotStoneCard defStCard = this.standardCard(defendingCard);
    StandardHotStoneCard attStCard = this.standardCard(attackingCard);

    // Adjust health of cards
    defStCard.adjustHealth(-1*attackingCard.getAttack());
    attStCard.adjustHealth(-1* defendingCard.getAttack());

    // possibly remove from field
    if (defStCard.getHealth() <= 0) {defendingField.remove(defendingCard);}
    if (attStCard.getHealth() <= 0) {attackingField.remove(attackingCard);}
    return Status.OK;
  }

  private StandardHotStoneCard standardCard(Card card) {
    StandardHotStoneCard stdCard = (StandardHotStoneCard) card;
    return stdCard;
  }


  @Override
  public Status attackHero(Player playerAttacking, Card attackingCard) {
    return null;
  }

  @Override
  public Status usePower(Player who) {
    StandardHotStoneHero hero = (StandardHotStoneHero) this.getHero(who);
    
    if (hero.canUsePower()) {
      hero.spendMana(2);
      return Status.OK;
    } 
    return Status.POWER_USE_NOT_ALLOWED_TWICE_PR_ROUND;
  }
}
