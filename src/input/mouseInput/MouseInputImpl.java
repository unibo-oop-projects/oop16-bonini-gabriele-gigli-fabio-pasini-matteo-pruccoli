package input.mouseInput;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MouseInputImpl implements MouseListener, MouseMotionListener, MouseInput {

    private static int mouseX = -1;
    private static int mouseY = -1;
    private static int mouseB = -1;

    public void mouseDragged(final MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    public void mouseMoved(final MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    public void mouseClicked(final MouseEvent e) {
    }

    public void mousePressed(final MouseEvent e) {
        mouseB = e.getButton();
    }

    public void mouseReleased(final MouseEvent e) {
        mouseB = -1;
    }

    public void mouseEntered(final MouseEvent e) {

    }

    public void mouseExited(final MouseEvent e) {

    }

    public static int getX() {
        return mouseX;
    }

    public static int getY() {
        return mouseY;
    }

    public static int getButton() {
        return mouseB;
    }

}