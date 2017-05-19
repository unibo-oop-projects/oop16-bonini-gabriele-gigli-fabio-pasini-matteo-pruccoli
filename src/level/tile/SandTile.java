package level.tile;

import graphics.ScreenImpl;
import graphics.SpriteImpl;
import util.Vector2;
import util.Vector2Impl;

/** Classe SandTile. */
public class SandTile extends TerrainTile {

    /**
     * Crea una SandTile a partire da un nome , una sprite ed un colore associato
     * alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     */
    public SandTile(final String name, final int levelColor) {
        super(name, levelColor);
    }

    @Override
    public void render(final Vector2<Integer> position, final double luminosity) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(position, SpriteImpl.SAND_SPRITES, SpriteImpl.SAND_TRANSITION_SPRITES,
                        new Tile[] { TileImpl.WATER }),
                luminosity, false, false);
    }

}
