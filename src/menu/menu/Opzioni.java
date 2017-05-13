package menu.menu;

/**
 * enum che contiene i possibili comandi che un menù generico può gestire.
 */
public enum Opzioni {

    AVVIO("Avvio"), RIPRISTINA("Ripristina"), SELEZIONATO("-"), COMANDO("Comandi"), DIFFICOLTA(
            "Imposta difficoltà"), STATISTICHE("Statistiche");

    private final String opzione;

    /**
     * @param text
     *            Stringa che rappresenta il comando
     */
    private Opzioni(final String text) {
        this.opzione = text;
    }

    @Override
    public String toString() {
        return this.opzione;
    }
}
