package menu.model;

import editor.GUIEditorImpl;
import game.Game;
import menu.menu.Difficulty;
import menu.menu.Menu;
import menu.menu.Option;

/**
 * Implementazione interfaccia Model.
 */
public class ModelImpl implements Model {

    private int index = 0;
    private Menu myMenu;
    private static final int GO_UP = -1;
    private static final int GO_DOWN = 1;
    private boolean showCommand = false;
    private boolean showStats = false;
    /**
     * Costruttore model.
     * 
     * @param menu
     *            : menu a quale fa riferimento il model
     */
    public ModelImpl(final Menu menu) {
        myMenu = menu;
    }

    @Override
    public void changeSelected(final boolean up) {
        String newString;
        String oldString = myMenu.getLabel(index).getText().substring(Option.SELECTED.toString().length());

        if (((index < myMenu.getOptionSize() - 1 && !up) || index > 0 && up) && (!showCommand && !showStats)) {
            newString = Option.SELECTED.toString() + myMenu.getLabel(index + (up ? GO_UP : GO_DOWN)).getText();
            myMenu.getLabel(index).setText(oldString);
            myMenu.getLabel(index + (up ? GO_UP : GO_DOWN)).setText(newString);
            if (up) {
                index--;
            } else {
                index++;
            }
        }

    }

    @Override
    public void escMenu() {
        if (showCommand) {
            myMenu.showCommand(!showCommand);
            showCommand = !showCommand;
        }
        if (showStats) {
            myMenu.showStats(!showStats);
            showStats = !showStats;
        }
    }

    @Override
    public void enter() {
        switch (this.myMenu.getOption(index)) {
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
            showCommand = !showCommand;
            myMenu.showCommand(showCommand);
            break;
        case STATS:
            showStats = !showStats;
            myMenu.showStats(showStats);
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
        System.out.println(myMenu.getDiff());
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

}