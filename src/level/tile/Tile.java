package level.tile;

import java.util.Optional;

import graphics.Sprite;
import level.Level;
import util.Vector2;

public interface Tile {

    void update();

    void render(Vector2<Integer> position, Level level,Optional<Double> luminosity);

    boolean isSolid();

    boolean isEmitter();

    boolean isSwimmable();

    Sprite getSprite();

    String getName();

    void setSprite(Sprite sprite);

    Sprite getSpriteFromPosition(Vector2<Integer> position, Level level, Tile tile, Sprite[] sprites);

    int getLevelColor();

}