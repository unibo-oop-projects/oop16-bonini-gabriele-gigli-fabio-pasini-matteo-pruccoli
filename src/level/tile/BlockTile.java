package level.tile;

import graphics.Sprite;
import level.Level;
import util.Vector2;

/** Classe BlockTile. */
public class BlockTile extends BasicTile {

    /**
     * Crea una BlockTile a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     */
    public BlockTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
    }

    /**
     * Ritorna una sprite dinamicamente in base alla posizione della tile.
     * 
     * @param position
     *            Posizione della tile.
     * @param level
     *            Livello a cui appartiene la tile.
     * @param sprites
     *            Array contenete le sprites che possono appartenere alla tile.
     * @param sprite
     *            Sprite default della tile.
     * @return Sprite in base a posizione della tile nel livello.
     */
    public Sprite getSprite(final Vector2<Integer> position, final Level level, final Sprite[] sprites,
            final Sprite sprite) {

        boolean up = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.N.ordinal())) != getLevelColor();
        boolean down = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.S.ordinal())) != getLevelColor();
        boolean left = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.W.ordinal())) != getLevelColor();
        boolean right = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.E.ordinal())) != getLevelColor();

        if (up && left) {
            this.sprite = sprites[TerrainTile.Cardinal.NW.ordinal()];
        } else if (up && right) {
            this.sprite = sprites[TerrainTile.Cardinal.NE.ordinal()];
        } else if (down && left) {
            this.sprite = sprites[TerrainTile.Cardinal.SW.ordinal()];
        } else if (down && right) {
            this.sprite = sprites[TerrainTile.Cardinal.SE.ordinal()];
        } else if (up) {
            this.sprite = sprites[TerrainTile.Cardinal.N.ordinal()];
        } else if (down) {
            this.sprite = sprites[TerrainTile.Cardinal.S.ordinal()];
        } else if (left) {
            this.sprite = sprites[TerrainTile.Cardinal.W.ordinal()];
        } else if (right) {
            this.sprite = sprites[TerrainTile.Cardinal.E.ordinal()];
        } else {
            this.sprite = sprite;
        }
        return this.sprite;
    }

}
