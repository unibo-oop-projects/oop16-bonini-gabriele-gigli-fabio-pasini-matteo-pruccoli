package menu.menu;

/**
 * Interfaccia per la creazione di diversi tipi predefiniti menu.
 */
public interface DefaultMenu {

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
