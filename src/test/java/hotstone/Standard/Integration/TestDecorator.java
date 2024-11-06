package hotstone.Standard.Integration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.decorator.logDecorator;
import hotstone.decorator.logDecorator.printLog;
import hotstone.factories.AlphaStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
import hotstone.utility.TestHelper;

public class TestDecorator {
    private StandardGame realGame;
    private logDecorator game;

    /** Fixture for BetaStone testing. */
    @BeforeEach
    public void setUp() {
        realGame = new StandardGame(new AlphaStoneFactory());
        game = new logDecorator(realGame, printLog.ON);
        System.out.println("\nGame Log");
        System.out.println("-----------------");
    }
    @AfterEach
    public void atEnd() {
        System.out.println("----------------\n");
    }

    @Test
    public void findusPlaysTresAtIndex0() {
        // Given a game where findus plays tres
        Card tres = realGame.makeCard("Tres", 1, 1, 1, Player.FINDUS, "effectDescription");
        game.playCard(Player.FINDUS, tres, 0);

        //Manual check of log
    }

    @Test
    public void findusEndsHisTurn() {
        // Given a game where findus ends his turn
        game.endTurn();

        // Manual check of log
    }

    @Test
    public void PeddersenAttacksHeroWithUno() {
        // Given a game
        Card uno = realGame.makeCard("Uno", 1, 1, 1, Player.PEDDERSEN, "effectDescription");
        game.endTurn();
        // Peddersen plays uno and attacks hero with uno
        game.playCard(Player.PEDDERSEN, uno, 0);
        TestHelper.advanceGameNRounds(game, 1);
        game.attackHero(Player.PEDDERSEN, uno);
    }

    @Test
    public void findusUsesHeroPower() {
        //Given a game where findus uses hero power
        game.usePower(Player.FINDUS);

        // Manual check log
    }

}