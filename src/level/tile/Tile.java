package level.tile;

import graphics.Sprite;
import util.Vector2;

public interface Tile {

    int TILE_SIZE = 8;

    void update();

    void render(Vector2 position);

    boolean isSolid();

    boolean isEmitter();

    boolean isSwimmable();

    Sprite getSprite();

    void setSprite(Sprite sprite);

}