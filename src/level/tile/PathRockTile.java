package level.tile;

import graphics.ScreenImpl;
import graphics.SpriteImpl;
import util.Vector2;
import util.Vector2Impl;

/** Classe PathRockTile. */
public class PathRockTile extends TerrainTile {

    /**
     * Crea una PathRockTile a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     */
    public PathRockTile(final String name, final int levelColor) {
        super(name, levelColor);
    }

    @Override
    public void render(final Vector2<Integer> position, final double luminosity) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(position, SpriteImpl.PATH_ROCK_SPRITES, SpriteImpl.PATH_ROCK_TRANSITION_SPRITES,
                        new Tile[] { TileImpl.GRASS, TileImpl.SAND, TileImpl.WATER }),
                luminosity, false, false);
    }

}
