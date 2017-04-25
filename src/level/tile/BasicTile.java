package level.tile;

import graphics.ScreenImpl;
import graphics.Sprite;
import level.Level;

public class BasicTile extends TileImpl {

    public BasicTile(String name,int levelColor, Sprite sprite) {
        super(name,false, false, levelColor, sprite);
    }

    public void update() {

    }

    public void render(int x, int y,Level Level) {
        ScreenImpl.getScreen().render(x * Tile.TILE_SIZE, y * Tile.TILE_SIZE, this.sprite, 1.0,false);
    }

}
