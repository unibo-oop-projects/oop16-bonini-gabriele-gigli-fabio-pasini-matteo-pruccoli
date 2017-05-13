package editor;

import java.io.File;

import editor.EditorImpl.Tool;
import util.Vector2;

public interface Editor {

    void newLevel(Vector2<Integer> dimension);

    boolean loadLevel(String fileName);

    void createLevel();

    void save(File fileName);

    boolean undo();

    boolean redo();

    void updateHistory();

    void toolsActions(boolean dragging);

    void mapMovement(int scrollVelocity);

    void update();

    void render();

    void resetPlayerStartPosition();

    void setTool(Tool tool);

    void setAllSelected(boolean allSelected);

    Editor getEditor();

}
