package maingame.menu.listener.controller;

/**
 * Interfaccia di un controller per il menu.
 */
public interface ControllerMenu {
    /**
     * Chiamato quando viene premuto esc all'interno del menu.
     */
    void escape();

    /**
     * Setta la diffcoltà del livello.
     */
    void setDiff();

    /**
     * Cambia il comando selezionato.
     * 
     * @param up
     *            true se voglio passare a quello sopra, false se voglio passare
     *            a quello sotto
     */
    void myChangeSelected(boolean up);

    /**
     * Chiamato se viene premuto enter all'interno del menù.
     */
    void enter();
}
