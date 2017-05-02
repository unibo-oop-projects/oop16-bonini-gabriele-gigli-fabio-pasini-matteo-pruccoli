package level.tile;

import graphics.Screen;
import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class SandTile extends BasicTile {

    public SandTile(String name,int levelColor, Sprite sprite) {
        super(name,levelColor, sprite);
    }

    public void render(Vector2<Integer> position, Level level) {
        ScreenImpl.getScreen().render(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE, getSprite(new Vector2Impl<Integer>(position.getX(), position.getY()), level), 1.0, false);
    }

    public Sprite getSprite(Vector2<Integer> position, Level level) {
        sprite = getSprite(position, level, TileImpl.WATER, SpriteImpl.SANDWATERSPRITES);
        if (sprite == null) {
            if (position.getX() % 2 == 0 && position.getY() % 2 == 0) {
                sprite = SpriteImpl.SAND1;
                return sprite;
            }
            if (position.getX() % 2 == 1 && position.getY() % 2 == 0) {
                sprite = SpriteImpl.SAND2;
                return sprite;
            }
            if (position.getX() % 2 == 0 && position.getY() % 2 == 1) {
                sprite = SpriteImpl.SAND3;
                return sprite;
            }
            if (position.getX() % 2 == 1 && position.getY() % 2 == 1) {
                sprite = SpriteImpl.SAND4;
                return sprite;
            }
        }
        return sprite;
    }

}
