package editor.listener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import editor.EditorImpl;
import editor.GUIEditor;

public class MouseListenerFrame extends MouseAdapter{
    
    public static final MouseListenerFrame SINGLETON = new MouseListenerFrame();
    
    @Override
    public void mouseClicked(MouseEvent e) {
          if (EditorImpl.EDITOR.getLevel() != null) {
              GUIEditor.EDITOR.enableCmbMob(true);
              GUIEditor.EDITOR.enableCmbObjects(true);
              GUIEditor.EDITOR.setAllSelect(false);
          }
    }
}
