/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package hotstone.view.tool;

import java.awt.event.MouseEvent;

import hotstone.framework.Game;
import hotstone.view.core.HotStoneDrawing;
import hotstone.view.figure.HotStoneFigure;
import hotstone.view.figure.HotStoneFigureType;
import minidraw.framework.DrawingEditor;
import minidraw.framework.Figure;
import minidraw.standard.NullTool;


public class OpponentActTool extends NullTool {
    protected final HotStoneDrawing hotStoneDrawing;
    private Game game;

    public OpponentActTool(DrawingEditor editor, Game game) {
        this.game = game;
        this.hotStoneDrawing = (HotStoneDrawing) editor.drawing();
    }
    
    @Override
  public void mouseDown(MouseEvent e, int x, int y) {}

  @Override
  public void mouseUp(MouseEvent e, int x, int y) {
    // Find the button below
    Figure figureAtPosition = hotStoneDrawing.findFigure(e.getX(), e.getY());
    if (figureAtPosition instanceof HotStoneFigure) {
      HotStoneFigure hsf = (HotStoneFigure) figureAtPosition;
      // Now, either 'end turn' is hit or 'swap player'
      if (hsf.getType() == HotStoneFigureType.OPPONENT_ACTION_BUTTON) {
        // Force full UI update
        hotStoneDrawing.requestUpdate();
      }
    }
  }
}
