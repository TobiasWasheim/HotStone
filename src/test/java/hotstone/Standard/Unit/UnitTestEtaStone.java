package hotstone.Standard.Unit;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.EtaStoneFactory;
import hotstone.framework.EffectStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.framework.IndexStrategy;
import hotstone.standard.StandardGame;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.testClasses.SpyGame;
import hotstone.variants.EffectStrategy.AdjustHeroHealthEffectStrategy;
import hotstone.variants.EffectStrategy.AdjustMinionAttackEffectStrategy;
import hotstone.variants.EffectStrategy.DrawCardEffectStrategy;
import hotstone.variants.EffectStrategy.RemoveMinionEffectStrategy;


public class UnitTestEtaStone {

    private StandardGame game;
    private SpyGame spyGame;
    private DeterminedIndexStrategy testIndexStrategy;

    // Fixture for DeltaStone testing
    @BeforeEach
    public void setUp() {
        this.testIndexStrategy = new DeterminedIndexStrategy();
        
        game = new StandardGame(new EtaStoneFactory() {
            @Override
            public IndexStrategy createIndexStrategy() {
                return testIndexStrategy;
            }
        });
        spyGame = new SpyGame();

       
    
  }

    // Card effect unit tests
    @Test
    public void brownRiceHasCorrectEffect(){
        EffectStrategy brEffect = new AdjustHeroHealthEffectStrategy(spyGame,PlayerTarget.OPPONENT,-1);

        // when the effect is executed
        brEffect.executeEffect();

        // the last call to game is adjustCardAttack(Brown Rice,1)
        assertThat(spyGame.lastCall(),is("adjustHeroHealth(PEDDERSEN,-1)"));
    }

    @Test
    public void tomatSaladHasCorrectEffect() {
        // given the card TomatSalad
        EffectStrategy tomatoSaladEffect = new AdjustMinionAttackEffectStrategy(spyGame, PlayerTarget.SELF, 1, this.testIndexStrategy);

        // when the effect is executed
        tomatoSaladEffect.executeEffect();

        // the last call to game is adjustCardAttack(Brown Rice,1)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(,1)"));
    }

    @Test
    public void pokeBowlHasCorrectEffect() {
        // given the card PokeBowl
        EffectStrategy pbEffect = new AdjustHeroHealthEffectStrategy(spyGame, PlayerTarget.SELF, 2);

        // when the effect is executed
        pbEffect.executeEffect();


        // the last call to game is adjustHeroHealth(Player.FINDUS,2)
        assertThat(spyGame.lastCall(), is("adjustHeroHealth(FINDUS,2)"));
    }

    @Test
    public void noodleSoupHasCorrectEffect() {
        // given the card Noodle Soup
        EffectStrategy nsEffect = new DrawCardEffectStrategy(spyGame, 1);

        // when the effect is executed
        nsEffect.executeEffect();


        // the last call to game is drawCardFor(FINDUS)
        assertThat(spyGame.lastCall(), is("drawCardFor(FINDUS)"));
    }

    @Test
    public void springRollsHasCorrectEffect() {
        // given the card spring roll
        EffectStrategy srEffect = new RemoveMinionEffectStrategy(spyGame, PlayerTarget.SELF, this.testIndexStrategy);

        // when the effect is executed
        srEffect.executeEffect();


        // the last call to game is removeCardFromFieldIfDead(Brown Rice)
        assertThat(spyGame.lastCall(), is("adjustCardHealth(,0)"));
    }

    @Test
    public void bakedSalmonHasCorrectEffect() {
        // given the card Baked Salmon
        EffectStrategy bsEffect = new AdjustMinionAttackEffectStrategy(spyGame, PlayerTarget.OPPONENT, 2, this.testIndexStrategy);

        // when the effect is executed
        bsEffect.executeEffect();
        // the last call to game is adjustCardAttack(Brown Rice,2)
        assertThat(spyGame.lastCall(),is("adjustCardAttack(,2)"));
    }
}