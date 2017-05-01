package input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyboardImpl implements KeyListener, Keyboard {

    private boolean up, down, left, right, space, enter;

    public void update(final KeyEvent e,final boolean isPressed) {
        if (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_W) {
            up = isPressed;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN || e.getKeyCode() == KeyEvent.VK_S) {
            down = isPressed;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_A) {
            left = isPressed;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_D) {
            right = isPressed;
        }
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            space = isPressed;
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            enter = isPressed;
        }
    }

    public void keyTyped(final KeyEvent e) {
    }

    public void keyPressed(final KeyEvent e) {
        update(e, true);
    }

    public void keyReleased(final KeyEvent e) {
        update(e, false);
    }

    public boolean isUp() {
        return up;
    }

    public boolean isDown() {
        return down;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isRight() {
        return right;
    }

    public boolean isSpace() {
        return space;
    }

    public boolean isEnter() {
        return enter;
    }

    public void reset() {
        up = down = left = right = space = enter = false;
    }

}
