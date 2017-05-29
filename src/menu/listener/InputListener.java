package menu.listener;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import editor.GUIEditorImpl;
import game.Game;
import menu.menu.Difficulty;
import menu.menu.Menu;
import menu.model.ModelMenu;

/**
 * listener per la classe menu.
 */
public class InputListener extends KeyAdapter {
    private final Menu myMenu;
    private final ModelMenu model;

    /**
     * @param menu
     *            menu a quale fa riferimento la classe InputListener
     * @param model
     *            model del menu
     */
    public InputListener(final Menu menu, final ModelMenu model) {
        myMenu = menu;
        this.model = model;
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
        if (!model.isShowCommand() && !model.isShowStats()) {
            if (!(up && model.getIndex() <= 0) && !(!up && model.getIndex() >= model.getNumOption() - 1)) {
                myMenu.changeSelected(up);
                model.setIndex(model.getIndex() + (up ? -1 : 1));
            }
        }
    }

    private void enter() {
        if (!model.isShowCommand() && !model.isShowStats()) {
            switch (model.getOption(model.getIndex())) {
            case DIFF:
                this.setDiff();
                break;
            case START:
                this.myStart();
                this.setDiff();
                break;
            case COMMAND:
                model.setShowCommand(true);
                myMenu.showCommand();
                break;
            case STATS:
                model.setShowStats(true);
                myMenu.showStats();
                break;
            case EDITOR:
                this.myStart();
                Game.getGame().setEditor(true);
                GUIEditorImpl.getGUIEditor().open();
                break;
            default:
                break;
            }
        }
    }

    private void myStart() {
        synchronized (Game.getGame()) {
            try {
                Game.getGame().wakeUp();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    private void setDiff() {
        switch (model.getDifficulty()) {
        case EASY:
            model.setDifficulty(Difficulty.HARD);
            Game.getGame().getLevel().setDamage(Difficulty.HARD);
            break;
        case HARD:
            model.setDifficulty(Difficulty.EASY);
            Game.getGame().getLevel().setDamage(Difficulty.EASY);
            break;
        default:
            model.setDifficulty(Difficulty.HARD);
            Game.getGame().getLevel().setDamage(Difficulty.HARD);
            break;
        }
        myMenu.setDiff();
    }

    private void escape() {
        if (model.isShowCommand()) {
            model.setShowCommand(false);
            myMenu.showCommand(); 
        }
        if (model.isShowStats()) {
            model.setShowStats(false);
            myMenu.showStats();
        }
    }
}
