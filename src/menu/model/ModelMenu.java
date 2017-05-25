package menu.model;

import menu.menu.Difficulty;

/**
 * Interfaccia del model per il menu.
 */
public interface ModelMenu {

    /**
     * @return l'indice della voce del menù corrente
     */
    int getIndex();

    /**
     * setta il valore dellindice.
     * 
     * @param value
     *            valore indice
     */
    void setIndex(int value);

    /**
     * @return true se il menu sta mostrando i comandi di gioco.
     */
    boolean isShowCommand();

    /**
     * setta lo stato del menu su mostra comandi.
     * @param show mostra
     */
    void setShowCommand(boolean show);

    /**
     * @return true se il menu sta mostrando le statistiche di gioco.
     */
    boolean isShowStats();

    /**
     * setta lo stato del menu su mostra statistiche.
     * 
     * @param show
     *            mostra
     */
    void setShowStats(boolean show);

    /**
     * Ritorna la difficoltà.
     * @return difficoltà
     */
    Difficulty getDifficulty();

    /**
     * Setta la difficoltà.
     * 
     * @param difficulty
     *            difficoltà
     */
    void setDifficulty(Difficulty difficulty);
}