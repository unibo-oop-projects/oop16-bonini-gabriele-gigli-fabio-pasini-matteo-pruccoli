package level.tile;

import java.util.ArrayList;
import java.util.List;

import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;

public abstract class TileImpl implements Tile{

    protected Sprite sprite;
    protected List<Sprite> sprites;
    private final int levelColor;
    protected String name;
    protected boolean solid;
    protected boolean emitter;
    protected boolean swimmable;
    private static List<Tile> tiles = new ArrayList<>();
    protected enum Cardinal {
        N, E, S, W, NE, NW, SE, SW, NE1, NW1, SE1, SW1;
    }

    public static final Tile VOID = new BasicSolidTile("Void", 0xFF000000, SpriteImpl.VOID);
    public static final Tile GRASS = new GrassTile("Grass", 0xFF00FF00, SpriteImpl.GRASS);
    public static final Tile SAND = new SandTile("Sand", 0xFFF4DD89, SpriteImpl.SAND1);
    public static final Tile TREE = new BasicSolidTile("Tree", 0xFF00CC00, SpriteImpl.TREETRUNK);
    public static final Tile ROCK = new BasicSolidTile("Rock", 0xFF7F7F7F, SpriteImpl.ROCK);
    public static final Tile WATER = new AnimatedSwimmableTile("Water", 0xFF0000FF, AnimatedSprite.WATER_ANIMATION);
    public static final Tile TORCH = new EmitterTile("Torch", 0xFFFFFFFF, SpriteImpl.TORCH, 4);

    public TileImpl(String name, boolean solid, boolean emitter, int levelColor, Sprite sprite) {
        this.name = name;
        this.solid = solid;
        this.emitter = emitter;
        this.levelColor = levelColor;
        this.sprite = sprite;
        if (!sprite.equals(SpriteImpl.VOID)) {
            tiles.add(this);
        }
    }

    public abstract void update();

    public abstract void render(int x, int y, Level level);

    public boolean isSolid() {
        return solid;
    }

    public boolean isEmitter() {
        return emitter;
    }

    public boolean isSwimmable() {
        return swimmable;
    }

    public static List<Tile> getTiles() {
        return tiles;
    }

    public Sprite getSprite(Vector2<Integer> position, Level level) {
        return sprite;
    }

    public String getName() {
        return name;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public Sprite getSprite(Vector2<Integer> position, Level level, Tile tile, Sprite[] sprites) {
        if (level.getTile2(position, 1, 0) == tile.getLevelColor() || level.getTile2(position, -1, 0) == tile.getLevelColor() || level.getTile2(position, 0, 1) == tile.getLevelColor() || level.getTile2(position, 0, -1) == tile.getLevelColor()) {
            if (level.getTile2(position, 1, 0) == tile.getLevelColor()) {
                if (level.getTile2(position, 0, -1) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NE.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, 0, 1) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.E.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, -1, 0) == tile.getLevelColor()) {
                if (level.getTile2(position, 0, -1) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, 0, 1) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SW.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.W.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, 0, 1) == tile.getLevelColor()) {
                if (level.getTile2(position, -1, 0) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, 1, 0) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.S.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, 0, -1) == tile.getLevelColor()) {
                if (level.getTile2(position, -1, 0) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, 1, 0) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.N.ordinal()];
                return sprite;
            }
        } else {
            if (level.getTile2(position, 1, 1) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.SE1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, 1, -1) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.NE1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, -1, 1) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.SW1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, -1, -1) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.NW1.ordinal()];
                return sprite;
            }
        }
        return null;
    }
    
    public int getLevelColor(){
    	return levelColor;
    }

}