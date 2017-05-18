package menu.model;

/**
 * Interfaccia del model per il menu.
 */
public interface Model {

    /**
     * @param up
     *            indica se spostarsi verso l'alto (up=true), o verso il basso
     *            tra le voci del menu.
     */
    void changeSelected(final boolean up);

    /**
     * Chiude il menu.
     */
    void escMenu();

    /**
     * Esegue uno specifico comando.
     */
    void enter();
}