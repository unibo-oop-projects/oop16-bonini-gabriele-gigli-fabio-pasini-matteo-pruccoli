package editor.listener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static editor.GUIEditor.EDITOR;

public class MouseListenerCanvas extends MouseAdapter {
    
    private int mouseX = -1;
    private int mouseY = -1;
    private int startX = -1;
    private int startY = -1;
    private int button = -1;
    private boolean dragging = false;
    
    public void mouseClicked(MouseEvent e) {
      // tasto dx o rotella
      if (e.getButton() == 3 || e.getButton() == 2) {
        //chiama cancellazione o aggiunta oggetto
      }
    }

    public void mousePressed(MouseEvent e) {
      //coordinate e quale btn premuto
      startX = e.getX();
      startY = e.getY();
      button = e.getButton();
    }

    public void mouseMoved(MouseEvent e) {
      //tenere aggiornate coordinate mouse
      mouseX = e.getX();
      mouseY = e.getY();
    }

    public void mouseDragged(MouseEvent e) {
       /*quando clicco e muovo mouse*/
      mouseX = e.getX();
      mouseY = e.getY();
      if ((button == 3 || button == 2 ) && (/*se sto posizionando e una cosa è selezionata(tool==Tool.POSIZIONAMENTO && */(EDITOR.getIndexSelectedMob() != -1 ) || (EDITOR.getIndexSelectedObject() != -1) || (EDITOR.getIndexSelectedTile() != -1) ) /*|| se sto cancellando tool == Tool.CANCELLAZIONE*/) {
        dragging = true;
        //disegno modifica
      } else if (button == 1) {
        //alrimenti muovo mappa
      }
    }

    public void mouseReleased(MouseEvent e) {
      startX = -1;
      startY = -1;
      button = -1;
      if (dragging) {
        //aggiorna cronologia operazioni
        dragging = false;
      }
    }

}
