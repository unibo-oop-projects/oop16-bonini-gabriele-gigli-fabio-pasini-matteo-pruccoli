package level.tile;

import java.util.Optional;

import graphics.ScreenImpl;
import graphics.Sprite;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

/** Classe BasicTile. */
public class BasicTile extends TileImpl {

    /**
     * Crea una BasicTile a partire da un nome , una sprite ed un colore associato
     * alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     */
    public BasicTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, false, false, levelColor, sprite);
    }

    @Override
    public void update() {

    }

    @Override
    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(), luminosity.get(), false, false);
    }

}
