package level.tile;

import java.util.Optional;

import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import graphics.Sprite;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class TorchTile extends EmitterTile {

    private AnimatedSprite topSprite;

    public TorchTile(final String name, final int levelColor, final Sprite sprite, final int lightRadius,
            final AnimatedSprite topSprite) {
        super(name, levelColor, sprite, lightRadius);
        this.topSprite = topSprite;
    }
    
    public void update() {
        topSprite.update();
    }

    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        super.render(position, level, luminosity);
        level.addTorchCoordinate(position);
    }

    public void renderTopSprite(final Vector2<Integer> position, final Level level) {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE,
                        position.getY() * TileImpl.TILE_SIZE - (int) topSprite.getSprite().getDimension().getHeight()), topSprite.getSprite(),
                        0.0, false, false);
    }

    public AnimatedSprite getTopSprite() {
        return topSprite;
    }

}
