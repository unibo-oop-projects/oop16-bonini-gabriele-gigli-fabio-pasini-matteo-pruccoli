package menu.listener;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import level.Difficulty;
import menu.listener.controller.ControllerMenu;
import menu.listener.controller.ControllerMenuImpl;
import menu.menu.Menu;
import menu.model.ModelMenu;

/**
 * listener per la classe menu.
 */
public class InputListener extends KeyAdapter {
    private final ControllerMenu controller;

    /**
     * @param menu
     *            menu a quale fa riferimento la classe InputListener
     * @param model
     *            model del menu
     */
    public InputListener(final Menu menu, final ModelMenu model) {
        this.controller = new ControllerMenuImpl(model, menu);
        model.setDifficulty(Difficulty.EASY);
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        switch (e.getKeyCode()) {
        case KeyEvent.VK_UP:
            controller.myChangeSelected(true);
            break;
        case KeyEvent.VK_DOWN:
            controller.myChangeSelected(false);
            break;
        case KeyEvent.VK_ENTER:
            controller.enter();
            break;
        case KeyEvent.VK_ESCAPE:
            controller.escape();
        default:
            break;
        }
    }
}
