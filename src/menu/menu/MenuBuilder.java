package menu.menu;

import javax.swing.JFrame;

/**
 * Interfaccia per la creazione di diversi menu.
 */
public interface MenuBuilder {

    /**
     * Crea il menu da visualizzare all'avvio dell'applicazione.
     * 
     * @return Menu
     */
    MenuImpl menuAvvio(JFrame frame);

    /**
     * Crea il menu da visualizzare durante l'esecuzione dell'applicazione.
     * 
     * @return Menu
     */
    MenuImpl menuImpostazioni(JFrame frame);
}
