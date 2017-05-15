package menu.menu;

/**
 * enum che contiene i possibili comandi che un menù generico può gestire.
 */
public enum Option {

    START("Start"), SELECTED(">"), COMMAND("Commands"), DIFF(
            "Difficulty"), STATS("Statistics"), EDITOR("Editor");

    private final String opzione;

    /**
     * @param text
     *            Stringa che rappresenta il comando
     */
    private Option(final String text) {
        this.opzione = text;
    }

    @Override
    public String toString() {
        return this.opzione;
    }
}
