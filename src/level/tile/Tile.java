package level.tile;

import graphics.Sprite;
import level.Level;
import util.Vector2;

public interface Tile {

    void update();

    void render(Vector2<Integer> position, Level level);

    boolean isSolid();

    boolean isEmitter();

    boolean isSwimmable();

    Sprite getSprite(Vector2<Integer> position, Level level);

    String getName();

    void setSprite(Sprite sprite);

    Sprite getSprite(Vector2<Integer> position, Level level, Tile tile, Sprite[] sprites);

    int getLevelColor();

}