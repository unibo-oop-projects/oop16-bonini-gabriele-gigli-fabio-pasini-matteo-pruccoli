package level.tile;

import java.util.Optional;

import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

/** Classe GrassTile. */
public class CaveTile extends TerrainTile {

    /**
     * Crea una GrassTile a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     */
    public CaveTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
    }

    @Override
    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(position, level, SpriteImpl.CAVE_SPRITES, SpriteImpl.CAVE_TRANSITION_SPRITES,
                        new Tile[] { TileImpl.DARK_WATER }),
                luminosity.get(), false, false);
    }

}
