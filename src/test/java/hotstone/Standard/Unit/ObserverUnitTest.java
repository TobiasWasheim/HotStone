package hotstone.Standard.Unit;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.SemiStoneFactory;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.testClasses.SpyGameObserver;
import hotstone.utility.TestHelper;

public class ObserverUnitTest {

    private StandardGame game;
    private SpyGameObserver spyGame;
    private DeterminedIndexStrategy testIndexStrategy;

    @BeforeEach
    public void setUp() {
        this.testIndexStrategy = new DeterminedIndexStrategy();
        
        game = new StandardGame(new SemiStoneFactory() {
            @Override
            public IndexStrategy createIndexStrategy() {
                return testIndexStrategy;
            }
            
        });
        
        spyGame = new SpyGameObserver();
        game.addObserver(spyGame);    
  }

  @Test
  public void danishChefUsesPower() {
    // given a game with findus as danishChef
    this.testIndexStrategy = new DeterminedIndexStrategy();
    testIndexStrategy.setIndex(1);

    this.game = new StandardGame(new SemiStoneFactory() {
        @Override
        public IndexStrategy createIndexStrategy() {
            return testIndexStrategy;
        }
    });
    game.addObserver(spyGame);

    // Findus uses power in second round
    TestHelper.advanceGameNRounds(game, 1);
    game.usePower(Player.FINDUS);

    

    System.out.println(spyGame.callList());

    assertThat(game.getFieldSize(Player.FINDUS), is(1));

    assertThat(spyGame.callList().contains("onUsePower(FINDUS)"),is(true));
    assertThat(spyGame.callList().contains("onHeroUpdate(FINDUS)"),is(true));
    assertThat(spyGame.callList().contains("onPlayCard(FINDUS,Sovs,0)"),is(true));

    

  }

  @Test
  public void findusEndsHisTurn() {}

  @Test
  public void findusPlaysBrownRice() {}

  @Test
  public void findusAttacksPeddersenHeroWithBrownRice() {}

  @Test
  public void peddersenAttacksFindusBrownRiceWithTomatoSalad() {}

  @Test
  public void peddersenLosesAllHealthFindusWins() {}

}
