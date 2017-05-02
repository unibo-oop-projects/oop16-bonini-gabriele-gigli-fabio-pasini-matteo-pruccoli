package level.tile;

import graphics.ScreenImpl;
import graphics.Sprite;
import level.Level;
import util.Vector2;

public class BasicTile extends TileImpl {

    public BasicTile(String name,int levelColor, Sprite sprite) {
        super(name,false, false, levelColor, sprite);
    }

    public void update() {

    }

    public void render(Vector2<Integer> position,Level Level) {
        ScreenImpl.getScreen().render(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE, this.sprite, 1.0,false);
    }

}
