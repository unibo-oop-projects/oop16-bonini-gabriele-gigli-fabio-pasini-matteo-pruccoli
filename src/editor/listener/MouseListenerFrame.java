package editor.listener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import editor.EditorImpl;
import editor.GUIEditorImpl;
import editor.GUIEditorImpl.CMB;
import editor.model.ModelEditorImpl;

public class MouseListenerFrame extends MouseAdapter{

    @Override
    public void mouseClicked(MouseEvent e) {
          if (EditorImpl.EDITOR.getLevel() != null) {
              GUIEditorImpl.GUI_EDITOR.enableCmb(CMB.MOB, true);
              GUIEditorImpl.GUI_EDITOR.enableCmb(CMB.OBJ, true);
              ModelEditorImpl.model.setAllSelected(false);
          }
    }
}
