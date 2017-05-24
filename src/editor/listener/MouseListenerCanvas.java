package editor.listener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import editor.EditorImpl;
import editor.GUIEditorImpl;
import editor.GUIEditorImpl.CMB;
import editor.model.ModelEditorImpl;
import util.Vector2Impl;

import static editor.GUIEditorImpl.EDITOR;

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
                && ((ModelEditorImpl.model.getUsingTool() == GUIEditorImpl.Tool.DRAW && (EDITOR.getCmbIndex(CMB.MOB) != -1)
                        || (EDITOR.getCmbIndex(CMB.OBJ) != -1) || (EDITOR.getCmbIndex(CMB.TILE) != -1))
                        || ModelEditorImpl.model.getUsingTool() == GUIEditorImpl.Tool.CLEAR)) {
            dragging = true;
            this.toolsAction();
        } else if (button == 1) {
            editor.mapMovement(new Vector2Impl<>(mouseX, mouseY), new Vector2Impl<>(this.startX, this.startY),
                    new Vector2Impl<>(playerx, playery), EDITOR.getScrollVelocity());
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
        GUIEditorImpl.CMB typeCmb = EDITOR.getSelectedcmbType();
        editor.toolsActions(ModelEditorImpl.model.getUsingTool(), new Vector2Impl<Integer>(mouseX, mouseY), typeCmb,
                (typeCmb == GUIEditorImpl.CMB.MOB) ? EDITOR.getCmbIndex(CMB.MOB)
                        : ((typeCmb == GUIEditorImpl.CMB.TILE) ? EDITOR.getCmbIndex(CMB.TILE)
                                : EDITOR.getCmbIndex(CMB.OBJ)),
                dragging);
    }
}
