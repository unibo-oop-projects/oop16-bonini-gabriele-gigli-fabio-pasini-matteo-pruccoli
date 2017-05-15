package editor.listener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import editor.GUIEditor;

public class MouseListenerFrame extends MouseAdapter{
    
    public static final MouseListenerFrame SINGLETON = new MouseListenerFrame();
    
    @Override
    public void mouseClicked(MouseEvent e) {
          if (/*EditorImpl.getLevel() != null*/ true) {
              GUIEditor.EDITOR.enableCmbMob(true);
              GUIEditor.EDITOR.enableCmbObjects(false);
              GUIEditor.EDITOR.setAllSelect(true);
          }
    }
}
