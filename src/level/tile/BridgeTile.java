package level.tile;

import graphics.ScreenImpl;
import graphics.Sprite;
import util.Vector2;
import util.Vector2Impl;

/** Classe BridgeTile. */
public class BridgeTile extends BlockTile {
    Sprite[] sprites;
    Sprite sprite;

    /**
     * Crea una BridgeTile a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     */
    public BridgeTile(final String name, final int levelColor, Sprite[] sprites, Sprite sprite) {
        super(name, levelColor);
        this.sprite = sprite;
        this.sprites = sprites;
    }

    @Override
    public void render(final Vector2<Integer> position, final double luminosity) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(position, sprites, sprite), luminosity, false, false);
    }

}
