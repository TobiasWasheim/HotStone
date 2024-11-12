package hotstone.Standard.Unit;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.factories.SemiStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
import hotstone.testClasses.DeterminedIndexStrategy;
import hotstone.testClasses.SpyGameObserver;
import hotstone.utility.TestHelper;

public class ObserverUnitTest {

    private StandardGame game;
    private SpyGameObserver spyObserver;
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

    // Findus uses power in second round
    TestHelper.advanceGameNRounds(game, 1);
    spyObserver = new SpyGameObserver();
    game.addObserver(spyObserver);
    game.usePower(Player.FINDUS);

    assertThat(game.getFieldSize(Player.FINDUS), is(1));

    assertThat(spyObserver.callList().contains("onUsePower(FINDUS)"),is(true));
    assertThat(spyObserver.callList().contains("onHeroUpdate(FINDUS)"),is(true));
    assertThat(spyObserver.callList().contains("onPlayCard(FINDUS,Sovs,0)"),is(true));
  }

  @Test
  public void findusEndsHisTurn() {
    // Given a game
    // Findus ends his turn
    spyObserver = new SpyGameObserver();
    game.addObserver(spyObserver);    
    game.endTurn();
    assertThat(spyObserver.callList().contains("onChangeTurnTo(PEDDERSEN)"),is(true));

  }

  @Test
  public void findusPlaysBrownRice() {
    // Given a game
    // Make Brown Rice
    Card card = game.makeCard("Brown Rice", 1, 1, 1, Player.FINDUS, "");
    
    // Findus plays Brown Rice
    spyObserver = new SpyGameObserver();
    game.addObserver(spyObserver);
    game.playCard(Player.FINDUS, card, 0);
    // Assert
    assertThat(spyObserver.callList().contains("onPlayCard(FINDUS,Brown Rice,0)"), is(true));
  }

  @Test
  public void findusAttacksPeddersenHeroWithBrownRice() {
    // Given a game

    // Findus plays Brown Rice
    Card card = game.makeCard("Brown Rice", 1, 1, 1, Player.FINDUS, "");
    game.playCard(Player.FINDUS, card, 0);

    // Turn advances 1 round
    TestHelper.advanceGameNRounds(game, 1);

    // Findus attacks Peddersen's hero with Brown Rice
    spyObserver = new SpyGameObserver();
    game.addObserver(spyObserver);
    game.attackHero(Player.FINDUS, card);

    // Assert
    assertThat(spyObserver.callList().contains("onAttackHero(FINDUS,Brown Rice)"),is(true));
  }

  @Test
  public void peddersenAttacksFindusBrownRiceWithTomatoSalad() {
    // Given a game

    // Findus plays Brown Rice
    Card brownRice = game.makeCard("Brown Rice", 1, 1, 1, Player.FINDUS, "");
    game.playCard(Player.FINDUS, brownRice, 0);

    // End turn and Peddersen plays TomatoSalad
    game.endTurn();
    Card tomatoSalad = game.makeCard("Tomato Salad", 1, 1, 1, Player.PEDDERSEN, "");
    game.playCard(Player.PEDDERSEN, tomatoSalad, 0);

    // Advance round by 1
    TestHelper.advanceGameNRounds(game, 1);

    // Peddersen attacks Brown Rice with Tomato Salad
    spyObserver = new SpyGameObserver();
    game.addObserver(spyObserver);
    game.attackCard(Player.PEDDERSEN, tomatoSalad, brownRice);
    // Assert
    assertThat(spyObserver.callList().contains("onAttackCard(PEDDERSEN,Tomato Salad,Brown Rice)"),is(true));
  }

  @Test
  public void peddersenLosesAllHealthFindusWins() {
    // Given a game

    // Peddersen looses all health
    game.adjustHeroHealth(Player.PEDDERSEN, -game.getHero(Player.PEDDERSEN).getHealth());

    // Get winner
    spyObserver = new SpyGameObserver();
    game.addObserver(spyObserver);
    game.getWinner();

    // Assert 
    assertThat(spyObserver.callList().contains("onGameWon(FINDUS)"),is(true));

  }

}
