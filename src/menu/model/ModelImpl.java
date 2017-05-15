package menu.model;

import game.Game;
import menu.menu.Menu;
import menu.menu.Option;

public class ModelImpl implements Model {

    private int index = 0;
    private Menu myMenu;
    private static final int GO_UP = -1;
    private static final int GO_DOWN = 1;

    public ModelImpl(final Menu menu) {
        myMenu = menu;
    }

    public void changeSelected(final boolean up) {
        String newString;
        String oldString = myMenu.getLabel(index).getText().substring(Option.SELEZIONATO.toString().length());

        if ((index < myMenu.getOptionSize() - 1 && !up) || index > 0 && up) {
            newString = Option.SELEZIONATO.toString() + myMenu.getLabel(index + (up ? GO_UP : GO_DOWN)).getText();
            myMenu.getLabel(index).setText(oldString);
            myMenu.getLabel(index + (up ? GO_UP : GO_DOWN)).setText(newString);
            if (up) {
                index--;
            } else {
                index++;
            }
        }

    }

    public void escMenu() {
        System.exit(0);
    }

    public void enter() {
        switch (this.myMenu.getOption(index)) {
        case DIFFICOLTA:
            System.out.println("difficoltà");
            break;
        case AVVIO:
            System.out.println("avvio");
           
        	synchronized (Game.GAME) {
                    try {

                        Game.GAME.sveglia();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }
           
            break;
        case COMANDO:
            System.out.println("comando");
            break;
        case RIPRISTINA:
            System.out.println("ripristina");
            
    	synchronized (Game.GAME) {
                try {

                    Game.GAME.sveglia();
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
            break;
        case SELEZIONATO:
            System.out.println("selezionato");
            break;
        case STATISTICHE:
            System.out.println("statistiche");
            break;
        default:
            break;

        }
    }
}