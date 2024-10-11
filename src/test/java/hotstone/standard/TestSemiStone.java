package hotstone.standard;

import java.util.ArrayList;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.SemiStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.testClasses.SpyGame;
import hotstone.utility.TestHelper;
import hotstone.variants.CardEffectStrategy.EffectDishDeckCardEffectStrategy;
import hotstone.variants.GameEffectsStrategy.EffectStrategy;

public class TestSemiStone {

    private StandardGame game;
    private SpyGame spyGame;
    private EffectDishDeckCardEffectStrategy cardEffectStrategy;
    private DeterminedIndexStrategy testIndexStrategy;
    private EffectStrategy effectStrategy;

    // Fixture for DeltaStone testing
    @BeforeEach
    public void setUp() {
        this.testIndexStrategy = new DeterminedIndexStrategy();
        
        game = new StandardGame(new SemiStoneFactory() {
            @Override
            public IndexStrategy createIndexStrategy() {
                return testIndexStrategy;
            }
        });
        spyGame = new SpyGame();
        effectStrategy = new EffectStrategy(spyGame);
        cardEffectStrategy = new EffectDishDeckCardEffectStrategy(effectStrategy, testIndexStrategy);
  }

  // Hero Type

  @Test
  public void findusHeroTypeThai() {
    // given a game
    this.testIndexStrategy = new DeterminedIndexStrategy();
    testIndexStrategy.setIndex(0);

    this.game = new StandardGame(new SemiStoneFactory() {
        @Override
        public IndexStrategy createIndexStrategy() {
            return testIndexStrategy;
        }
    });

    // findus hero type should be thai chef
    assertThat(game.getHero(Player.FINDUS).getType(), is(GameConstants.THAI_CHEF_HERO_TYPE)); 
  }

  @Test
  public void peddersenHeroTypeFrench() {
    // given a game
    this.testIndexStrategy = new DeterminedIndexStrategy();
    testIndexStrategy.setIndex(2);

    this.game = new StandardGame(new SemiStoneFactory() {
        @Override
        public IndexStrategy createIndexStrategy() {
            return testIndexStrategy;
        }
    });

    // peddersen hero type should be thai chef
    assertThat(game.getHero(Player.PEDDERSEN).getType(), is(GameConstants.FRENCH_CHEF_HERO_TYPE)); 
  }

  @Test
  public void findusHeroTypeItalian() {
    // given a game
    this.testIndexStrategy = new DeterminedIndexStrategy();
    testIndexStrategy.setIndex(3);

    this.game = new StandardGame(new SemiStoneFactory() {
        @Override
        public IndexStrategy createIndexStrategy() {
            return testIndexStrategy;
        }
    });

    // findus hero type should be thai chef
    assertThat(game.getHero(Player.FINDUS).getType(), is(GameConstants.ITALIAN_CHEF_HERO_TYPE)); 
  }

  @Test
  public void peddersenHeroTypeDanish() {
    // given a game
    this.testIndexStrategy = new DeterminedIndexStrategy();
    testIndexStrategy.setIndex(1);

    this.game = new StandardGame(new SemiStoneFactory() {
        @Override
        public IndexStrategy createIndexStrategy() {
            return testIndexStrategy;
        }
    });

    // peddersen hero type should be thai chef
    assertThat(game.getHero(Player.PEDDERSEN).getType(), is(GameConstants.DANISH_CHEF_HERO_TYPE)); 
  }

  // Mana production
  @Test
  public void findusHas6ManaAtTurn6() {
    // given a game, at round 6
    TestHelper.advanceGameNRounds(game,5);

    // then findus should have 6 mana
    assertThat(game.getMana(Player.FINDUS), is(6));
  }

  // Winner
  @Test
  public void PeddersenHas0HealthFindusIsWinner() {
    // given a game where peddersen has 0 health
    game.adjustHeroHealth(Player.PEDDERSEN, -21);

    // then winner should be findus
    assertThat(game.getWinner(), is(Player.FINDUS));
  }

  // deck building
  @Test
  public void findusFirstCardIsBrownRiceOrFrenchFries() {
    // given a game
    Card card = game.getCardInHand(Player.FINDUS, 2);

    // first card in should have 1 mana
    assertThat(card.getManaCost(), is(1));
  }

  // Card effect
  @Test
    public void tomatSaladHasCorrectEffectForIndexZero() {
        // given the card TomatSalad
        // when the effect is executed
        this.testIndexStrategy.setIndex(0);
        ArrayList<Card> field = new ArrayList<>();

        field.add(new StandardCard("Brown Rice", 1, 1, 1, Player.FINDUS, "Deal 1 damage to oponnent hero."));
        field.add(new StandardCard("Tomato Salad", 2, 2, 2, Player.FINDUS, "Add +1 attack to random minion."));
        cardEffectStrategy.setGameState(Player.FINDUS, field, null);
        cardEffectStrategy.executeTomatoSalad();
        // the last call to game is adjustCardAttack(Brown Rice,1)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(Brown Rice,1)"));
    }

}