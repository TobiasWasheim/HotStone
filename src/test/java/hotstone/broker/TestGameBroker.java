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
package hotstone.broker;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import frds.broker.ClientRequestHandler;
import frds.broker.Invoker;
import frds.broker.Requestor;
import frds.broker.marshall.json.StandardJSONRequestor;
import hotstone.broker.client.GameClientProxy;
import hotstone.broker.doubles.LocalMethodClientRequestHandler;
import hotstone.broker.doubles.StubGameForBroker;
import hotstone.broker.server.HotStoneGameInvoker;
import hotstone.framework.Game;
import hotstone.framework.Player;

/** Skeleton test case for a 'depth-first' test-driven
 * development process to develop the Broker implementation
 * of client proxies and invokers, for all 'primitive' methods
 * in Game, that is, methods that do NOT take objects as
 * parameters, only primitive types and Strings.
 */
public class TestGameBroker {
  // The client side's game client proxy
  private Game gameClientProxy;

  @BeforeEach
  public void setup() {
    // === We start at the server side of the Broker pattern:
    // define the servant, next the invoker

    // Given a Servant game, here a test stub with canned output
    Game servant = new StubGameForBroker();
    // Which is injected into the dedicated Invoker which you must
    // develop
    Invoker invoker = new HotStoneGameInvoker(servant);

    // === Next define the client side of the pattern:
    // the client request handler, the requestor, and the client proxy

    // Instead of a network-based client- and server request handler
    // we make a fake object CRH that talks directly with the injected
    // invoker
    ClientRequestHandler crh =
            new LocalMethodClientRequestHandler(invoker);

    // Which is injected into the standard JSON requestor of the
    // FRDS.Broker library
    Requestor requestor = new StandardJSONRequestor(crh);

    // Which is finally injected into the GameClientProxy that
    // you must develop...
    gameClientProxy = new GameClientProxy(requestor);
  }

  // TODO: TDD the 'clientproxy' and 'invoker' implementation
  // to support remote method call of getTurnNumber()
  @Test
  public void shouldHaveTurnNumber312() {
    // Given a stub game which is hard coded to
    // return 312 as turn number

    // When I ask for that turn number on the client side
    int turnNumber = gameClientProxy.getTurnNumber();

    // Then the broker chain (clientProxy -> requestor ->
    // client request handler -> invoker -> servant) will
    // return the stub's 312 reply.
   assertThat(turnNumber, is(312));
  }


  @Test
  public void shouldHaveGetPlayerInTurnFindus() {
    // Given a stub game which is hard coded to
    // return FINDUS as player in turn

    // When I ask for the player in turn on the client side
    Player playerInTurn = gameClientProxy.getPlayerInTurn();

    // Assert that the player is FINDUS
    assertThat(playerInTurn,is(Player.FINDUS));
  }

  @Test
  public void shouldHaveGetWinnerPeddersen() {
    // Given a stub game which is hard coded to
    // return PEDDERSEN as winner

    // When I ask for the winner on the client side
    Player playerWinner = gameClientProxy.getWinner();

    // Assert that the player is PEDDERSEN
    assertThat(playerWinner,is(Player.PEDDERSEN));
  }

  @Test
  public void shouldHaveGetDeckSize1234() {
    // Given a stub game which is hard coded to
    // return deck size int 1234 for FINDUS

    // Ask for the decksize on the client side
    int deckSize = gameClientProxy.getDeckSize(Player.FINDUS);

    // assert
    assertThat(deckSize,is(1234));
  }

  @Test
  public void shouldHaveGetHandSize4321() {
    // Given a stub game which is hard coded to
    // return hand size int 4321 for Peddersen

    // Ask for the handsize on the client side
    int handSize = gameClientProxy.getHandSize(Player.PEDDERSEN);

    // assert 
    assertThat(handSize, is(4321));

  }

  @Test
  public void shouldHaveGetFieldSize412() {
    // Given a stub game which is hard coded to
    // return fieldsize 412 for Findus

    // Ask for the fieldsize on the client side
    int fieldSize = gameClientProxy.getFieldSize(Player.FINDUS);

    // assert 
    assertThat(fieldSize, is(412));
  }
}
