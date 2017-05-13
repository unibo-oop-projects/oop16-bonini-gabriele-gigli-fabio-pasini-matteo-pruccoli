package level.tile;

import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class PathTile extends BasicTile {

    public PathTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
    }

    public void render(final Vector2<Integer> position, final Level level) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(position, level), 1.0, false);
    }

    public Sprite getSprite(final Vector2<Integer> position, final Level level) {
        sprite = getSprite(position, level, TileImpl.GRASS, SpriteImpl.PATH_GRASS_SPRITES);
        if (sprite == null) {
            sprite = getSprite(position, level, TileImpl.SAND, SpriteImpl.PATH_SAND_SPRITES);
            if (sprite == null) {
                sprite = getSprite(position, level, TileImpl.WATER, SpriteImpl.PATH_WATER_SPRITES);
                if (sprite == null) {
                    if (position.getX() % 2 == 0 && position.getY() % 2 == 0) {
                        sprite = SpriteImpl.PATH1;
                        return sprite;
                    }
                    if (position.getX() % 2 == 1 && position.getY() % 2 == 0) {
                        sprite = SpriteImpl.PATH2;
                        return sprite;
                    }
                    if (position.getX() % 2 == 0 && position.getY() % 2 == 1) {
                        sprite = SpriteImpl.PATH3;
                        return sprite;
                    }
                    if (position.getX() % 2 == 1 && position.getY() % 2 == 1) {
                        sprite = SpriteImpl.PATH4;
                        return sprite;
                    }
                }
            }
        }
        return sprite;
    }

}
