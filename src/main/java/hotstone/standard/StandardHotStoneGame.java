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
  private Player playerInTurn;
  
  // Decks of Findus and Peddersen
  private ArrayList<Card> findusDeck;
  private ArrayList<Card> peddersenDeck;

  // Hands of Findus and Peddersen
  private ArrayList<Card> findusHand;
  private ArrayList<Card> peddersenHand;

  // Hero
  private Hero findusHero;
  private Hero peddersenHero;


  // Mana of Findus and Peddersen
  private int findusMana;
  private int peddersenMana;

  // Health of findus and Peddersen
  private int findusHealth;
  private int peddersenHealth;

  public StandardHotStoneGame() {
    // Initial turn
    this.playerInTurn = Player.FINDUS;

    // Initialize hero
    this.findusHero = new StandardHotStoneHero();
    this.peddersenHero = new StandardHotStoneHero();

    // Initialize findus and peddersen mana and health
    this.findusMana = this.findusHero.getMana();
    this.peddersenMana = this.peddersenHero.getMana();

    this.findusHealth = this.findusHero.getHealth();
    this.peddersenHealth = this.peddersenHero.getHealth();



    // Peddersen and Findus initial deck at game start (7 cards)
    this.findusDeck = new ArrayList<>();
    this.findusDeck.add(new StandardHotStoneCard(GameConstants.UNO_CARD, 1, 1, 1));
    this.findusDeck.add(new StandardHotStoneCard(GameConstants.DOS_CARD, 2, 2, 2));
    this.findusDeck.add(new StandardHotStoneCard(GameConstants.TRES_CARD, 3,3,3));
    this.findusDeck.add(new StandardHotStoneCard(GameConstants.CUATRO_CARD, 2,3,1));
    this.findusDeck.add(new StandardHotStoneCard(GameConstants.CINCO_CARD, 3,5,1));
    this.findusDeck.add(new StandardHotStoneCard(GameConstants.SEIS_CARD, 2,1,3));
    this.findusDeck.add(new StandardHotStoneCard(GameConstants.SIETE_CARD,3,2,4));
    
    // new empty Peddersen deck
    this.peddersenDeck = new ArrayList<>();

    // deep copy of Findus initial deck into Peddersen initial deck
    for (Card card : this.findusDeck) {
      this.peddersenDeck.add(new StandardHotStoneCard(card.getName(), card.getManaCost(), card.getAttack(), card.getHealth()));
    }


    // Initialize hand
    this.findusHand = new ArrayList<>();
    this.peddersenHand = new ArrayList<>();


    // Fake-it: Give Findus the first three cards and remove them from deck.
    for (int i = 0; i < 3; i++) {
      this.findusHand.add(0,this.findusDeck.get(0));
      this.findusDeck.remove(0);
    }
    for (int i = 0; i < 3; i++) {
      this.peddersenHand.add(0,this.peddersenDeck.get(0));
      this.peddersenDeck.remove(0);
    }
  }

  @Override
  public Player getPlayerInTurn() {
    return this.playerInTurn;
  } // Fake-it

  @Override
  public Hero getHero(Player who) {
    if (who.equals(Player.FINDUS)) {
      return this.findusHero;
    }
    return this.peddersenHero;
  }

  public int getMana(Player who) {
    if (who.equals(Player.FINDUS)) {
      return this.findusMana;
    } 
    return this.peddersenMana;
  }

  @Override
  public Player getWinner() {
    return null;
  }

  @Override
  public int getTurnNumber() {
    return 0;
  }

  @Override
  public int getDeckSize(Player who) {
    return 0;
  }

  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    
    // returns card of Findus at index "indexInHand"
    if (this.playerInTurn.equals(Player.FINDUS)){
      return this.findusHand.get(indexInHand);
    }
    // returns card of Peddersen at index "indexInHand"
    return this.peddersenHand.get(indexInHand);
  }

  @Override
  public Iterable<? extends Card> getHand(Player who) {
    return null;
  }

  @Override
  public int getHandSize(Player who) {
    if (who.equals(Player.FINDUS)){
      return this.findusHand.size();
    }
    return this.peddersenHand.size();
  }


  @Override
  public Card getCardInField(Player who, int indexInField) {
    return null;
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
    if (this.playerInTurn.equals(Player.PEDDERSEN)) {
      this.playerInTurn = Player.FINDUS;
      this.findusHand.add(0,this.findusDeck.get(0));
      this.findusDeck.remove(0);
      this.findusMana = this.findusHero.getMana();
      return;
    } 
    this.playerInTurn = Player.PEDDERSEN;
    this.peddersenHand.add(0,this.peddersenDeck.get(0));
    this.peddersenDeck.remove(0);
    this.peddersenMana = this.peddersenHero.getMana();
  }


  @Override
  public Status playCard(Player who, Card card, int atIndex) {
     if (who.equals(Player.FINDUS)){
      if (card.getManaCost() > findusMana) {return Status.NOT_ENOUGH_MANA;}
      this.findusHand.remove(card);
      this.findusMana -= card.getManaCost();
    }
    else {
      if (card.getManaCost() > peddersenMana) {return Status.NOT_ENOUGH_MANA;}
      this.peddersenHand.remove(card);
      this.peddersenMana -= card.getManaCost();
    }

    return Status.OK;
  }


  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    return null;
  }

  @Override
  public Status attackHero(Player playerAttacking, Card attackingCard) {
    return null;
  }

  @Override
  public Status usePower(Player who) {
    return null;
  }
}
