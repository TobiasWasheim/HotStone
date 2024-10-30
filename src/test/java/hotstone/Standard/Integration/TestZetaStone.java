package hotstone.Standard.Integration;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.ZetaStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
import hotstone.utility.TestHelper;

public class TestZetaStone {
    private StandardGame game;

    /** Fixture for ZetaStone testing. */
    @BeforeEach
    public void setUp() {
        game = new StandardGame(new ZetaStoneFactory());
    }

    // Winning condition
    @Test
    public void turnTwoBothFieldsAreEmptyNoWinner(){
        //Given a game at turn 2
        TestHelper.advanceGameNRounds(game, 1);
        //And both boards are empty
        assertThat(game.getFieldSize(Player.FINDUS), is(0));
        assertThat(game.getFieldSize(Player.PEDDERSEN), is(0));

        //then no winner should be found
        assertThat(game.getWinner(), is(nullValue()));
    }

    @Test
    public void turnFourFindusFieldEmptyPeddersenFieldHasUnoPeddersenWins(){
        //Given a game at turn 1
        game.endTurn();
        Card uno = game.getCardInHand(Player.PEDDERSEN, 3);
        game.playCard(Player.PEDDERSEN, uno, 0);
        //And turn is 4, findus field is empty, peddersen has uno in field
        TestHelper.advanceGameNRounds(game, 3);
        assertThat(game.getFieldSize(Player.FINDUS), is(0));
        assertThat(game.getFieldSize(Player.PEDDERSEN), is(1));

        //then peddersen should be winner
        assertThat(game.getWinner(), is(Player.PEDDERSEN));
    }

    @Test
    public void turnFiveBothFieldsHaveUnoNoWinner(){
        //Given a game at turn 1
        Card findusUno = game.getCardInHand(Player.FINDUS, 2);
        game.playCard(Player.FINDUS, findusUno, 0);
        game.endTurn();
        Card peddersenUno = game.getCardInHand(Player.PEDDERSEN, 3);
        game.playCard(Player.PEDDERSEN, peddersenUno, 0);
        TestHelper.advanceGameNRounds(game, 4);
        //When turn number is 5 both fields have one card
        assertThat(game.getFieldSize(Player.FINDUS), is(1));
        assertThat(game.getFieldSize(Player.PEDDERSEN), is(1));

        //then no winner should be found
        assertThat(game.getWinner(), is(nullValue()));
    }

    @Test
    public void turnSevenPeddersenHealthZeroWinnerIsFindus(){
        //Given a game at turn 7
        TestHelper.advanceGameNRounds(game, 6);
        //When Peddersen loses all his health
        StandardGame stdGame = (StandardGame) game;
        stdGame.adjustHeroHealth(Player.PEDDERSEN, -21);

        //then findus is winner
        assertThat(game.getWinner(), is(Player.FINDUS));
    }

    @Test
    public void turnSevenFindusFieldEmptyPeddersenFieldsHasUnoNoWinner(){
        //Given a game at turn 1
        game.endTurn();
        Card uno = game.getCardInHand(Player.PEDDERSEN, 3);
        game.playCard(Player.PEDDERSEN, uno, 0);

        //And turn is 4, findus field is empty, peddersen field has one card
        TestHelper.advanceGameNRounds(game, 6);
        assertThat(game.getFieldSize(Player.FINDUS), is(0));
        assertThat(game.getFieldSize(Player.PEDDERSEN), is(1));

        //then there is no winner         
        assertThat(game.getWinner(), is(nullValue()));
    }
}