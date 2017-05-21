package level.tile;

import graphics.ScreenImpl;
import graphics.SpriteImpl;
import util.Vector2;
import util.Vector2Impl;

/** Classe GrassTile. */
public class PlateauTile extends TerrainTile {

    /**
     * Crea una PlateauTile a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     */
    public PlateauTile(final String name, final int levelColor) {
        super(name, levelColor);
        setSolid(true);
    }

    @Override
    public void render(final Vector2<Integer> position, final double luminosity) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(position, SpriteImpl.PLATEAU_SPRITES, SpriteImpl.PLATEAU_TRANSITION_SPRITES,
                        new Tile[] { TileImpl.GRASS, TileImpl.SAND, TileImpl.WATER }),
                luminosity, false, false);
    }

}
