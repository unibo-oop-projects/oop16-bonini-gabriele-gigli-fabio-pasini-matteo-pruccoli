package level.tile;

import graphics.Sprite;

public class BasicSolidTile extends BasicTile {

    public BasicSolidTile(String name,int levelColor, Sprite sprite) {
        super(name,levelColor, sprite);
        this.solid = true;
    }

}
