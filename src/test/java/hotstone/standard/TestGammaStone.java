package hotstone.standard;

import java.util.HashMap;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.Hero;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.utility.TestHelper;
import hotstone.variants.alphaManaStrategy;
import hotstone.variants.babyHeroStrategy;
import hotstone.variants.gammaWinningStrategy;
import hotstone.variants.thaiChefHeroStrategy;

public class TestGammaStone {
    private StandardHotStoneGame game;

    /** Fixture for AlphaStone testing. */
    @BeforeEach
    public void setUp() {
        WinningStrategy winningStrategy = new gammaWinningStrategy();
        ManaStrategy manaStrategy = new alphaManaStrategy();
        HeroStrategy findusHeroStrategy = new thaiChefHeroStrategy();
        HeroStrategy peddersenHeroStrategy = new babyHeroStrategy();
        HashMap<Player,HeroStrategy> heroStrategyMap = new HashMap<>();
        heroStrategyMap.put(Player.FINDUS,findusHeroStrategy);
        heroStrategyMap.put(Player.PEDDERSEN,peddersenHeroStrategy);
        game = new StandardHotStoneGame(winningStrategy,manaStrategy, heroStrategyMap);
    }

    // Winning condition
    @Test
    public void turnThreePeddersenWins() {
        // Given a game, after round 3
        TestHelper.advanceGameNRounds(game, 3);

        // Assert that Peddersen is the winner
        assertThat(game.getWinner(),is(Player.PEDDERSEN));
    }

    @Test
    public void findusPlaysUnoNoWinnerAtTurnThree() {
        // Given a game, where Findus plays Uno
        Player findus = game.getPlayerInTurn();

        Card uno = game.getCardInHand(findus, 2);
        game.playCard(findus, uno, 0);

        // Advance game with 2 rounds
        TestHelper.advanceGameNRounds(game, 2);
        
        // Assert that there is no winner
        assertThat(game.getWinner(), is(nullValue()));
    }

    @Test
    public void findusPlaysUnoAfterTurnThreeFindusWins() {
        // Given a game, where Findus plays Uno
        Player findus = game.getPlayerInTurn();

        Card uno = game.getCardInHand(findus, 2);
        game.playCard(findus, uno, 0);

        // Advance game with 3 rounds
        TestHelper.advanceGameNRounds(game, 3);

        // Assert that Findus is the winner
        assertThat(game.getWinner(),is(findus));
    }

    @Test
    public void findusAndPeddersenPlaysUnoNoWinner() {
        // Given a game and Findus plays card Uno
        Card unoFindus = game.getCardInHand(Player.FINDUS, 2);
        game.playCard(Player.FINDUS, unoFindus, 0);

        game.endTurn();

        // Peddersen plays card Uno
        Card unoPeddersen = game.getCardInHand(Player.PEDDERSEN, 2);
        game.playCard(Player.PEDDERSEN, unoPeddersen, 0);

        // Advance game 3 rounds
        TestHelper.advanceGameNRounds(game, 3);

        // Assert that no winners
        assertThat(game.getWinner(),is(nullValue()));
    }

    // Hero
    @Test
    public void findusHeroOfTypeThaiChef() {
        // given a game, findus has hero of type ThaiChef
        Hero hero = game.getHero(Player.FINDUS);
        assertThat(hero.getType(), is(GameConstants.THAI_CHEF_HERO_TYPE));
    }
}