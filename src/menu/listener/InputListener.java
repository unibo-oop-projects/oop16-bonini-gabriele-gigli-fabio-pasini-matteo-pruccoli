package menu.listener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;

import menu.menu.Menu;
import menu.model.Model;
import menu.model.ModelImpl;

/**
 *
 */
public class InputListener implements KeyListener {
    private final Model model;
    private final JFrame frame;
    /**
     *@param menu : menu a quale fa riferimento la classe InputListener
     */
    public InputListener(Menu menu, final JFrame frame) {
        this.model = new ModelImpl(menu);
        this.frame = frame;
    }

    @Override
    public void keyPressed(final KeyEvent e) {

    }

    @Override
    public void keyReleased(final KeyEvent e) {
        switch (e.getKeyCode()) {
        case KeyEvent.VK_UP:
            model.changeSelected(true);
            break;
        case KeyEvent.VK_DOWN:
            model.changeSelected(false);
            break;
        case KeyEvent.VK_ENTER:
            model.enter();
            break;
        case KeyEvent.VK_ESCAPE:
            model.escMenu();
            break;
        default:
            break;
        }
        frame.validate();
    }

    @Override
    public void keyTyped(final KeyEvent e) {
    }

}
