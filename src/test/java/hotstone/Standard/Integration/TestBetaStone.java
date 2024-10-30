package hotstone.Standard.Integration;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.BetaStoneFactory;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
import hotstone.utility.TestHelper;

public class TestBetaStone {
    private StandardGame game;

    /** Fixture for BetaStone testing. */
    @BeforeEach
    public void setUp() {
        game = new StandardGame(new BetaStoneFactory());
    }

    // Win condition

    @Test
    public void whenPeddersenHitsZeroHealthFindusIsWinner() {
        // given a game where we set peddersens health to 0
        game.adjustHeroHealth(Player.PEDDERSEN, -21);
        // then getWinner should return Findus
        assertThat(game.getWinner(), is(Player.FINDUS));
    }

    @Test
    public void findusIsNotWinnerAfterTurnFour() {
        // given a game where no hero loses health
        // then after turn 4 no winner should be found
        TestHelper.advanceGameNRounds(game, 5);
        assertThat(game.getWinner(), is(nullValue()));
    }

    // Mana production
    @Test
    public void findusManaIsFiveAtTurnFive() {
        // given a game, when turn number is 8
        TestHelper.advanceGameNRounds(game, 4);
        Hero hero = game.getHero(Player.FINDUS);
        // then mana of hero should be 5
        assertThat(game.getTurnNumber(), is(8));
        assertThat(hero.getMana(), is(5));
    }

    @Test
    public void peddersenManaTurnTenIsSeven() {
        // given a game, when turn number is 8
        TestHelper.advanceGameNRounds(game, 9);
        Hero hero = game.getHero(Player.PEDDERSEN);
        // then mana of hero should be 5
        assertThat(hero.getMana(), is(7));
    }
}
