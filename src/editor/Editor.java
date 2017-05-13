package editor;

import java.awt.Dimension;

import editor.EditorImpl.CheckboxType;
import editor.EditorImpl.Tool;
import util.Vector2;

public interface Editor {

    void newLevel(Dimension dimension);

    void loadLevel(String fileName);

    void undo();

    void redo();

    void update();

    void render();

    void createLevel();

    void updateHistory();

    void save();

    void toolsActions(Tool tool, Vector2<Integer> mousePosition, CheckboxType type, int index, boolean dragging);

    void mapMovement(Vector2<Integer> mousePosition, Vector2<Integer> mouseStartPosition,
            Vector2<Integer> playerStartPosition, int scrollVelocity);

}