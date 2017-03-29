package level.tile;

import graphics.Sprite;

public class BasicSolidTile extends BasicTile {

    public BasicSolidTile(int levelColor, Sprite sprite) {
        super(levelColor, sprite);
        this.solid=true;
    }
}
