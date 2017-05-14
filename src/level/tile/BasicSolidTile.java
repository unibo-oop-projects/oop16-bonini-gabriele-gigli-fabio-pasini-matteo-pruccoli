package level.tile;

import graphics.Sprite;

/** Classe BasicSolidTile. */
public class BasicSolidTile extends BasicTile {

    /**
     * Crea una tile solida a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     */
    public BasicSolidTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
        this.solid = true;
    }

}
