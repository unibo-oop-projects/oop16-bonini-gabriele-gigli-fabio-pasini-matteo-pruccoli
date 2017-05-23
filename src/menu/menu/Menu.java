package menu.menu;

import javax.swing.JLabel;

/**
 * Interfaccia di un menu generico.
 */
public interface Menu {

    /**
     * Ritorna il numero di opzioni disponibili per quel menu.
     * 
     * @return numero di opzioni
     */
    int getOptionSize();

    /**
     * Ritorna la JLabel del menu specificata dal parametro.
     * 
     * @param n
     *            numero JLabel
     * @return JLabel specificata
     */
    JLabel getLabel(int n);

    /**
     * Ritorna l'enumerativo corrispondete al comando specificato come
     * parametro.
     * 
     * @param n
     *            numero enumerativo specificato
     * @return Enum specificato
     */

    Option getOption(int n);

    /**
     * Mostra il menù dei comandi di gioco.
     * 
     * @param show
     *            true se voglio mostrarlo
     */
    void showCommand(boolean show);

    /**
     * Mostra il menù con le statistiche di gioco.
     * 
     * @param show
     *            true se voglio mostrarlo
     */
    void showStats(boolean show);

    /**
     * Abilita il listener per i comandi del menù.
     * 
     * @param enable
     *            true se li abilito
     */
    void enableCommand(boolean enable);

    /**
     * Setta difficoltà del livello.
     * 
     * @param diff
     *            livello difficoltà
     */
    void setDiff(Difficulty diff);

    /**
     * @return ritorna la difficoltà impostata nel menu.
     */
    Difficulty getDiff();

    /**
     * Seleziona una diversa opzione.
     * 
     * @param up
     *            true se voglio selezionare la voce sopra
     * @param currentIndex
     *            indice selezionato attualmente
     */
    void changeSelected(boolean up, int currentIndex);
}
