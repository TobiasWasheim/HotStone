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

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.view.figure.CardFigure;
import hotstone.view.figure.HeroFigure;
import hotstone.view.figure.HotStoneFigure;
import hotstone.view.figure.HotStoneFigureType;
import minidraw.framework.Drawing;
import minidraw.framework.DrawingEditor;
import minidraw.framework.Figure;
import minidraw.framework.ZOrder;
import minidraw.standard.NullTool;

/** Almost complete implementation of PlayCardTool: a MiniDraw tool
 * to play a card.
 */

// TODO: Finish the implementation of PlayCard tool
public class MinionAttackTool extends NullTool {
  private DrawingEditor editor;
  private final Drawing model;
  private Game game;
  private CardFigure draggedActor;
  private int lastX;
  private int lastY;
  private int orgX;
  private int orgY;
  private Player whoAmIPlaying;

  public MinionAttackTool(DrawingEditor editor, Game game, Player whoAmIPlaying) {
    this.editor = editor;
    this.model = editor.drawing();
    this.game = game;
    this.whoAmIPlaying = whoAmIPlaying;
  }

  @Override
  public void mouseDown(MouseEvent e, int x, int y) {
    // Note: The HotSeatStateTool should ensure that this tool
    // is only active iff there is a card figure below (x,y)
    Figure figureAtPosition = model.findFigure(e.getX(), e.getY());
    draggedActor = (CardFigure) figureAtPosition;
    // Move the minion to the visual top
    model.zOrder(draggedActor, ZOrder.TO_TOP);
    // And remember where the card was dragged from (orgX, orgY)
    lastX = x; lastY = y;
    orgX = x; orgY = y;
  }

  @Override
  public void mouseDrag(MouseEvent e, int x, int y) {
    // compute relative movement
    draggedActor.moveBy(x - lastX, y - lastY);
    // update last position
    lastX = x; lastY = y;
  }

  @Override
  public void mouseUp(MouseEvent e, int x, int y) {
    // Invoke related facade method, if figure is a card
    boolean isDraggingAnActor = draggedActor != null;

    // Return dragged actor before looking for target
    draggedActor.moveBy(orgX - x, orgY - y);

    // Did we hit a valid target (Minion or Hero)
    Figure targetFigure = model.findFigure(x, y);
    HotStoneFigure hfs = (HotStoneFigure) targetFigure;

    // Is the target a minion
    boolean isHittingMinion = (hfs.getType() == HotStoneFigureType.MINION_FIGURE);

    boolean isHittingOpponentHero = false;
    // Is the target the opponent hero
    if(hfs.getType() == HotStoneFigureType.HERO_FIGURE){
      HeroFigure targetActor = (HeroFigure) targetFigure;
      Player player = targetActor.getAssociatedHero().getOwner();
      isHittingOpponentHero = (player != whoAmIPlaying);
    }
    // moveCardBack is true in case our card drag failed

    if (isDraggingAnActor && isHittingMinion) {
      Card associatedCard = draggedActor.getAssociatedCard();
      CardFigure targetActor = (CardFigure) targetFigure;
      Status status = game.attackCard(whoAmIPlaying, associatedCard, targetActor.getAssociatedCard());
  
      editor.showStatus("Attacked card. Result =" + status);
    }
    if (isDraggingAnActor && isHittingOpponentHero) {
      Card associatedCard = draggedActor.getAssociatedCard();
      Status status = game.attackHero(whoAmIPlaying, associatedCard);
  
      editor.showStatus("Attacked Hero. Result =" + status);
    }
    draggedActor = null;
  }
}
