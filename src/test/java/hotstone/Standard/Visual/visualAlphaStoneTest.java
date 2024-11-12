package hotstone.Standard.Visual;

import hotstone.factories.AlphaStoneFactory;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.standard.StandardGame;
import hotstone.view.core.HotStoneDrawingType;
import hotstone.view.core.HotStoneFactory;
import hotstone.view.tool.HotSeatStateTool;
import minidraw.framework.DrawingEditor;
import minidraw.standard.MiniDrawApplication;

public class visualAlphaStoneTest {
    public static void main(String[] args) {
        Game game = new StandardGame(new AlphaStoneFactory());

        DrawingEditor editor =
        new MiniDrawApplication( "Click anywhere to progress in an update sequence...",
                                new HotStoneFactory(game, Player.FINDUS,
                                        HotStoneDrawingType.HOTSEAT_MODE) );
        editor.open();
        editor.setTool(new HotSeatStateTool(editor, game));
    }
}