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

/**
 * Skeleton class for AlphaStone test cases
 *
 *    This source code is from the book
 *      "Flexible, Reliable Software:
 *        Using Patterns and Agile Development"
 *      2nd Edition
 *    Author:
 *      Henrik Bærbak Christensen
 *      Department of Computer Science
 *      Aarhus University
 */

import hotstone.framework.Card;
import hotstone.framework.Player;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

import hotstone.framework.Game;

/** Template for your own ongoing TDD process.
 * Fill it out until you have covered all
 * requirements for the alpha stone game.
 */
public class TestAlphaStone {
  private Game game;

  /** Fixture for AlphaStone testing. */
  @BeforeEach
  public void setUp() {
    game = new StandardHotStoneGame();
  }

  // Turn handling
  @Test
  public void FindusIsInitiallyAtTurn() {
    // Given a game
    // When I ask for the player in turn
    Player player = game.getPlayerInTurn();
    // Then it should be Findus
    assertThat(player, is(Player.FINDUS));
  }

  @Test
  public void PeddersenIsAtTurnAfterFindus() {
    // given a game and Findus ends game
    game.endTurn();
    // when I ask for the player in turn
    Player player = game.getPlayerInTurn();
    // that it should be Peddersen
    assertThat(player, is(Player.PEDDERSEN));
  }

  @Test
  public void FindusIsAtTurnAfterPeddersen() {
        // given a game and Findus ends game
        game.endTurn();
        game.endTurn();
        // when I ask for the player in turn
  
        Player player = game.getPlayerInTurn();
        // that it should be Findus
        assertThat(player, is(Player.FINDUS));
  }


// Game Deck
  @Test
  public void shouldStartWithThreeCards(){
    // When given a game
    // Player should start with three cards
    int count = game.getHandSize(Player.FINDUS);
    assertThat(count, is(3));
  }
  
  @Test
  public void shouldHaveUnoDosTresCardsInitially() {
    // Given a game, Findus has 3 cards in hand
    
    // And these are ordered Tres, Dos, Uno in slot 0,1,2

    // When I pick card 0 
    Card cardZero = game.getCardInHand(Player.FINDUS, 0);
    Card cardOne = game.getCardInHand(Player.FINDUS, 1);
    Card cardTwo = game.getCardInHand(Player.FINDUS, 2);

    // Assert card is correct
    assertThat(cardZero.getName(),is(GameConstants.TRES_CARD));
    assertThat(cardOne.getName(),is(GameConstants.DOS_CARD));
    assertThat(cardTwo.getName(),is(GameConstants.UNO_CARD));

  }

  @Test
  public void dosHasAttributesTwoTwoTwo() {
    // given a game and Findus at turn
    Player player = game.getPlayerInTurn();

    // get card dos
    Card dos = game.getCardInHand(player, 1);

    // For card does assert its mana, health and attack
    assertThat(dos.getAttack(),is(2));
    assertThat(dos.getHealth(),is(2));
    assertThat(dos.getManaCost(),is(2));
  }

  
}
