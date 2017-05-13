package level.tile;

import java.util.Optional;

import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class WallTile extends BasicSolidTile {

    public enum Orientation {
        HORIZONTAL_UP, HORIZONTAL_DOWN, VERTICAL;
    }

    public WallTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
    }

    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        Orientation o = getTileOrientation(position, level);
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                o == Orientation.VERTICAL ? SpriteImpl.WALL_VERTICAL
                        : o == Orientation.HORIZONTAL_DOWN ? SpriteImpl.WALL_HORIZONTAL : SpriteImpl.WALL_VERTICAL,
                luminosity.get(), false);
    }

    public Orientation getTileOrientation(final Vector2<Integer> position, final Level level) {
        boolean up = level.getTile2(position,
                TileImpl.cardinalVectors.get(TileImpl.Cardinal.N.ordinal())) == getLevelColor();
        boolean down = level.getTile2(position,
                TileImpl.cardinalVectors.get(TileImpl.Cardinal.S.ordinal())) == getLevelColor();
        boolean left = level.getTile2(position,
                TileImpl.cardinalVectors.get(TileImpl.Cardinal.W.ordinal())) == getLevelColor();
        boolean right = level.getTile2(position,
                TileImpl.cardinalVectors.get(TileImpl.Cardinal.E.ordinal())) == getLevelColor();
        if (up && down) {
            return Orientation.VERTICAL;
        }
        if ((down && right) || (down && left)) {
            return Orientation.HORIZONTAL_UP;
        }
        return Orientation.HORIZONTAL_DOWN;
    }

}
