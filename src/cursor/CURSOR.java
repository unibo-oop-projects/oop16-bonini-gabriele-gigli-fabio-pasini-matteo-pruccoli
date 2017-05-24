package cursor;

/** mettete i commenti */
public enum CURSOR {
     CURSORS_SWORD_T_SX("/cursors/spadaTsx.png"), CURSORS_SWORD_T_DX(
            "/cursors/spadaTdx.png"), CURSORS_SWORD_B_SX(
                    "/cursors/spadaBsx.png"), CURSORS_SWORD_B_DX("/cursors/spadaBdx.png");

    private String path;

    private CURSOR(final String path) {
        this.path = path;
    }

    public String getPath() {
        return this.path;
    }
}
