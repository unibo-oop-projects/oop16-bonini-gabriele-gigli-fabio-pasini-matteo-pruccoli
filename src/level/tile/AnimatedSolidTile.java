package level.tile;

import graphics.AnimatedSprite;

/** Classe AnimatedSwimmableTile. */
public class AnimatedSolidTile extends AnimatedTile {

    /**
     * Crea una tile animata e nuotabile a partire da un nome , una sprite ed un
     * colore associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     */
    public AnimatedSolidTile(final String name, final int levelColor, final AnimatedSprite sprite) {
        super(name, levelColor, sprite);
        setSolid(true);
    }

}
