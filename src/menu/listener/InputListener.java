package menu.listener;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import editor.GUIEditorImpl;
import game.Game;
import menu.menu.Difficulty;
import menu.menu.Menu;
import menu.model.Model;
import menu.model.ModelImpl;

/**
 * listener per la classe menu.
 */
public class InputListener extends KeyAdapter {
    private final Menu myMenu;
    private Model model;

    /**
     * @param menu
     *            : menu a quale fa riferimento la classe InputListener
     */
    public InputListener(final Menu menu) {
        myMenu = menu;
        model = new ModelImpl();
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        switch (e.getKeyCode()) {
        case KeyEvent.VK_UP:
            myChangeSelected(true);
            break;
        case KeyEvent.VK_DOWN:
            myChangeSelected(false);
            break;
        case KeyEvent.VK_ENTER:
            this.enter();
            break;
        case KeyEvent.VK_ESCAPE:
            this.escape();
        default:
            break;
        }
    }

    private void myChangeSelected(final boolean up) {
        if (!(up && model.getIndex() <= 0) && !(!up && model.getIndex() >= myMenu.getOptionSize() - 1)) {
            myMenu.changeSelected(up, model.getIndex());
            model.setIndex(model.getIndex() + (up ? -1 : +1));
        }
    }

    private void enter() {
        switch (this.myMenu.getOption(model.getIndex())) {
        case DIFF:
            this.setDiff();
            break;
        case START:
            synchronized (Game.getGame()) {
                try {
                    Game.getGame().wakeUp();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            break;
        case COMMAND:
            model.setShowCommand(true);
            myMenu.showCommand(true);
            break;
        case STATS:
            model.setShowStats(true);
            myMenu.showStats(true);
            break;
        case EDITOR:
            synchronized (Game.getGame()) {
                try {
                    Game.getGame().wakeUp();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Game.getGame().setEditor(true);
            GUIEditorImpl.EDITOR.open();
            break;
        default:
            break;

        }
    }

    private void setDiff() {
        switch (myMenu.getDiff()) {
        case EASY:
            myMenu.setDiff(Difficulty.HARD);
            Game.getGame().getLevel().setDamage(Difficulty.HARD);
            break;
        case HARD:
            myMenu.setDiff(Difficulty.EASY);
            Game.getGame().getLevel().setDamage(Difficulty.EASY);
            break;
        default:
            myMenu.setDiff(Difficulty.HARD);
            Game.getGame().getLevel().setDamage(Difficulty.HARD);
            break;
        }
    }

    private void escape() {
        if (model.isShowCommand()) {
            myMenu.showCommand(false);
            model.setShowCommand(false);
        }
        if (model.isShowStats()) {
            myMenu.showStats(false);
            model.setShowStats(false);
        }
    }
}
