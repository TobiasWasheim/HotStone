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

import java.util.HashMap;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Hero;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.framework.WinningStrategy;
import hotstone.utility.TestHelper;
import hotstone.variants.DeckBuildingStrategy.SpanishDeckBuildingStrategy;
import hotstone.variants.HeroStrategy.BabyHeroStrategy;
import hotstone.variants.ManaStrategy.ConstantThreeManaStrategy;
import hotstone.variants.WinningStrategy.FindusTurnFourWinningStrategy;

/** Template for your own ongoing TDD process.
 * Fill it out until you have covered all
 * requirements for the alpha stone game.
 */
public class TestAlphaStone {
  private StandardGame game;

  /** Fixture for AlphaStone testing. */
  @BeforeEach
  public void setUp() {
      WinningStrategy winningStrategy = new FindusTurnFourWinningStrategy();
      ManaStrategy manaStrategy = new ConstantThreeManaStrategy();
      HeroStrategy findusHeroStrategy = new BabyHeroStrategy();
      HeroStrategy peddersenHeroStrategy = new BabyHeroStrategy();
      HashMap<Player,HeroStrategy> heroStrategyMap = new HashMap<>();
      DeckBuildingStrategy deckBuildingStrategy = new SpanishDeckBuildingStrategy();

      
      heroStrategyMap.put(Player.FINDUS,findusHeroStrategy);
      heroStrategyMap.put(Player.PEDDERSEN,peddersenHeroStrategy);
      game = new StandardGame(winningStrategy,manaStrategy, heroStrategyMap, deckBuildingStrategy);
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
    TestHelper.advanceGameNRounds(game, 1);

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

  @Test
  public void shouldHaveTresAtIndex0AfterPlayingDos() {
    // Given a game
    // Findus plays card Dos from index 1 in hand
    Player player = game.getPlayerInTurn();
    Card card = game.getCardInHand(player, 1);
    game.playCard(player, card, 0);

    // Then Tres should be at index 0 in hand
    Card cardTres = game.getCardInHand(player, 0);
    assertThat(cardTres.getName(), is(GameConstants.TRES_CARD));

    // And Uno should be at index 1
    Card cardUno = game.getCardInHand(player, 1);
    assertThat(cardUno.getName(), is(GameConstants.UNO_CARD));
  }

  @Test
  public void peddersenShouldHaveThreeCardsAfterFindusPlaysACard() {
    //Given a game, when findus plays a card
    Player player = game.getPlayerInTurn();
    Card card = game.getCardInHand(player, 1);
    game.playCard(player, card, 0);
    
    //Then peddersen should have 3 cards in hand
    assertThat(game.getHandSize(Player.PEDDERSEN),is(3));
  }

  @Test
  public void findusShouldHaveTwoCardsAfterFindusPlaysACard() {
    //Given a game, when findus plays a card
    Player player = game.getPlayerInTurn();
    Card card = game.getCardInHand(player, 1);
    game.playCard(player, card, 0);
    
    //Then findus should have 2 cards in hand
    assertThat(game.getHandSize(player),is(2));
  }

  @Test
  public void whenItIsFindusTurnAgainShouldHaveCuatroAtIndex0(){
    //Given a game and findus end his turn, and peddersen also ends his turn
    TestHelper.advanceGameNRounds(game, 1);

    //Then Findus should have Cuatro at index 0
    Player player = game.getPlayerInTurn();
    Card card = game.getCardInHand(player, 0);
    assertThat(card.getName(), is(GameConstants.CUATRO_CARD));
  }

  @Test
  public void findusTakesTwoDamageWhenCardDeckIsEmpty() {
    // Given a game and findus draws all cards in deck (five turns)

    Player findus = game.getPlayerInTurn();
    Hero findusHero = game.getHero(findus);
    int findusHealth = findusHero.getHealth();

    while (game.getDeckSize(findus) > 0) {
      game.endTurn();
    }

    TestHelper.advanceGameNRounds(game, 1);
    
    assertThat(game.getDeckSize(findus),is(0));
    assertThat(findusHero.getHealth(),is(findusHealth-2));
  }

  @Test
  public void peddersenTurnDeckSizeGoDownByOne() {
    // Given a game 
    game.endTurn();
    Player peddersen = game.getPlayerInTurn();

    int deckSize = game.getDeckSize(peddersen);

    // When it is his turn again
    TestHelper.advanceGameNRounds(game, 1);


    // Assert that peddersen decksize is one smaller
    assertThat(game.getDeckSize(peddersen),is(deckSize-1));
  }

  // Hero Mana 

  @Test
  public void findusHeroHasMana3AndHealth21() {
    
    // Given a game where it is Findus turn
    Player player = game.getPlayerInTurn();
    Hero hero = game.getHero(player);

    // assert that Findus hero has mana 3
    assertThat(hero.getMana(), is(3));

    // assert that Findus hero has health 21
    assertThat(hero.getHealth(), is(21));
  }

  @Test
  public void peddersenPlaysDosManaAvailableLessThanTwo() {
    // Given a game
    // Peddersens turn
    game.endTurn();
    Player player = game.getPlayerInTurn();

    // get hero and mana before playing card
    int mana = game.getMana(player);
    
    // get card in hand
    Card card = game.getCardInHand(player,2);

    assertThat(card.getName(), is(GameConstants.DOS_CARD));
    // Play card Dos
    game.playCard(player, card, 0);

    // Assert that mana is two less after playing Dos
    assertThat(game.getMana(player), is(mana-2));

  }

  @Test
  public void afterFindusPlayedTresFindusCannotPlayDos() {
    // Given a game where findus plays Tres
    Player player = game.getPlayerInTurn();
    Card cardTres = game.getCardInHand(player, 0);
    assertThat(cardTres.getName(), is(GameConstants.TRES_CARD));
    game.playCard(player, cardTres, 0);

    // Then he cannot play Dos as well, and NOT_ENOUGH_MANA is returned
    Card cardDos = game.getCardInHand(player, 0);
    assertThat(cardDos.getName(), is(GameConstants.DOS_CARD));
    assertThat(game.playCard(player, cardDos, 0),is(Status.NOT_ENOUGH_MANA));
  }
 
  @Test
  public void afterFindusPlaysDosAtNextTurnFindusHasThreeMana() {
    // Given a game where findus plays Dos
    Player player = game.getPlayerInTurn();
    Card cardDos = game.getCardInHand(player, 1);
    game.playCard(player, cardDos, 0);
    //When it is findus next turn
    TestHelper.advanceGameNRounds(game, 1);

    // Then Findus should have 3 mana again
    assertThat(game.getMana(player), is(3));
  }

  // Hero Power
  @Test
  public void findusHeroPowerAllowedAndReturnsCute() {
    // Given a game 
    Player player = game.getPlayerInTurn();
    Hero hero = game.getHero(player);
    // then hero power should return cute
    assertThat(hero.getEffectDescription(), is("Cute"));
    // when findus uses power, then should be ok
    assertThat(game.usePower(player), is(Status.OK));
  }

  @Test
  public void findusHeroIsOfTypeBaby() {
    // Findus has hero of type Baby
    Player player = game.getPlayerInTurn();
    Hero hero = game.getHero(player);
    assertThat(hero.getType(), is(GameConstants.BABY_HERO_TYPE));
  }

  @Test
  public void findusUsesHeroPowerPeddersenCanAlsoUseHeroPower() {
    // Given a game
    Player findus = game.getPlayerInTurn();
    game.usePower(findus);
    game.endTurn();

    Player peddersen = game.getPlayerInTurn();
    assertThat(game.usePower(peddersen),is(Status.OK));
  }

  @Test
  public void findusUsesHeroPowerandUsesItAgainNextTurn() {
    // given a game
    Player findus = game.getPlayerInTurn();
    game.usePower(findus);
    TestHelper.advanceGameNRounds(game, 1);

    assertThat(game.usePower(findus),is(Status.OK));
  }

  @Test
  public void findusCannotUseHeroPowerTwiceInSameTurn() {
    // given a game
    Player findus = game.getPlayerInTurn();
    Hero hero = game.getHero(findus);
    int initialMana = hero.getMana();

    // Use power first time
    game.usePower(findus);

    // Assert mana is two less
    assertThat(hero.getMana(),is(initialMana-2));

    // assert that when findus uses power again is not allowed
    assertThat(game.usePower(findus),is(Status.POWER_USE_NOT_ALLOWED_TWICE_PR_ROUND));

  }

  // Field
  @Test
  public void findusPlaysUnoIsAllowedAndUnoIsOnField() {
    // Given a game
    Player player = game.getPlayerInTurn();
    Card unoCard = game.getCardInHand(player, 2);
    // Then findus plays Uno is allowed
    assertThat(game.playCard(player, unoCard, 0), is(Status.OK));
    // And Uno is at index 0 on field
    assertThat(game.getCardInField(player, 0), is(unoCard));
  }

  @Test
  public void findusAttackWithTresAgainstPeddersensUnoRemovesUnoFromField() {
    // given a game where findus plays tres
    Player findus = game.getPlayerInTurn();
    Card findusTres = game.getCardInHand(findus, 0);
    game.playCard(findus, findusTres, 0);

    // and peddersen plays Uno
    game.endTurn();
    Player peddersen = game.getPlayerInTurn();
    Card peddersenUno = game.getCardInHand(peddersen, 3);
    game.playCard(peddersen, peddersenUno, 0);
    game.endTurn();
    // when findusTres attacks peddersenUno should remove Uno from field
    assertThat(game.attackCard(findus, findusTres, peddersenUno), is(Status.OK));
    assertThat(game.getFieldSize(peddersen), is(0));
    // and findusTres is on field with 2 health
    Card tresAfter = game.getCardInField(findus, 0);
    assertThat(tresAfter.getHealth(), is(2));
  } 

  @Test
  public void findusFieldSizeShouldBeOnePlayingUno() {
    // Given a game where Findus plays Uno
    Player findus = game.getPlayerInTurn();
    Card uno = game.getCardInHand(findus, 2);

    game.playCard(findus, uno, 0);

    // Assert that fieldsize is one
    assertThat(game.getFieldSize(findus), is(1));
  }

  @Test
  public void findusPlaysUnoAndAttacksInSameTurn() {
    // Given a game and it's Peddersen's turn
    game.endTurn();
    Player peddersen = game.getPlayerInTurn();
    Card tres = game.getCardInHand(peddersen, 0);

    // Peddersen plays a card
    game.playCard(peddersen, tres, 0);
    
    // It becomes Findus turn
    game.endTurn();
    Player findus = game.getPlayerInTurn();
    Card uno = game.getCardInHand(findus, 2);

    // Findus plays Uno
    game.playCard(findus, uno, 0);

    // assert that Findus is not allowed to attack with Uno
    assertThat(game.attackCard(findus, uno, tres),is(Status.ATTACK_NOT_ALLOWED_FOR_NON_ACTIVE_MINION));
  }

  @Test
  public void whenPeddersenPlaysCardAndAttacksInSameTurnCardsDoNotTakeDamage(){
    // given a game where findus plays Tres
    Player findus = game.getPlayerInTurn();
    Card tres = game.getCardInHand(findus, 0);
    game.playCard(findus, tres, 0);

    // When peddersen plays Uno and attacks tres
    game.endTurn();
    Player peddersen = game.getPlayerInTurn();
    Card uno = game.getCardInHand(peddersen, 3);
    game.playCard(peddersen, uno, 0);
    game.attackCard(peddersen, uno, tres);

    // Assert that uno and tres have not lost health
    assertThat(uno.getHealth(), is(1));
    assertThat(tres.getHealth(), is(3));
  }

 @Test
 public void  findusUnoCannotAttackHeroTwiceInOneTurn(){
  // Given a game where findus plays uno
  Card card = game.getCardInHand(Player.FINDUS, 2);
  game.playCard(Player.FINDUS, card, 0);
  // On his next turn he attacks Peddersens hero
  TestHelper.advanceGameNRounds(game, 1);
  game.attackHero(Player.FINDUS, card);
  // Attacking the second time should not be allowed
  assertThat(game.attackHero(Player.FINDUS, card),is(Status.ATTACK_NOT_ALLOWED_FOR_NON_ACTIVE_MINION));
 }

 @Test
 public void  findusUnoCannotAttackHeroAndAttackCardInSameTurn(){
  // Given a game where findus plays uno and peddersen plays Dos
  Card uno = game.getCardInHand(Player.FINDUS, 2);
  game.playCard(Player.FINDUS, uno, 0);
  game.endTurn();
  Card dos = game.getCardInHand(Player.PEDDERSEN, 3);
  game.playCard(Player.PEDDERSEN, dos, 0);

  // On his next turn he attacks Peddersens hero
  game.endTurn();
  game.attackHero(Player.FINDUS, uno);

  // Attacking a card should then not be allowed
  assertThat(game.attackCard(Player.FINDUS, uno, dos),is(Status.ATTACK_NOT_ALLOWED_FOR_NON_ACTIVE_MINION));
 }

 @Test
 public void findusPlaysTresAtIndexZeroAndUnoAtIndexOne(){
  //given a game where findus plays tres at index 0
  Card tres = game.getCardInHand(Player.FINDUS, 0);
  game.playCard(Player.FINDUS, tres, 0);

  // when he plays uno at index 1
  TestHelper.advanceGameNRounds(game, 1);
  Card uno = game.getCardInHand(Player.FINDUS, 2);
  game.playCard(Player.FINDUS, uno, 1);

  // then uno should be at index 1 in field, and tres at index 0
  assertThat(game.getCardInField(Player.FINDUS, 1).getName(),is(GameConstants.UNO_CARD));
  assertThat(game.getCardInField(Player.FINDUS, 0).getName(),is(GameConstants.TRES_CARD));
 }

  // Win condition
  @Test
  public void findusWinsWhenTurnNumberEight() {
    // Given a game when turn number hits 8 it is findus' 4th turn
    for (int i = 0; i < 10; i++) {
      game.endTurn();
      if (game.getTurnNumber()==8){break;}
    }
    // then it is findus' 4th turn and he should be the winner
    assertThat(game.getWinner(), is(Player.FINDUS));
    
  }

  @Test
  public void findusIsNotWinnerBeforeTurnEight() {
    // Given a game when turn number hits 7
    for (int i = 0; i < 10; i++) {
      game.endTurn();
      if (game.getTurnNumber()==7){break;}
    }
    // then it is not yet findus' 4th turn and there should be no winner
    assertThat(game.getWinner(), is(nullValue()));
  }

  @Test
  public void whenPeddersenHitsZeroHealthFindusIsWinner(){
    // given a game where peddersens health is at 0 before turn 8
    StandardGame stdGame = (StandardGame) game;
    stdGame.adjustHeroHealth(Player.PEDDERSEN, -21);

    // then winner should be findus
    assertThat(stdGame.getHero(Player.PEDDERSEN).getHealth(), is(0));
    assertThat(stdGame.getHero(Player.FINDUS).getHealth(), is(21));
    assertThat(game.getTurnNumber(), is(0));
    assertThat(game.getWinner(), is(Player.FINDUS));
  }

  @Test
  public void whenFindusHitsZeroHealthPeddersenIsWinner(){
    // given a game where peddersens health is at 0 before turn 8
    StandardGame stdGame = (StandardGame) game;
    stdGame.adjustHeroHealth(Player.FINDUS, -21);

    // then winner should be findus
    assertThat(game.getHero(Player.FINDUS).getHealth(), is(0));
    assertThat(game.getWinner(), is(Player.PEDDERSEN));
  }

  @Test
  public void cardCannotAttackTwice() {
    // given a game where Findus 
    Player findus = game.getPlayerInTurn();
    Card Uno = game.getCardInHand(findus, 2);
    game.playCard(findus, Uno, 0);

    // end turn for Findus and Peddersen plays a card
    game.endTurn();
    Player peddersen = game.getPlayerInTurn();
    Card tres = game.getCardInHand(peddersen, 1);
    game.endTurn();
    // end turn and findus attacks card Tres and assert that status.OK
    assertThat(game.attackCard(findus, Uno, tres),is(Status.OK));

    // Assert that findus cannot attack twice
    assertThat(game.attackCard(findus, Uno, tres), is(Status.ATTACK_NOT_ALLOWED_FOR_NON_ACTIVE_MINION));
  }

  @Test
  public void cardCannotAttackCardOnOwnField() {
    // Given a game and Findus plays Uno and Dos
    Player findus = game.getPlayerInTurn();
    Card Uno = game.getCardInHand(findus, 2);
    Card Dos = game.getCardInHand(findus, 1);

    game.playCard(findus, Dos, 0);
    game.playCard(findus, Uno, 0);

    assertThat(game.getCardInField(findus, 0),is(Uno));
    assertThat(game.getCardInField(findus, 1),is(Dos));

    // end turn twice
    TestHelper.advanceGameNRounds(game, 1);
    
    // Findus attacks his own card. Assert that it is not allowed
    assertThat(game.attackCard(findus, Uno, Dos),is(Status.ATTACK_NOT_ALLOWED_ON_OWN_MINION));
  }

  @Test
  public void findusCannotAttackOutsideHisOwnTurn() {
    // given a game where findus plays uno
    Player findus = game.getPlayerInTurn();
    Card uno = game.getCardInHand(findus, 2);
    game.playCard(findus, uno, 0);
    game.endTurn();
    // and peddersen plays dos
    Player peddersen = game.getPlayerInTurn();
    Card dos = game.getCardInHand(peddersen, 2);
    game.playCard(peddersen, dos, 0);

    // when it is peddersens turn again, assert that findus cannot attack
    TestHelper.advanceGameNRounds(game, 1);

    assertThat(game.attackCard(findus, uno, dos), is(Status.NOT_PLAYER_IN_TURN)); 
  }

  @Test
  public void findusCannotAttackUsingPeddersensMinion() {
    // given a game where findus plays uno
    Player findus = game.getPlayerInTurn();
    Card tres = game.getCardInHand(findus, 2);
    game.playCard(findus, tres, 0);
    game.endTurn();
    // and peddersen plays dos
    Player peddersen = game.getPlayerInTurn();
    Card dos = game.getCardInHand(peddersen, 2);
    Card uno = game.getCardInHand(peddersen, 2);
    game.playCard(peddersen, dos, 0);
    game.playCard(peddersen, uno, 0);

    // when it is findus turn again and he tries to attack dos with uno, attack is not allowed
    TestHelper.advanceGameNRounds(game, 1);
    game.endTurn();
    assertThat(game.attackCard(findus, uno, dos),is(Status.NOT_OWNER));
  }

  @Test
  public void findusPlaysTresAndOnNextTurnAttacksPeddersenHero() {
    // given a game where findus plays tres
    Player findus = game.getPlayerInTurn();
    Card tres = game.getCardInHand(findus, 0);
    game.playCard(findus, tres, 0);

    // when it is findus again 
    game.endTurn();
    Player peddersen = game.getPlayerInTurn();

    game.endTurn();

    // then he attacks peddersens hero has status.OK
    assertThat(game.attackHero(findus, tres), is(Status.OK));

    // and peddersens hero has 18 health
    assertThat(game.getHero(peddersen).getHealth(), is(18));
  }

  @Test
  public void findusPlaysTresAndAttackHeroNotallowed() {
    // given a game where findus plays tres
    Player findus = game.getPlayerInTurn();
    Card tres = game.getCardInHand(findus, 0);
    game.playCard(findus, tres, 0);

    // then he attacks peddersens hero but is not allowed for non active minion
    assertThat(game.attackHero(findus, tres), is(Status.ATTACK_NOT_ALLOWED_FOR_NON_ACTIVE_MINION));
  }

  @Test
  public void peddersenCannotPlayFindusCards() {
    // given a game where it is peddersens turn
    game.endTurn();
    // when pedderden tries to play one of findus cards, should return status.NOT_OWNER
    Player peddersen = Player.PEDDERSEN;
    Card findusTres = game.getCardInHand(Player.FINDUS, 0);
    assertThat(game.playCard(peddersen, findusTres, 0),is(Status.NOT_OWNER));
  }
}
