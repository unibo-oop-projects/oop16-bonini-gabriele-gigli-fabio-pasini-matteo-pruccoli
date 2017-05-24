package cursor;

/** mettete i commenti */
public enum CURSOR {
     CURSORS_SNIPER("/cursors/mirino.png");

    private String path;

    private CURSOR(final String path) {
        this.path = path;
    }

    public String getPath() {
        return this.path;
    }
}
