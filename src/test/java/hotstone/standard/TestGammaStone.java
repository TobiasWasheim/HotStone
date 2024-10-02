package hotstone.standard;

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
import hotstone.framework.WinningStrategy;
import hotstone.utility.TestHelper;
import hotstone.variants.DeckBuildingStrategy.SpanishDeckBuildingStrategy;
import hotstone.variants.HeroStrategy.DanishChefHeroStrategy;
import hotstone.variants.HeroStrategy.ThaiChefHeroStrategy;
import hotstone.variants.ManaStrategy.ConstantThreeManaStrategy;
import hotstone.variants.WinningStrategy.FieldEmptyWinningStrategy;

public class TestGammaStone {
    private StandardGame game;

    /** Fixture for GammaStone testing. */
    @BeforeEach
    public void setUp() {
        WinningStrategy winningStrategy = new FieldEmptyWinningStrategy();
        ManaStrategy manaStrategy = new ConstantThreeManaStrategy();
        HeroStrategy findusHeroStrategy = new ThaiChefHeroStrategy();
        HeroStrategy peddersenHeroStrategy = new DanishChefHeroStrategy();
        HashMap<Player,HeroStrategy> heroStrategyMap = new HashMap<>();
        heroStrategyMap.put(Player.FINDUS,findusHeroStrategy);
        heroStrategyMap.put(Player.PEDDERSEN,peddersenHeroStrategy);
        DeckBuildingStrategy deckBuildingStrategy = new SpanishDeckBuildingStrategy();
        game = new StandardGame(winningStrategy,manaStrategy, heroStrategyMap, deckBuildingStrategy);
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

    @Test
    public void peddersenHeroOfTypeDanishChef() {
        // given a game, findus has hero of type ThaiChef
        Hero hero = game.getHero(Player.PEDDERSEN);
        assertThat(hero.getType(), is(GameConstants.DANISH_CHEF_HERO_TYPE));
    }

    @Test 
    public void findusHeroPowerHasCorrectDescription() {
        // given findus hero
        Hero hero = game.getHero(Player.FINDUS);
        // hero power description should return correct string
        assertThat(hero.getEffectDescription(), is("Deal 2 damage to opponent hero"));
    }

    @Test 
    public void peddersenHeroPowerHasCorrectDescription() {
        // given findus hero
        Hero hero = game.getHero(Player.PEDDERSEN);
        // hero power description should return correct string
        assertThat(hero.getEffectDescription(), is("Summon Sovs card"));
    }

    @Test 
    public void findusUsesHeroPowerAndPeddersenTakesTwoDamage() {
        // given a game
        Player findus = game.getPlayerInTurn();
        Player peddersen = Player.computeOpponent(findus);
        int peddersenHealth = game.getHero(peddersen).getHealth();

        game.usePower(findus);
        
        // then peddersen should 2 less health
        assertThat(game.getHero(peddersen).getHealth(), is(peddersenHealth-2));
    }

    @Test 
    public void peddersenUsesHeroPowerAndSovsIsOnField() {
        // given a game where peddersen uses power
        game.endTurn();
        Player peddersen = game.getPlayerInTurn();
        int fieldSize = game.getFieldSize(peddersen);
        game.usePower(peddersen);
        
        // then peddersens field should have Sovs card on index 0
        assertThat(game.getCardInField(peddersen, 0).getName(), is("Sovs"));
        // and field size should be +1
        assertThat(game.getFieldSize(peddersen), is(fieldSize+1));
    }
}