package level.tile;

import java.util.ArrayList;
import java.util.List;

import graphics.Sprite;
import util.Vector2;

public abstract class TileImpl implements Tile {

    protected Sprite sprite;
    public final int levelColor;
    protected boolean solid;
    protected boolean emitter;
    protected boolean swimmable;
    private static List<TileImpl> tiles = new ArrayList<>();
    public TileImpl(boolean solid, boolean emitter, int levelColor, Sprite sprite) {
        this.solid = solid;
        this.emitter = emitter;
        this.levelColor = levelColor;
        this.sprite = sprite;
        if (sprite != null) {
            tiles.add(this);
        }
    }

    public abstract void update();

    public abstract void render(Vector2 position);

    public boolean isSolid() {
        return solid;
    }

    public boolean isEmitter() {
        return emitter;
    }

    public boolean isSwimmable() {
        return swimmable;
    }

    public static List<TileImpl> getTiles() {
        return tiles;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

}
