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

import java.util.ArrayList;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import frds.broker.ClientRequestHandler;
import frds.broker.Invoker;
import frds.broker.Requestor;
import frds.broker.marshall.json.StandardJSONRequestor;
import hotstone.broker.client.GameClientProxy;
import hotstone.broker.doubles.LocalMethodClientRequestHandler;
import hotstone.broker.server.HotStoneGameInvoker;
import hotstone.factories.AlphaStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;
import hotstone.utility.TestHelper;

/** Skeleton test case for a 'depth-first' test-driven
 * development process to develop the Broker implementation
 * of client proxies and invokers, for all 'primitive' methods
 * in Game, that is, methods that do NOT take objects as
 * parameters, only primitive types and Strings.
 */
public class TestGameBroker2 {
  // The client side's game client proxy
  private Game gameClientProxy;

  @BeforeEach
  public void setup() {
    // === We start at the server side of the Broker pattern:
    // define the servant, next the invoker

    // Given a Servant game, here a test stub with canned output
    Game servant = new StandardGame(new AlphaStoneFactory());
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
  @Test
  public void shouldHaveGetCardInHandTres() {
    // Given an alphaStone game
    // return tres for using getCardInHand()

    Card card = gameClientProxy.getCardInHand(Player.FINDUS, 0);
    
    // Assert
    assertThat(card, is(notNullValue()));
    
    assertThat(card.getName(),is(GameConstants.TRES_CARD));
    assertThat(card.getAttack(),is(3));
  }

  @Test
  public void shouldHaveGetCardInFieldUno() {
    // Given an alphaStone game
    // return uno for using getCardInField()

    gameClientProxy.playCard(Player.FINDUS, gameClientProxy.getCardInHand(Player.FINDUS, 2), 0);

    Card card = gameClientProxy.getCardInField(Player.FINDUS, 0);
    
    // Assert
    assertThat(card, is(notNullValue()));
    
    assertThat(card.getName(),is(GameConstants.UNO_CARD));
    assertThat(card.getAttack(),is(1));
  }


  @Test
  public void shouldHaveGetHeroBaby() {
    // Given an alphaStone game
    // return Baby hero for using getHero()

    Hero hero = gameClientProxy.getHero(Player.PEDDERSEN);
    
    // Assert
    assertThat(hero, is(notNullValue()));
    
    assertThat(hero.getType(),is(GameConstants.BABY_HERO_TYPE));
  }

  @Test
  public void shouldHaveGetHandTresDosUno() {
    // Given an alphaStone game
    // return list of cards for using getHand()

    ArrayList<Card> hand = (ArrayList<Card>) gameClientProxy.getHand(Player.FINDUS);
    
    // Assert
    assertThat(hand, is(notNullValue()));

    assertThat(hand.get(0).getName(), is(GameConstants.TRES_CARD));
    assertThat(hand.get(1).getName(), is(GameConstants.DOS_CARD));
    assertThat(hand.get(2).getName(), is(GameConstants.UNO_CARD));
  }

  @Test
  public void shouldHaveGetFieldUnoDos() {
    // Given an alphaStone game
    // return uno and dos for using getField()

    gameClientProxy.playCard(Player.FINDUS, gameClientProxy.getCardInHand(Player.FINDUS, 2), 0);
    gameClientProxy.playCard(Player.FINDUS, gameClientProxy.getCardInHand(Player.FINDUS, 1), 0);

    ArrayList<Card> field = (ArrayList<Card>) gameClientProxy.getField(Player.FINDUS);
    
    // Assert
    assertThat(field, is(notNullValue()));
    
    assertThat(field.get(0).getName(),is(GameConstants.DOS_CARD));
    assertThat(field.get(1).getName(),is(GameConstants.UNO_CARD));
  }

  @Test
  public void shouldHavePlayCard() {
    // Given an alphastone game
    // findus plays dos
    Card dos = gameClientProxy.getCardInHand(Player.FINDUS, 1);
    Status status = gameClientProxy.playCard(Player.FINDUS, dos, 0);
    // Assert
    assertThat(status, is(Status.OK));

    assertThat(gameClientProxy.getCardInField(Player.FINDUS, 0).getName(), is(GameConstants.DOS_CARD));
  }

  @Test
  public void shouldHaveEndTurn() {
    // Given an alphaStone game
    // Use end turn
    gameClientProxy.endTurn();

    // Assert peddersen in turn
    assertThat(gameClientProxy.getPlayerInTurn(), is(Player.PEDDERSEN));
  }

  @Test
  public void shouldHaveAttackCard() {
    // Given an alphastone game
    // findus plays dos
    Card tres = gameClientProxy.getCardInHand(Player.FINDUS, 0);
    gameClientProxy.playCard(Player.FINDUS, tres, 0);
    
    gameClientProxy.endTurn();

    // peddersen plays uno
    Card uno = gameClientProxy.getCardInHand(Player.PEDDERSEN, 3);
    gameClientProxy.playCard(Player.FINDUS, uno, 0);

    gameClientProxy.endTurn();

    // findus attacks uno with dos
    Status status = gameClientProxy.attackCard(Player.FINDUS, tres, uno);
    ArrayList<Card> peddersenField = (ArrayList<Card>) gameClientProxy.getField(Player.PEDDERSEN);

    // assert
    assertThat(status, is(Status.OK));
    assertThat(peddersenField.isEmpty(), is(true));
    assertThat(tres.getHealth(), is(2));
  }

  @Test
  public void shouldHaveAttackHero() {
    // Given an alphastone game
    // peddersen plays tres
    gameClientProxy.endTurn();
    Card tres = gameClientProxy.getCardInHand(Player.PEDDERSEN, 1);
    gameClientProxy.playCard(Player.PEDDERSEN, tres, 0);

    TestHelper.advanceGameNRounds(gameClientProxy, 1);

    //tres attacks findus hero
    Status status = gameClientProxy.attackHero(Player.PEDDERSEN, tres);

    // Assert
    assertThat(status, is(Status.OK));
    assertThat(gameClientProxy.getHero(Player.FINDUS).getHealth(), is(18));
  }

  @Test
  public void shouldHaveUsePower() {
    // given an alphastone game
    // findus uses hero power
    Status status = gameClientProxy.usePower(Player.FINDUS);

    // Assert
    assertThat(status, is(Status.OK));
  }

  
}
