package maingame.menu.menu;

/**
 * Interfaccia per la creazione di diversi menu.
 */
public interface SimpleFactoryMenu {

    /**
     * Crea il menu da visualizzare all'avvio dell'applicazione.
     * 
     * @return Menu
     */
    MenuImpl startMenu();

    /**
     * Crea il menu da visualizzare durante l'esecuzione dell'applicazione.
     * 
     * @return Menu
     */
    MenuImpl settingsMenu();

}
