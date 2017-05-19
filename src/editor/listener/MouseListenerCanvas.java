package editor.listener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import editor.EditorImpl;
import editor.GUIEditor;
import util.Vector2Impl;

import static editor.GUIEditor.EDITOR;

public class MouseListenerCanvas extends MouseAdapter {
    private EditorImpl editor = EditorImpl.EDITOR;
    private int mouseX = -1;
    private int mouseY = -1;
    private int startX = -1;
    private int startY = -1;
    private int button = -1;
    private int playerx = 0;
    private int playery = 0;
    private boolean dragging = false;
    
    public void mouseClicked(MouseEvent e) {
      // tasto dx o rotella
        GUIEditor.CMB typeCmb = EDITOR.getSelectedcmbType();
      if (e.getButton() == 3 || e.getButton() == 2) {
        editor.toolsActions(EDITOR.getUsignTool(), new Vector2Impl<Integer>(mouseX, mouseY),typeCmb, (typeCmb == GUIEditor.CMB.MOB) ? EDITOR.getCmbMobIndex() : ((typeCmb == GUIEditor.CMB.TILE) ? EDITOR.getCmbTileIndex() : EDITOR.getCmbItemIndex()), dragging);
      }
    }

    public void mousePressed(MouseEvent e) {
      //coordinate e quale btn premuto
      startX = e.getX();
      startY = e.getY();
      playerx = editor.getPlayer().getX();
      playery = editor.getPlayer().getY();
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
      GUIEditor.CMB typeCmb = EDITOR.getSelectedcmbType();
      if ((button == 3 || button == 2 ) && ((EDITOR.getUsignTool() == GUIEditor.Tool.DRAW && (EDITOR.getIndexSelectedMob() != -1 ) || (EDITOR.getIndexSelectedObject() != -1) || (EDITOR.getIndexSelectedTile() != -1) ) || EDITOR.getUsignTool() == GUIEditor.Tool.CLEAR)) {
        dragging = true;
        editor.toolsActions(EDITOR.getUsignTool(), new Vector2Impl<Integer>(mouseX, mouseY), typeCmb, (typeCmb == GUIEditor.CMB.MOB) ? EDITOR.getCmbMobIndex() : ((typeCmb == GUIEditor.CMB.TILE) ? EDITOR.getCmbTileIndex() : EDITOR.getCmbItemIndex()), dragging);
      } else if (button == 1) {
        editor.mapMovement(new Vector2Impl<>(mouseX, mouseY), new Vector2Impl<>(this.startX, this.startY), new Vector2Impl<>(playerx, playery), EDITOR.getSco());
      }
    }

    public void mouseReleased(MouseEvent e) {
      if (dragging) {
        editor.updateHistory();
        dragging = false;
      }
    }

}
