package editor.listener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import editor.EditorImpl;
import editor.GUIEditorImpl;
import editor.GUIEditorImpl.CMB;
import editor.model.ModelEditorImpl;
import util.Vector2Impl;

import static editor.GUIEditorImpl.GUI_EDITOR;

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

    @Override
    public void mouseClicked(final MouseEvent e) {
        // tasto dx o rotella
        if (e.getButton() == 3 || e.getButton() == 2) {
            this.toolsAction();
        }
    }

    @Override
    public void mousePressed(final MouseEvent e) {
        // coordinate e quale btn premuto
        startX = e.getX();
        startY = e.getY();
      playerx = editor.getPlayer().getX();
      playery = editor.getPlayer().getY();
      button = e.getButton();
    }

    @Override
    public void mouseMoved(final MouseEvent e) {
      //tenere aggiornate coordinate mouse
      mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseDragged(final MouseEvent e) {
        /* quando clicco e muovo mouse */
        mouseX = e.getX();
        mouseY = e.getY();

        if ((button == 3 || button == 2)
                && ((ModelEditorImpl.model.getUsingTool() == GUIEditorImpl.Tool.DRAW && (GUI_EDITOR.getCmbIndex(CMB.MOB) != -1)
                        || (GUI_EDITOR.getCmbIndex(CMB.OBJ) != -1) || (GUI_EDITOR.getCmbIndex(CMB.TILE) != -1))
                        || ModelEditorImpl.model.getUsingTool() == GUIEditorImpl.Tool.CLEAR)) {
            dragging = true;
            this.toolsAction();
        } else if (button == 1) {
            editor.mapMovement(new Vector2Impl<>(mouseX, mouseY), new Vector2Impl<>(this.startX, this.startY),
                    new Vector2Impl<>(playerx, playery), ModelEditorImpl.model.getVelocityScroll());
        }
    }

    @Override
    public void mouseReleased(final MouseEvent e) {
        if (dragging) {
            editor.updateHistory();
            dragging = false;
        }
    }

    private void toolsAction() {
        GUIEditorImpl.CMB typeCmb = ModelEditorImpl.model.getSelectedCMB();
        editor.toolsActions(ModelEditorImpl.model.getUsingTool(), new Vector2Impl<Integer>(mouseX, mouseY), typeCmb,
                (typeCmb == GUIEditorImpl.CMB.MOB) ? GUI_EDITOR.getCmbIndex(CMB.MOB)
                        : ((typeCmb == GUIEditorImpl.CMB.TILE) ? GUI_EDITOR.getCmbIndex(CMB.TILE)
                                : GUI_EDITOR.getCmbIndex(CMB.OBJ)), dragging);
    }
}
