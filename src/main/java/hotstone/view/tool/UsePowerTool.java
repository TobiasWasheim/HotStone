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

package hotstone.view.tool;

import java.awt.event.MouseEvent;

import hotstone.framework.Game;
import hotstone.framework.Status;
import hotstone.view.figure.HeroFigure;
import minidraw.framework.Drawing;
import minidraw.framework.DrawingEditor;
import minidraw.framework.Figure;
import minidraw.standard.NullTool;

/** MiniDraw Tool to change player/end turn. It works on both
 * the 'end turn' button and the 'swap player' button.
 * */
public class UsePowerTool extends NullTool {
  private DrawingEditor editor;
  private Game game;

  public UsePowerTool(DrawingEditor editor, Game game) {
    // Note - we need access to the specialized 'hotseat'
    // behaviour, to swap UI in the model, alas a hard
    // coupling, made by casting...
    this.editor = editor;
    this.game = game;
  }

  @Override
  public void mouseDown(MouseEvent e, int x, int y) {}

  @Override
  public void mouseUp(MouseEvent e, int x, int y) {
    Drawing model = editor.drawing();
    // Find the button below
    Figure figureAtPosition = model.findFigure(e.getX(), e.getY());
    HeroFigure heroFigure = (HeroFigure) figureAtPosition;
    if(heroFigure.getAssociatedHero().getOwner() == game.getPlayerInTurn()){
      Status status = game.usePower(game.getPlayerInTurn());
      editor.showStatus("Use hero power. Result = "+status);
    }
  }
}
