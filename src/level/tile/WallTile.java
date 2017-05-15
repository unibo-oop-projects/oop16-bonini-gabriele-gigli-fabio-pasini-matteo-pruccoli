package level.tile;

import java.util.Optional;

import graphics.ScreenImpl;
import graphics.Sprite;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

/** Classe WallTile. */
public class WallTile extends BasicSolidTile {

    private Sprite[] sprites;

    /** Enum rappresentatnte l'orientamento della tile. */
    public enum Orientation {
        /** Tutti i possibili orientamenti della tile. */
        HORIZONTAL, VERTICAL, HORIZONTAL_UP, HORIZONTAL_DOWN;
    }

    /**
     * Crea una WallTile a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     * @param sprites
     *            Sprites che la tile può renderizzare.
     */
    public WallTile(final String name, final int levelColor, final Sprite sprite, final Sprite[] sprites) {
        super(name, levelColor, sprite);
        this.sprites = sprites;
    }

    @Override
    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        Orientation o = getTileOrientation(position, level);
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                o == Orientation.VERTICAL ? sprites[Orientation.VERTICAL.ordinal()]
                        : o == Orientation.HORIZONTAL_DOWN ? sprites[Orientation.HORIZONTAL.ordinal()]
                                : sprites[Orientation.VERTICAL.ordinal()],
                luminosity.get(), false, false);
    }

    /**
     * Trova l'orientamento della tile guardando le tile adiacenti.
     * 
     * @param position
     *            Posizione della Tile.
     * @param level
     *            Livello a cui appartiene la tile.
     * @return Orientamento della tile.
     */

    public Orientation getTileOrientation(final Vector2<Integer> position, final Level level) {
        boolean up = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.N.ordinal())) == getLevelColor();
        boolean down = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.S.ordinal())) == getLevelColor();
        boolean left = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.W.ordinal())) == getLevelColor();
        boolean right = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.E.ordinal())) == getLevelColor();
        if (up && down) {
            return Orientation.VERTICAL;
        }
        if ((down && right) || (down && left)) {
            return Orientation.HORIZONTAL_UP;
        }
        return Orientation.HORIZONTAL_DOWN;
    }

    /**
     * Ritorna le sprites che la tile può renderizzare.
     * 
     * @return Array di sprites renderizzabli dalla tile.
     */
    public Sprite[] getSprites() {
        return sprites;
    }

}
