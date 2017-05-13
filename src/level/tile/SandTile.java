package level.tile;

import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class SandTile extends BasicTile {

    public SandTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
    }

    public void render(final Vector2<Integer> position, final Level level) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(position, level), 1.0, false);
    }

    public Sprite getSprite(final Vector2<Integer> position, final Level level) {
        sprite = getSprite(position, level, TileImpl.WATER, SpriteImpl.SAND_WATER_SPRITES);
        if (sprite == null) {
            if (position.getX() % 2 == 0 && position.getY() % 2 == 0) {
                if (level.getSandSteps().contains(position)) {
                    sprite = SpriteImpl.SAND_STEP1;
                } else {
                    sprite = SpriteImpl.SAND1;
                }
                return sprite;
            }
            if (position.getX() % 2 == 1 && position.getY() % 2 == 0) {
                if (level.getSandSteps().contains(position)) {
                    sprite = SpriteImpl.SAND_STEP2;
                } else {
                    sprite = SpriteImpl.SAND2;
                }
                return sprite;
            }
            if (position.getX() % 2 == 0 && position.getY() % 2 == 1) {
                if (level.getSandSteps().contains(position)) {
                    sprite = SpriteImpl.SAND_STEP3;
                } else {
                    sprite = SpriteImpl.SAND3;
                }
                return sprite;
            }
            if (position.getX() % 2 == 1 && position.getY() % 2 == 1) {
                if (level.getSandSteps().contains(position)) {
                    sprite = SpriteImpl.SAND_STEP4;
                } else {
                    sprite = SpriteImpl.SAND4;
                }
                return sprite;
            }
        }
        return sprite;
    }

}
