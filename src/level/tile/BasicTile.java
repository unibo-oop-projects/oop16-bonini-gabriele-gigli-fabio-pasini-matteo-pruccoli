package level.tile;

import graphics.ScreenImpl;
import graphics.Sprite;
import util.Vector2;
import util.Vector2Impl;

public class BasicTile extends TileImpl {

    public BasicTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, false, false, levelColor, sprite);
    }

    public void update() {

    }

    public void render(final Vector2<Integer> position, final level.Level Level) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                this.sprite, 1.0, false);
    }

}
