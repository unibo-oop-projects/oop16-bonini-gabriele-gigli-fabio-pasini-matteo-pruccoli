package level.tile;

import java.util.Optional;

import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class AnimatedTile extends BasicTile {

    private AnimatedSprite AnimSprite;

    public AnimatedTile(final String name, final int levelColor, final AnimatedSprite sprite) {
        super(name, levelColor, sprite);
        AnimSprite = sprite;
    }

    public void update() {
        AnimSprite.update();
    }

    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        sprite = AnimSprite.getSprite();
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                this.sprite, luminosity.get(), false);
    }

}
