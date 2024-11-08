package hotstone.Standard.Unit;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.SemiStoneFactory;
import hotstone.framework.EffectStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.framework.IndexStrategy;
import hotstone.standard.StandardGame;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.testClasses.SpyGame;
import hotstone.variants.EffectStrategy.AdjustMinionAttackEffectStrategy;

public class UnitTestSemiStone {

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
