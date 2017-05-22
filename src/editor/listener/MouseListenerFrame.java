package editor.listener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import editor.EditorImpl;
import editor.GUIEditorImpl;
import editor.GUIEditorImpl.CMB;

public class MouseListenerFrame extends MouseAdapter{
    
    public static final MouseListenerFrame SINGLETON = new MouseListenerFrame();
    
    @Override
    public void mouseClicked(MouseEvent e) {
          if (EditorImpl.EDITOR.getLevel() != null) {
              GUIEditorImpl.EDITOR.enableCmb(CMB.MOB, true);
              GUIEditorImpl.EDITOR.enableCmb(CMB.OBJ, true);
              GUIEditorImpl.EDITOR.setAllSelect(false);
          }
    }
}
