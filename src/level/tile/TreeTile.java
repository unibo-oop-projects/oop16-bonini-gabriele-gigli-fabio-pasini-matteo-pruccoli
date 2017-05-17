package level.tile;

import java.util.Optional;

import graphics.ScreenImpl;
import graphics.Sprite;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class TreeTile extends BasicSolidTile {
    private Sprite topSprite;

    public TreeTile(final String name, final int levelColor, final Sprite sprite, final Sprite topSprite) {
        super(name, levelColor, sprite);
        this.topSprite = topSprite;
    }

    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        super.render(position, level, luminosity);
        level.addTreeCoordinate(position);
    }

    public void renderTopSprite(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(
                        position.getX() * TileImpl.TILE_SIZE - (int) topSprite.getDimension().getWidth() / 4,
                        position.getY() * TileImpl.TILE_SIZE - (int) topSprite.getDimension().getHeight()), topSprite,
                        luminosity.get(), false, false);
    }

    public Sprite getTopSprite() {
        return topSprite;
    }
}
