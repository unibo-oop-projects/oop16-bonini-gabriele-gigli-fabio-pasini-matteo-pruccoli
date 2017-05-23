package menu.menu;
/**
 * Contiene gli enum per identificare il livello di difficoltà.
 */
public enum Difficulty {
    /**
     * Facile.
     */
    EASY("Easy"),
    /**
     * Difficile.
     */
    HARD("Hard");

    private final String diff;

    Difficulty(final String toString) {
        this.diff = toString;
    }

    @Override
    public String toString() {
        return this.diff;
    }
}
