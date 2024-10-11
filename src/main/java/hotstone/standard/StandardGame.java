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
import hotstone.framework.CardEffectStrategy;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Game;
import hotstone.framework.GameFactory;
import hotstone.framework.Hero;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.framework.WinningStrategy;
import hotstone.privateinterfaces.MutableCard;
import hotstone.privateinterfaces.MutableGame;
import hotstone.privateinterfaces.MutableHero;
import static hotstone.standard.StandardHero.powerAbilityActivation.ACTIVE;
import static hotstone.standard.StandardHero.powerAbilityActivation.INACTIVE;
import hotstone.variants.CardEffectStrategy.EffectDishDeckCardEffectStrategy;
import hotstone.variants.GameEffectsStrategy.EffectStrategy;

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

public class StandardGame implements Game, MutableGame {
  
  // Player turn 
  private int turnNumber = 0;
  
  // Decks of Findus and Peddersen
  private HashMap<Player,ArrayList<Card>> deckMap;

  // Hands of Findus and Peddersen
  private HashMap<Player,ArrayList<Card>> handMap;

  // Field of Findus and Peddersen
  private HashMap<Player,ArrayList<Card>> fieldMap;

  // Heroes of Findus and Peddersen
  private HashMap<Player,Hero> heroMap;

  //Strategies
  private WinningStrategy winningStrategy;
  private ManaStrategy manaStrategy;
  private HashMap<Player,HeroStrategy> heroStrategyMap;
  private DeckBuildingStrategy deckBuildingStrategy;
  private CardEffectStrategy cardEffectStrategy;
  private final EffectStrategy effectStrategy;


  public StandardGame(GameFactory gameFactory) {

    // Strategy
    this.winningStrategy = gameFactory.createWinningStrategy();
    this.manaStrategy = gameFactory.createManaStrategy();
    this.heroStrategyMap = gameFactory.createHeroStrategy(Player.FINDUS, Player.PEDDERSEN);
    this.deckBuildingStrategy = gameFactory.createDeckBuildingStrategy();
    this.effectStrategy = new EffectStrategy(this);
    this.cardEffectStrategy = gameFactory.createCardEffectStrategy(effectStrategy);

    // Peddersen and Findus initial deck at game start (7 cards)
    this.deckMap = new HashMap<>();
    this.handMap = new HashMap<>();
    this.fieldMap = new HashMap<>();
    this.heroMap = new HashMap<>();


    for (Player p : Player.values()) {
        // Add Player -> Hand
        this.handMap.put(p,new ArrayList<>());

        //Add Player -> Deck
        ArrayList<Card> deck = buildDeckFor(p);
        this.deckMap.put(p,buildDeckFor(p));

        // Add Player -> Field
        this.fieldMap.put(p,new ArrayList<>());

        // Give both players a hero
        String heroStrategyType = heroStrategyMap.get(p).getType();
        String heroStrategyDescription = heroStrategyMap.get(p).getEffectDescription();
        heroMap.put(p, new StandardHero(p, heroStrategyType, heroStrategyDescription));
        
        
        //Give both players first three cards
        for (int i = 0; i < 3; i++) {
          drawCardFor(p);
        }
        //Give starting mana
        resetManaFor(p);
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

    resetHeroPowerFor(getPlayerInTurn());
    resetManaFor(getPlayerInTurn());
  }

  // Plays a card from the hand of the player "who" onto the field
  @Override
  public Status playCard(Player who, Card card, int atIndex) {

    if (! isPlayCardAllowed(who, card)) { return playCardStatus(who, card);}

    removeCardFromHand(who, card);
    changeAvailableManaFor(who, card);
    executeCardEffect(who, card);
    addCardToField(who, card, atIndex);

    return Status.OK;
  }



  // Use a card on the field of the current player in turn to attack a card on the opposing players field
  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    
    Status attackAllowed = attackCardStatus(playerAttacking, attackingCard, defendingCard);
    if (attackAllowed != Status.OK) {return attackAllowed;}
    
    executeAttackOnCard(attackingCard, defendingCard);
    
    return Status.OK;
  }

  // Use a card on the field of the current player in turn to attack the opposing players hero directly
  @Override
  public Status attackHero(Player playerAttacking, Card attackingCard) {

    Status attackAllowed = attackHeroStatus(playerAttacking, attackingCard);
    if( attackAllowed != Status.OK) {return attackAllowed;}

    executeAttackOnHero(attackingCard);
    deactivateCard(attackingCard);

    return Status.OK;
  }

  // Use the Hero Power of the player "who"
  @Override
  public Status usePower(Player who) {
    
    Status status = usePowerStatus(who);
    if (status != Status.OK) {return status;}
 
    executeUsePower(who);
    return Status.OK;
  }

  @Override
  public void adjustHeroHealth(Player who, int amount) {
    MutableHero hero = (MutableHero) this.getHero(who);
    hero.adjustHealth(amount);
  }

  @Override
  public void adjustCardHealth(Card card, int amount) {
    MutableCard stdCard = (MutableCard) card;
    stdCard.adjustHealth(amount);
  }

  @Override
  public void adjustCardAttack(Card card, int amount) {
    MutableCard stdCard = (MutableCard) card;
    stdCard.adjustAttack(amount);
  }


  // Helper methods ----------------------------------------------------------------
  
    private void executeUsePower(Player who) {
      MutableHero hero = (MutableHero) this.getHero(who);
      HeroStrategy heroStrategy = heroStrategyMap.get(who);
      
      hero.spendMana(GameConstants.HERO_POWER_COST);
      hero.setPowerAbility(INACTIVE);

      ArrayList<Card> ownerField = (ArrayList<Card>) getField(who);
      ArrayList<Card> enemyField = (ArrayList<Card>) getField(Player.computeOpponent(who));
      heroStrategy.setGameState(who, ownerField, enemyField);
      heroStrategy.usePower(this.effectStrategy);
    }

  private Status usePowerStatus(Player who) {
    StandardHero hero = (StandardHero) this.getHero(who);

    if (! who.equals(getPlayerInTurn())) {return Status.NOT_PLAYER_IN_TURN;}

    if (! hero.canUsePower()) {return Status.POWER_USE_NOT_ALLOWED_TWICE_PR_ROUND;}

    return Status.OK;
  }

  private void executeAttackOnCard(Card attackingCard, Card defendingCard) {
    adjustHealthOf(defendingCard, -attackingCard.getAttack());
    adjustHealthOf(attackingCard, -defendingCard.getAttack());

    deactivateCard(attackingCard);
    
    removeCardFromFieldIfDead(attackingCard);
    removeCardFromFieldIfDead(defendingCard);
  }


  @Override
  public void adjustHealthOf(Card card, int amount) {
    MutableCard stdCard = (MutableCard) card;
    stdCard.adjustHealth(amount);
  }
  @Override
  public void deactivateCard(Card card) {
    MutableCard stdCard = (MutableCard) card;
    stdCard.inactive();
  }
  
  @Override
  public void removeCardFromFieldIfDead(Card card) {
    ArrayList<Card> field = (ArrayList<Card>) getField(card.getOwner());
    if (card.getHealth() <= 0) {field.remove(card);}
  }



  private void executeAttackOnHero(Card card) {
    Player defendingPlayer = Player.computeOpponent(card.getOwner());
    MutableHero defendingHero = (MutableHero) this.getHero(defendingPlayer);

    defendingHero.adjustHealth(-1*card.getAttack());
  }
  
  
  private ArrayList<Card> buildDeckFor(Player who) {
    return this.deckBuildingStrategy.buildDeck(this, who);
  }

  public Card makeCard(String name, int manaCost, int attack, int health, Player owner, String effectDescription) {
    return new StandardCard(name, manaCost, attack, health, owner, effectDescription);
  }

  public ArrayList<Card> getDeck(Player who) {
    return deckMap.get(who);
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

  
  private Status attackHeroStatus(Player playerAttacking, Card attackingCard) {
    // If attacking card not is active return attackAllowed attack not allowed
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

  @Override
  public void activateCardsInFieldFor(Player who) {
    for (Card card : this.getField(who)) {
      MutableCard stdCard = (MutableCard) card;
      stdCard.activate();
    }
  }


  @Override
  public void drawCardFor(Player who) {
    MutableHero hero = (MutableHero) this.heroMap.get(who);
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

  @Override
  public void increaseTurnNumberBy(int value) {
      this.turnNumber += value;
  }

  @Override
  public void resetHeroPowerFor(Player who) {
      MutableHero hero = (MutableHero) getHero(who);
      hero.setPowerAbility(ACTIVE);
  }

  @Override
  public void resetManaFor(Player who) {
    MutableHero hero = (MutableHero) getHero(who);
    int mana = this.manaStrategy.manaProduction(getTurnNumber());
    hero.setMana(mana);
  }

  private Status playCardStatus(Player who, Card card) {
    //Check owner of card
    if (who != card.getOwner()) {return Status.NOT_OWNER;}

    // Check if mana cost is too high
    if (card.getManaCost() > getHero(who).getMana()) {return Status.NOT_ENOUGH_MANA;}
      
    return Status.OK;
  }

  @Override
  public void removeCardFromHand(Player who, Card card) {
    ArrayList<Card> hand = handMap.get(who);
    hand.remove(card);
  }

  @Override
  public void changeAvailableManaFor(Player who, Card card) {
    StandardHero hero = (StandardHero) getHero(who);

    hero.setMana(hero.getMana()-card.getManaCost());
  }

  public void executeCardEffect(Player who, Card card) {
    if(cardEffectStrategy==null){return;}
    EffectDishDeckCardEffectStrategy cardEffectStrategy = (EffectDishDeckCardEffectStrategy) this.cardEffectStrategy;

    ArrayList<Card> ownerField = (ArrayList<Card>) this.getField(who);
    ArrayList<Card> enemyField = (ArrayList<Card>) this.getField(Player.computeOpponent(who));
    cardEffectStrategy.setGameState(who, ownerField, enemyField);
    cardEffectStrategy.executeCardEffect(card);
  }

  @Override
  public void addCardToField(Player who, Card card, int index) {
    ArrayList<Card> field = this.fieldMap.get(who);
    field.add(index,card);
  }

  private boolean isPlayCardAllowed(Player who, Card card) {
      return playCardStatus(who, card) == Status.OK;
  }
}