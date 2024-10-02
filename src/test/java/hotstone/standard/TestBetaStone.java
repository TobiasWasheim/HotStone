package hotstone.standard;

import java.util.HashMap;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.Hero;
import hotstone.framework.HeroStrategy;
import hotstone.framework.ManaStrategy;
import hotstone.framework.Player;
import hotstone.framework.WinningStrategy;
import hotstone.utility.TestHelper;
import hotstone.variants.DeckBuildingStrategy.SpanishDeckBuildingStrategy;
import hotstone.variants.HeroStrategy.BabyHeroStrategy;
import hotstone.variants.ManaStrategy.LinearManaStrategy;
import hotstone.variants.WinningStrategy.HealthZeroWinningStrategy;

public class TestBetaStone {
    private StandardGame game;

    /** Fixture for BetaStone testing. */
    @BeforeEach
    public void setUp() {
        WinningStrategy winningStrategy = new HealthZeroWinningStrategy();
        ManaStrategy manaStrategy = new LinearManaStrategy();
        HeroStrategy findusHeroStrategy = new BabyHeroStrategy();
        HeroStrategy peddersenHeroStrategy = new BabyHeroStrategy();
        HashMap<Player,HeroStrategy> heroStrategyMap = new HashMap<>();
        DeckBuildingStrategy deckBuildingStrategy = new SpanishDeckBuildingStrategy();
        heroStrategyMap.put(Player.FINDUS,findusHeroStrategy);
        heroStrategyMap.put(Player.PEDDERSEN,peddersenHeroStrategy);
        game = new StandardGame(winningStrategy,manaStrategy, heroStrategyMap, deckBuildingStrategy);
    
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
