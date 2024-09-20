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
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.framework.WinningStrategy;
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

  private WinningStrategy winningStrategy;
  private ManaStrategy manaStrategy;
  private HashMap<Player,HeroStrategy> heroStrategyMap;


  public StandardHotStoneGame(WinningStrategy winningStrategy, ManaStrategy manaStrategy, 
                              HashMap<Player,HeroStrategy> heroStrategyMap) {
    // Turn number
    this.turnNumber = 0;

    // Strategy
    this.winningStrategy = winningStrategy;
    this.manaStrategy = manaStrategy;
    this.heroStrategyMap = heroStrategyMap;


    // Peddersen and Findus initial deck at game start (7 cards)
    this.deckMap = new HashMap<>();
    this.handMap = new HashMap<>();
    this.fieldMap = new HashMap<>();
    this.heroMap = new HashMap<>();

    for (Player p : Player.values()) {
        // Add Player -> Hand
        this.handMap.put(p,new ArrayList<>());

        //Add Player -> Deck
        this.deckMap.put(p,buildDeckFor(p));



        // Add Player -> Field
        this.fieldMap.put(p,new ArrayList<>());

        // Make Deck with seven cards
        ArrayList<Card> deck = deckMap.get(p);

        //Give both players first three cards
        ArrayList<Card> hand = handMap.get(p);
        for (int i = 0; i < 3; i++) {
          hand.add(0,deck.get(0));
          deck.remove(0);
        }

        // Give both players a hero
        String heroStrategyType = heroStrategyMap.get(p).getType(this);
        String heroStrategyDescription = heroStrategyMap.get(p).getEffectDescription(this);
        heroMap.put(p, new StandardHotStoneHero(p, heroStrategyType, heroStrategyDescription));

        int mana = this.manaStrategy.manaProduction(this);
        
        StandardHotStoneHero hero = (StandardHotStoneHero) heroMap.get(p);
        hero.setMana(mana);

      }
    }

  // Getter method - returns player in turn
  @Override
  public Player getPlayerInTurn() {
    return Player.values()[this.getTurnNumber()%2];
  } 

  // Getter method - returns hero for player "who"
  @Override
  public Hero getHero(Player who) {
    return this.heroMap.get(who);
  }

  // Getter method - returns mana for player "who"
  public int getMana(Player who) {
    Hero hero = this.getHero(who);
    return hero.getMana();
  }

  // Getter method - returns winner of game
  @Override
  public Player getWinner() {
    return this.winningStrategy.getWinner(this);

  }

  // Getter method - returns turn number
  @Override
  public int getTurnNumber() {
    return this.turnNumber;
  }

  // Getter method - returns decksize
  @Override
  public int getDeckSize(Player who) {
    ArrayList<Card> deck = this.deckMap.get(who);
    return deck.size();
  }

  // Getter method - get card in hand for player X and index Y
  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    ArrayList<Card> hand = handMap.get(who);
    return hand.get(indexInHand);
  }

  @Override
  public Iterable<? extends Card> getHand(Player who) {
    return this.handMap.get(who);
  }

  // Getter method - get handsize for player X
  @Override
  public int getHandSize(Player who) {
    ArrayList<Card> hand = (ArrayList<Card>) this.getHand(who);
    return hand.size();
  }

  // Return card at specific index in the ArrayList representing the field
  @Override
  public Card getCardInField(Player who, int indexInField) {
    ArrayList<Card> field = this.fieldMap.get(who);
    return field.get(indexInField);
  }

  //Returns the ArrayList representing the field
  @Override
  public Iterable<? extends Card> getField(Player who) {
    return this.fieldMap.get(who);
  }

  // Returns the length of the ArrayList representing the field
  @Override
  public int getFieldSize(Player who) {
    ArrayList<Card> field = (ArrayList<Card>) this.getField(who);
    return field.size();
  }

  // Ends the turn of the current player in turn, and carries out all associated actions
  @Override
  public void endTurn() {
    increaseTurnNumberBy(1);
    
    activateCardsInFieldFor(getPlayerInTurn());
    drawCardFor(getPlayerInTurn());

    resetHeroPower();
    resetMana();
  }

  // Plays a card from the hand of the player "who" onto the field
  @Override
  public Status playCard(Player who, Card card, int atIndex) {

    if (! isPlayCardAllowed(who, card)) { return playCardStatus(who, card);}

    removeCardFromHand(who, card);
    changeAvailableManaFor(who, card);
    addCardToField(who, card);

    return Status.OK;
  }



  // Use a card on the field of the current player in turn to attack a card on the opposing players field
  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    // If if playerAttacking is owner of defendingCard, attack is not allowed
    
    if (! isAttackCardAllowed(playerAttacking, attackingCard, defendingCard)) {
      return attackCardStatus(playerAttacking, attackingCard, defendingCard);
    }
    

    // Get field of attacking and defending player
    ArrayList<Card> attackingField = fieldMap.get(playerAttacking);
    ArrayList<Card> defendingField = fieldMap.get(defendingCard.getOwner());

    // Get attacking and defending card
    StandardHotStoneCard attStCard = (StandardHotStoneCard) attackingCard;
    StandardHotStoneCard defStCard = (StandardHotStoneCard) defendingCard;

    // Adjust health of cards
    defStCard.adjustHealth(-attackingCard.getAttack());
    attStCard.adjustHealth(-defendingCard.getAttack());
    
    // Make attacking card inactive
    attStCard.inactive();


    // possibly remove from field
    if (defStCard.getHealth() <= 0) {defendingField.remove(defendingCard);}
    if (attStCard.getHealth() <= 0) {attackingField.remove(attackingCard);}
    return Status.OK;
  }

  // Use a card on the field of the current player in turn to attack the opposing players hero directly
  @Override
  public Status attackHero(Player playerAttacking, Card attackingCard) {
    // check staus of attacking card and player
    Status attStatus = this.attackStatus(playerAttacking, attackingCard);

    if(!(attStatus.equals(Status.OK))) {return attStatus;}

    Player defendingPlayer = Player.computeOpponent(playerAttacking);

    StandardHotStoneHero hero = (StandardHotStoneHero) this.getHero(defendingPlayer);

    hero.adjustHealth(-1*attackingCard.getAttack());
    return Status.OK;
  }

  // Use the Hero Power of the player "who"
  @Override
  public Status usePower(Player who) {
    StandardHotStoneHero hero = (StandardHotStoneHero) this.getHero(who);
    
    // if hero can use use power let it spend two mana and return Status.ok
    if (hero.canUsePower()) {
      hero.spendMana(GameConstants.HERO_POWER_COST);
      hero.setPowerAbility(false);

      HeroStrategy heroStrategy = heroStrategyMap.get(who);
      heroStrategy.usePower(this);

      return Status.OK;
    } 
    return Status.POWER_USE_NOT_ALLOWED_TWICE_PR_ROUND;
  }

  public void adjustHeroHealth(Player who, int amount) {
    StandardHotStoneHero hero = (StandardHotStoneHero) this.getHero(who);
    hero.adjustHealth(amount);
  }


  // Helper methods ----------------------------------------------------------------
  private ArrayList<Card> buildDeckFor(Player who) {
    ArrayList<Card> deck = new ArrayList<>();
    deck.add(new StandardHotStoneCard(GameConstants.UNO_CARD, 1, 1, 1, who));
    deck.add(new StandardHotStoneCard(GameConstants.DOS_CARD, 2, 2, 2, who));
    deck.add(new StandardHotStoneCard(GameConstants.TRES_CARD, 3,3,3, who));
    deck.add(new StandardHotStoneCard(GameConstants.CUATRO_CARD, 2,3,1, who));
    deck.add(new StandardHotStoneCard(GameConstants.CINCO_CARD, 3,5,1, who));
    deck.add(new StandardHotStoneCard(GameConstants.SEIS_CARD, 2,1,3, who));
    deck.add(new StandardHotStoneCard(GameConstants.SIETE_CARD,3,2,4, who));
    return deck;
  }

  public Card makeCard(String name, int manaCost, int attack, int health, Player owner) {
    return new StandardHotStoneCard(name, manaCost, attack, health, owner);
  }






  private Status attackCardStatus(Player playerAttacking, Card attackingCard, Card defendingCard) {
    if(defendingCard.getOwner().equals(playerAttacking)) {
      return Status.ATTACK_NOT_ALLOWED_ON_OWN_MINION;
    }
    if (!(attackingCard.isActive())) {
      return Status.ATTACK_NOT_ALLOWED_FOR_NON_ACTIVE_MINION;
    }

    // If playerAttacking is not player in turn, attack is not allowed
    if(!(playerAttacking.equals(this.getPlayerInTurn()))) {return Status.NOT_PLAYER_IN_TURN;}

    //If playerAttacking is not owner of attackingCard, attack is not allowed
    if(!(attackingCard.getOwner().equals(playerAttacking))) {return Status.NOT_OWNER;}

  
    return Status.OK;
  }

  private boolean isAttackCardAllowed(Player attackingPlayer, Card attackingCard, Card defendingCard) {
    return attackCardStatus(attackingPlayer, attackingCard, defendingCard) == Status.OK;
  }
  
  
  
  private Status attackStatus(Player playerAttacking, Card attackingCard) {
    // If attacking card not is active return status attack not allowed
    if (!(attackingCard.isActive())) {
      return Status.ATTACK_NOT_ALLOWED_FOR_NON_ACTIVE_MINION;
    }

    // If playerAttacking is not player in turn, attack is not allowed
    if(!(playerAttacking.equals(this.getPlayerInTurn()))) {return Status.NOT_PLAYER_IN_TURN;}

    //If playerAttacking is not owner of attackingCard, attack is not allowed
    if(!(attackingCard.getOwner().equals(playerAttacking))) {return Status.NOT_OWNER;}

    return Status.OK;
  }





  // Helper methods for endturn() 

  private void activateCardsInFieldFor(Player who) {
    for (Card card : this.getField(who)) {
      StandardHotStoneCard stdCard = (StandardHotStoneCard) card;
      stdCard.activate();
    }
  }


  private void drawCardFor(Player who) {
    StandardHotStoneHero hero = (StandardHotStoneHero) this.heroMap.get(who);
    ArrayList<Card> deck = this.deckMap.get(who);
    ArrayList<Card> hand = this.handMap.get(who);

    if (this.getDeckSize(who) > 0 ) {
      //Draw card
      hand.add(0,deck.get(0));
      deck.remove(0);
    } else {
      // Depletion damage
      hero.adjustHealth(-1*GameConstants.HERO_HEALTH_PENALTY_ON_EMPTY_DECK);
    }
  }

    private void increaseTurnNumberBy(int value) {
        this.turnNumber += value;
    }

    private void resetHeroPower() {
        Player player = getPlayerInTurn();
        StandardHotStoneHero hero = (StandardHotStoneHero) getHero(player);
        hero.setPowerAbility(true);
    }

    private void resetMana() {
    Player player = getPlayerInTurn();
    StandardHotStoneHero hero = (StandardHotStoneHero) getHero(player);
    int mana = this.manaStrategy.manaProduction(this);
    hero.setMana(mana);
    }

    private Status playCardStatus(Player who, Card card) {
      //Check owner of card
      if (who != card.getOwner()) {return Status.NOT_OWNER;}

      // Check if mana cost is too high
      if (card.getManaCost() > getHero(who).getMana()) {return Status.NOT_ENOUGH_MANA;}
        
      return Status.OK;
    }

    private void removeCardFromHand(Player who, Card card) {
      ArrayList<Card> hand = handMap.get(who);
      hand.remove(card);
    }

    private void changeAvailableManaFor(Player who, Card card) {
      StandardHotStoneHero hero = (StandardHotStoneHero) getHero(who);

      hero.setMana(hero.getMana()-card.getManaCost());
    }

    private void addCardToField(Player who, Card card) {
      ArrayList<Card> field = this.fieldMap.get(who);
      field.add(0,card);
    }

    private boolean isPlayCardAllowed(Player who, Card card) {
        return playCardStatus(who, card) == Status.OK;
    }
}