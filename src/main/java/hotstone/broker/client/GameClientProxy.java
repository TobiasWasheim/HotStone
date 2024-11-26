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

import frds.broker.ClientProxy;
import frds.broker.Requestor;
import hotstone.broker.common.OperationNames;
import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.observer.GameObserver;

/** TODO: Template/starter code for your ClientProxy of Game.
 */
public class GameClientProxy implements Game, ClientProxy {
  private Requestor requester;
  private String singletonID = "one-game";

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
    //Hero hero = requester.sendRequestAndAwaitReply(singletonID, 
    //                      OperationNames.GAME_GET_HERO, Hero.class,who);
    return null;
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
                          OperationNames.GAME_GET_CARD_IN_HAND, String.class,who, indexInHand);
    Card card = new CardClientProxy(requester, id);
    return card;
  }

  @Override
  public Iterable<? extends Card> getHand(Player who) {
    return null;
  }

  @Override
  public int getHandSize(Player who) {
    int deckSize = requester.sendRequestAndAwaitReply(singletonID, 
                          OperationNames.GAME_GET_HAND_SIZE, Integer.class, who);
    return deckSize;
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
    int fieldSize = requester.sendRequestAndAwaitReply(singletonID, 
                          OperationNames.GAME_GET_FIELD_SIZE, Integer.class, who);
    return fieldSize;
  }

  @Override
  public void endTurn() {

  }

  @Override
  public Status playCard(Player who, Card card, int atIndex) {
    return null;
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

  @Override
  public void addObserver(GameObserver observer) {

  }
}
