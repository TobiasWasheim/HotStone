package hotstone.Standard.Integration;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.SemiStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.EffectStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardGame;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.testClasses.SpyGame;
import hotstone.utility.TestHelper;
import hotstone.variants.EffectStrategy.AdjustMinionAttackEffectStrategy;

public class TestSemiStone {

    private StandardGame game;
    private SpyGame spyGame;
    private DeterminedIndexStrategy testIndexStrategy;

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
    public void tomatSaladHasCorrectEffect() {
        // given the card TomatSalad
        EffectStrategy tomatoSaladEffect = new AdjustMinionAttackEffectStrategy(spyGame, PlayerTarget.SELF, 1, this.testIndexStrategy);

        // when the effect is executed
        tomatoSaladEffect.executeEffect();

        // the last call to game is adjustCardAttack(Brown Rice,1)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(,1)"));
    }

}