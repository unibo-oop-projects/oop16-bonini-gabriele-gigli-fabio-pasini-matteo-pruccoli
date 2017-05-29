package maingame.menu.menu;

import javax.swing.JLabel;

/**
 * Interfaccia di un menu generico.
 */
public interface Menu {

    /**
     * Ritorna la JLabel del menu specificata dal parametro.
     * 
     * @param n
     *            numero JLabel
     * @return JLabel specificata
     */
    JLabel getLabel(int n);

    /**
     * Mostra il menù dei comandi di gioco.
     */
    void showCommand();

    /**
     * Mostra il menù con le statistiche di gioco.
     */
    void showStats();

    /**
     * Abilita il listener per i comandi del menù.
     * 
     * @param enable
     *            true se li abilito
     */
    void enableCommand(boolean enable);

    /**
     * Aggiorna livello difficoltà.
     */
    void setDiff();

    /**
     * Seleziona una diversa opzione.
     * 
     * @param up
     *            true se voglio selezionare la voce sopra
     */
    void changeSelected(boolean up);
}
