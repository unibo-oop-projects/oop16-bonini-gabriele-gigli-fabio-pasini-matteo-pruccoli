package input.keyBoardInput;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Implementazione interfaccia KeyboardInput.
 */
public class KeyBoardInputImpl implements KeyBoardInput, KeyListener {

    private boolean up;
    private boolean down;
    private boolean right;
    private boolean left;
    private boolean esc;
    private boolean enter;
    private boolean space;

    /**
     * Costruttore.
     */
    public KeyBoardInputImpl() {
        this.up = false;
        this.down = false;
        this.right = false;
        this.left = false;
        this.esc = false;
        this.enter = false;
        this.space = false;
    }

    @Override
    public void keyPressed(final KeyEvent e) {
        update(e, true);
    }

    @Override
    public void keyReleased(final KeyEvent e) {
 
        update(e, false);
    }

    @Override
    public void keyTyped(final KeyEvent arg0) {

    }

    private void update(final KeyEvent e, final boolean isPressed) {
        switch (e.getKeyCode()) {
        case KeyEvent.VK_W:
        case KeyEvent.VK_UP:
            this.up = isPressed;
            break;
        case KeyEvent.VK_A:
        case KeyEvent.VK_LEFT:
            this.left = isPressed;
            break;
        case KeyEvent.VK_D:
        case KeyEvent.VK_RIGHT:
            this.right = isPressed;
            break;
        case KeyEvent.VK_S:
        case KeyEvent.VK_DOWN:
            this.down = isPressed;
            break;
        case KeyEvent.VK_SPACE:
            this.space = isPressed;
            break;
        case KeyEvent.VK_ENTER:
            this.enter = isPressed;
            break;
        case KeyEvent.VK_ESCAPE:
            this.esc = isPressed;
            break;
        default:
            break;
        }
    }

    @Override
    public boolean isPressedUp() {
        return this.up;
    }

    @Override
    public boolean isPressedDown() {
        return this.down;
    }

    @Override
    public boolean isPressedLeft() {
        return this.left;
    }

    @Override
    public boolean isPressedRight() {
        return this.right;
    }

    @Override
    public boolean isPressedEsc() {
        return this.esc;
    }

    @Override
    public boolean isPressedSpace() {
        return this.space;
    }

    @Override
    public boolean isPressedEnter() {
        return this.enter;
    }

    @Override
    public void reset() {
        this.up = false;
        this.down = false;
        this.right = false;
        this.left = false;
        this.esc = false;
        this.enter = false;
        this.space = false;
    }

}
