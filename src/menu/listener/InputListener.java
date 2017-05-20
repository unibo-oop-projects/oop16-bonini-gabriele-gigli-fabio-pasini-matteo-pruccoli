package menu.listener;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import menu.menu.Menu;
import menu.model.Model;
import menu.model.ModelImpl;

/**
 *      listener per la classe menu.
 */
public class InputListener extends KeyAdapter {
    private final Model model;

    /**
     * @param menu
     *            : menu a quale fa riferimento la classe InputListener
     */
    public InputListener(final Menu menu) {
        this.model = new ModelImpl(menu);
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
        default:
            break;
        }
    }

}
