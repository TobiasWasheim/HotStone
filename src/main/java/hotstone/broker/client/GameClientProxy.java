/*
 * Copyright (C) 2022 - 2024. Henrik Bærbak Christensen, Aarhus University.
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

package hotstone.broker.client;

import java.lang.reflect.Type;
import java.util.ArrayList;

import com.google.gson.reflect.TypeToken;

import frds.broker.ClientProxy;
import frds.broker.Requestor;
import hotstone.broker.common.OperationNames;
import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.observer.GameObserver;
import hotstone.observer.ObserverHandler;

/** TODO: Template/starter code for your ClientProxy of Game.
 */
public class GameClientProxy implements Game, ClientProxy {
  private Requestor requester;
  private String singletonID = "one-game";
  private final ObserverHandler observerHandler = new ObserverHandler();

  public GameClientProxy(Requestor requestor) {
    this.requester = requestor;
  }

  @Override
  public int getTurnNumber() {
    int turnNumber = requester.sendRequestAndAwaitReply(singletonID, 
                     OperationNames.GAME_GET_TURN_NUMBER, Integer.class);
    return turnNumber;
  }

  @Override
  public Player getPlayerInTurn() {
    Player playerInTurn = requester.sendRequestAndAwaitReply(singletonID, 
                          OperationNames.GAME_GET_PLAYER_IN_TURN, Player.class);
    return playerInTurn;
  }

  @Override
  public Hero getHero(Player who) {
    String id = requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_GET_HERO, String.class, who);
    Hero hero = new HeroClientProxy(requester, id);
    return hero;
  }

  @Override
  public Player getWinner() {
        Player playerWinner = requester.sendRequestAndAwaitReply(singletonID, 
                              OperationNames.GAME_GET_WINNER, Player.class);

    return playerWinner;
  }

  @Override
  public int getDeckSize(Player who) {
   int deckSize = requester.sendRequestAndAwaitReply(singletonID, 
                          OperationNames.GAME_GET_DECK_SIZE, Integer.class,who);
    return deckSize;
  }

  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    String id = requester.sendRequestAndAwaitReply(singletonID, 
                          OperationNames.GAME_GET_CARD_IN_HAND, String.class, who, indexInHand);
    Card card = new CardClientProxy(requester, id);
    return card;
  }

  @Override
  public Iterable<? extends Card> getHand(Player who) {
    Type collectionType = new TypeToken<ArrayList<String>>(){}.getType();
    ArrayList<String> ids = requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_GET_HAND, collectionType, who);
    ArrayList<Card> hand = new ArrayList<>();
    for (String id : ids) {
        hand.add(new CardClientProxy(requester, id));
    }
    return hand;
  }

  @Override
  public int getHandSize(Player who) {
    int deckSize = requester.sendRequestAndAwaitReply(singletonID, 
                          OperationNames.GAME_GET_HAND_SIZE, Integer.class, who);
    return deckSize;
  }

  @Override
  public Card getCardInField(Player who, int indexInField) {
    String id = requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_GET_CARD_IN_FIELD, String.class, who, indexInField);
    Card card = new CardClientProxy(requester, id);
    return card;
  }

  @Override
  public Iterable<? extends Card> getField(Player who) {
    Type collectionType = new TypeToken<ArrayList<String>>(){}.getType();
    ArrayList<String> ids = requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_GET_FIELD, collectionType, who);
    ArrayList<Card> field = new ArrayList<>();
    for (String id : ids) {
        field.add(new CardClientProxy(requester, id));
    }
    return field;
  }

  @Override
  public int getFieldSize(Player who) {
    int fieldSize = requester.sendRequestAndAwaitReply(singletonID, 
                          OperationNames.GAME_GET_FIELD_SIZE, Integer.class, who);
    return fieldSize;
  }

  @Override
  public void endTurn() {
    requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_END_OF_TURN, Status.class);
  }

  @Override
  public Status playCard(Player who, Card card, int atIndex) {
    Status status = requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_PLAY_CARD, Status.class, who, card.getId(), atIndex);
    return status;
  }

  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    Status status = requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_ATTACK_CARD, Status.class, 
                                                        playerAttacking, attackingCard.getId(), defendingCard.getId());
    return status;
  }

  @Override
  public Status attackHero(Player playerAttacking, Card attackingCard) {
    Status status = requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_ATTACK_HERO, Status.class, 
                                                        playerAttacking, attackingCard.getId());
    return status;
  }

  @Override
  public Status usePower(Player who) {
    Status status = requester.sendRequestAndAwaitReply(singletonID, OperationNames.GAME_USE_POWER, Status.class, who);
    return status;
  }

  @Override
  public void addObserver(GameObserver observer) {
    this.observerHandler.addObserver(observer);
  }
}
