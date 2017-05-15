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

    void showCommand(boolean show);
    
    void showStats(boolean show);
    
    void enableCommand(boolean enable);
}
