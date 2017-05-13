package level.tile;

import graphics.Sprite;

public class BasicSolidTile extends BasicTile {

    public BasicSolidTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
        this.solid = true;
    }

}
