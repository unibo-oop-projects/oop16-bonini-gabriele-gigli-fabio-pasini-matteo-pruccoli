package input.mouseInput;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import cursor.CURSOR;
import game.Game;

/**
 * Implementazione interfaccia MouseInput.
 */
public class MouseInputImpl implements MouseListener, MouseMotionListener {

    private static int mouseX = -1;
    private static int mouseY = -1;
    private static int mouseB = -1;

    @Override
    public void mouseDragged(final MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseMoved(final MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();

       /* int xToChange = Game.getGame().getWindowWidth() / 2;
        int yToChange = Game.getGame().getWindowHeight() / 2;

        if (mouseX > xToChange && mouseY < yToChange) {
            Game.getGame().setMyCursor(CURSOR.CURSORS_SWORD_T_DX);
        }
        if (mouseX > xToChange && mouseY > yToChange) {
            Game.getGame().setMyCursor(CURSOR.CURSORS_SWORD_B_DX);
        }
        if (mouseX < xToChange && mouseY > yToChange) {
            Game.getGame().setMyCursor(CURSOR.CURSORS_SWORD_B_SX);
        }
        if (mouseX < xToChange && mouseY < yToChange) {
            Game.getGame().setMyCursor(CURSOR.CURSORS_SWORD_T_SX);
        } */
    }

    @Override
    public void mouseClicked(final MouseEvent e) {
    }

    @Override
    public void mousePressed(final MouseEvent e) {
        mouseB = e.getButton();
    }

    @Override
    public void mouseReleased(final MouseEvent e) {
        mouseB = -1;
    }

    @Override
    public void mouseEntered(final MouseEvent e) {

    }

    @Override
    public void mouseExited(final MouseEvent e) {

    }

    /**
     * @return Coordinata x del mosue.
     */
    public static int getX() {
        return mouseX;
    }

    /**
     * @return Coordinata y del mouse.
     */
    public static int getY() {
        return mouseY;
    }

    /**
     * @return Tasto del mouse premuto.
     */
    public static int getButton() {
        return mouseB;
    }

}