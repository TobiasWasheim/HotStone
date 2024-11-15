/*
 * Copyright (C) 2022 - 2024. Henrik Bærbak Christensen, Aarhus University.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 *
 * You may obtain a copy of the License at
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package hotstone.domain2gui;

import java.awt.event.MouseEvent;
import java.util.ArrayList;

import hotstone.factories.SemiStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.DeckBuildingStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
import hotstone.variants.DeckBuildingStrategy.EffectDishDeckBuildingStrategy;
import hotstone.variants.EffectStrategy.AdjustHeroHealthEffectStrategy;
import hotstone.variants.EffectStrategy.AdjustMinionAttackEffectStrategy;
import hotstone.variants.EffectStrategy.DrawCardEffectStrategy;
import hotstone.variants.EffectStrategy.RemoveMinionEffectStrategy;
import hotstone.variants.IndexStrategy.RandomIndexStrategy;
import hotstone.view.core.HotStoneDrawing;
import hotstone.view.core.HotStoneDrawingType;
import hotstone.view.core.HotStoneFactory;
import minidraw.framework.DrawingEditor;
import minidraw.standard.MiniDrawApplication;
import minidraw.standard.NullTool;

/** Visual tests of the ability of HotStoneDrawing to respond to
 * observer events notified by the Game instance - i.e. the Domain
 * to the GUI flow of events.
 */
public class ShowUpdateSemiStone {
  public static void main(String[] args) {
    // TODO: Replace the below assignment into a stable and well
    // tested variant of HotStone
    Game game = new StandardGame(new SemiStoneFactory() {
      @Override
      public DeckBuildingStrategy createDeckBuildingStrategy() {

        return new EffectDishDeckBuildingStrategy() {

          @Override
          public ArrayList<Card> buildDeck(StandardGame game, Player who) {
          ArrayList deck = new ArrayList<>();
          
          for (int i = 0; i < 2; i++) {
            deck.add(game.makeCard("Noodle Soup", 4, 5, 3, who, "Draw a card.",
                                        new DrawCardEffectStrategy(game, 1)));
            deck.add(game.makeCard("Brown Rice", 1, 1, 2, who, "Deal 1 damage to opponent hero.", 
                                        new AdjustHeroHealthEffectStrategy(game,PlayerTarget.OPPONENT,-1)));
            deck.add(game.makeCard("French Fries", 1, 2, 1, who, ""));
            deck.add(game.makeCard("Green Salad", 2, 2, 3, who, ""));
            deck.add(game.makeCard("Tomato Salad", 2, 3, 2, who, "Add +1 attack to random minion.",
                                        new AdjustMinionAttackEffectStrategy(game, PlayerTarget.SELF, 1, new RandomIndexStrategy())));
            deck.add(game.makeCard("Poke Bowl", 3, 2, 4, who, "Restore +2 health to hero.",
                                        new AdjustHeroHealthEffectStrategy(game, PlayerTarget.SELF, 2)));
            deck.add(game.makeCard("Pumpkin Soup", 4, 2, 7, who, ""));
            deck.add(game.makeCard("Spring Rolls", 5, 3, 7, who, "Destroy a random opponent minion.",
                                        new RemoveMinionEffectStrategy(game, PlayerTarget.OPPONENT, new RandomIndexStrategy())));
            deck.add(game.makeCard("Baked Salmon", 5, 8, 2, who, "Add +2 attack to random opponent minion.",
                                        new AdjustMinionAttackEffectStrategy(game, PlayerTarget.OPPONENT, 2, new RandomIndexStrategy())));
        }
          return deck;
        }};
      }
    });
    // Game game = new StandardGame(new AlphaStoneFactory());
    DrawingEditor editor = 
      new MiniDrawApplication( "Click anywhere to progress in an update sequence...",
                               new HotStoneFactory(game, Player.FINDUS,
                                       HotStoneDrawingType.HOTSEAT_MODE) );
                                       
    System.out.println("testCase1");
    editor.open();
    System.out.println("testCase2");
    editor.setTool( new TriggerGameUpdateToolSemiStone(editor, game) );
  }
}

/** A tool whose only purpose is to trigger a new, visual,
 * test case for each click that the user makes.
 */
class TriggerGameUpdateToolSemiStone extends NullTool {
  private DrawingEditor editor;
  private Game game;
  private int count;

  public TriggerGameUpdateToolSemiStone(DrawingEditor editor, Game game) {
    this.editor = editor;
    this.game = game;
    count = 0;
  }

  @Override
  public void mouseUp(MouseEvent e, int x, int y) {
    // Switch on 'which visual test case is the next to execute'
    // REMEMBER that each of the steps below must obey the rules
    // of the given game variant: you cannot play a card if the
    // hero mana is 0, etc.
    switch (count) {
      case 0: {
        editor.showStatus("Case 0: Skip till turn 4");
        // TestHelper.advanceGameNRounds(game, 3);
        HotStoneDrawing asHotStoneDrawing = (HotStoneDrawing) editor.drawing();
        for (int i = 0; i < 6; i++) {   
        game.endTurn();
        asHotStoneDrawing.endHotSeatState();
        }
        break;
      } 
      case 1: {
      editor.showStatus("Case 1: Findus plays noodle soup");
      Card ns = game.getCardInHand(Player.FINDUS, 5);
      game.playCard(Player.FINDUS, ns, 0);
      break;
      }

      case 2: {
        editor.showStatus("Case 2: Findus Ends turn");
        HotStoneDrawing asHotStoneDrawing = (HotStoneDrawing) editor.drawing();
        game.endTurn();
        asHotStoneDrawing.endHotSeatState();
        break;
      }
      case 3: {
        editor.showStatus("Case 3: Peddersen plays card");
        Card card = game.getCardInHand(Player.PEDDERSEN, 4);
        game.playCard(Player.PEDDERSEN, card, 0);
        break;
      }
      case 4: {
        editor.showStatus("Case 4: Peddersen Ends turn");
        HotStoneDrawing asHotStoneDrawing = (HotStoneDrawing) editor.drawing();
        game.endTurn();
        asHotStoneDrawing.endHotSeatState();
        break;
      }
      case 5: {
        editor.showStatus("Case 5: Findus Attacks French Fries with Noodle Soup");
        game.attackCard(Player.FINDUS, game.getCardInField(Player.FINDUS, 0), game.getCardInField(Player.PEDDERSEN, 0));
        break;
      }
      
      default: {
        editor.showStatus("No more events in the list...");
      }
    }   
    // Increment count to prepare to pick a new 'visual test case' in the
    // above list
    count++;
  }
}
