package level.tile;

import java.util.Optional;

import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

/**Classe AnimatedTile.*/
public class AnimatedTile extends BasicTile {

    private AnimatedSprite animSprite;

    /**
     * Crea una tile animata a partire da un nome , una sprite ed un colore associato
     * alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     */
    public AnimatedTile(final String name, final int levelColor, final AnimatedSprite sprite) {
        super(name, levelColor, sprite);
        animSprite = sprite;
    }

    @Override
    public void update() {
        animSprite.update();
    }

    @Override
    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        setSprite(animSprite.getSprite());
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(), luminosity.get(), false, false);
    }

}
