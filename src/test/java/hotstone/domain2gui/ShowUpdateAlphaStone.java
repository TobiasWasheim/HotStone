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

import hotstone.factories.AlphaStoneFactory;
import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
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
public class ShowUpdateAlphaStone {
  public static void main(String[] args) {
    // TODO: Replace the below assignment into a stable and well
    // tested variant of HotStone
    Game game = new StandardGame(new AlphaStoneFactory());
    // Game game = new StandardGame(new AlphaStoneFactory());
    DrawingEditor editor =
      new MiniDrawApplication( "Click anywhere to progress in an update sequence...",
                               new HotStoneFactory(game, Player.FINDUS,
                                       HotStoneDrawingType.HOTSEAT_MODE) );
                                       
    editor.open();
    editor.setTool( new TriggerGameUpdateToolAlphaStone(editor, game) );
  }
}

/** A tool whose only purpose is to trigger a new, visual,
 * test case for each click that the user makes.
 */
class TriggerGameUpdateToolAlphaStone extends NullTool {
  private DrawingEditor editor;
  private Game game;
  private int count;

  public TriggerGameUpdateToolAlphaStone(DrawingEditor editor, Game game) {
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
        editor.showStatus("Case 0: Initially, Findus is in turn, Hero Power texts are correct");
        break;
      } 
      case 1: {
        editor.showStatus("Case 1: When Findus ends turn, then it is Peddersen in turn");
        game.endTurn();
        
        break;
      } 
      case 2: {
        editor.showStatus("Case 2: We switch to Peddersen UI");
        HotStoneDrawing asHotStoneDrawing = (HotStoneDrawing) editor.drawing();
        asHotStoneDrawing.endHotSeatState();
        break;
      }
      case 3: {
        editor.showStatus("Case 3: When Peddersen plays Dos, then the mana available is 2 less");
        Card dos = game.getCardInHand(Player.PEDDERSEN, 2);
        game.playCard(Player.PEDDERSEN, dos, 0);
        break;
      }
      case 4: {
        editor.showStatus("Case 4: When Peddersen ends his turn, it is Findus again and has Cuatro in hand");
        game.endTurn();
        HotStoneDrawing asHotStoneDrawing = (HotStoneDrawing) editor.drawing();
        asHotStoneDrawing.endHotSeatState();
        break;
      }
      case 5: {
        editor.showStatus("Case 5: Findus uses Hero Power 'Cute' and has 2 mana less");
        game.usePower(Player.FINDUS);
        break;
      }
      case 6: {
        editor.showStatus("Case 6: End Findus turn");
        game.endTurn();
        HotStoneDrawing asHotStoneDrawing = (HotStoneDrawing) editor.drawing();
        asHotStoneDrawing.endHotSeatState();
        break;
      }
      case 7: {
        editor.showStatus("Case 7: Dos attacks Findus Hero");
        game.attackHero(game.getPlayerInTurn(), game.getCardInField(game.getPlayerInTurn(), 0));
        break;
      }
      case 8: {
        editor.showStatus("Case 8: Findus Plays Tres");
        game.endTurn();
        HotStoneDrawing asHotStoneDrawing = (HotStoneDrawing) editor.drawing();
        asHotStoneDrawing.endHotSeatState();
        Card tres = game.getCardInHand(Player.FINDUS, 2);
        game.playCard(Player.FINDUS, tres, 0);
        break;
      }
      case 9: {
        editor.showStatus("Findus ends turn to Peddersen. Dos attacks Tres");
        game.endTurn();
        HotStoneDrawing asHotStoneDrawing = (HotStoneDrawing) editor.drawing();
        asHotStoneDrawing.endHotSeatState();
        Card dos = game.getCardInField(Player.PEDDERSEN, 0);
        Card tres = game.getCardInField(Player.FINDUS, 0);
        game.attackCard(Player.PEDDERSEN, dos, tres);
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
