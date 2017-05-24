package editor.listener;

import static editor.GUIEditorImpl.getGUIEditor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import editor.EditorImpl;
import editor.model.ModelEditorImpl.CMB;
import editor.model.ModelEditorImpl;

/**
 *  Listener per il frame.
 */
public class MouseListenerFrame extends MouseAdapter {

    @Override
    public void mouseClicked(final MouseEvent e) {
          if (EditorImpl.EDITOR.getLevel() != null) {
              getGUIEditor().enableCmb(CMB.MOB, true);
              getGUIEditor().enableCmb(CMB.ITEM, true);
              getGUIEditor().enableCmb(CMB.TILE, true);
              getGUIEditor().setCmbIndex(CMB.TILE, 0);
              ModelEditorImpl.getModelEditor().setAllSelected(false);
          }
    }
}
