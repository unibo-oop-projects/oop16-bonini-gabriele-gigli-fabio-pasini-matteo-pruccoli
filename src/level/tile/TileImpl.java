package level.tile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public abstract class TileImpl implements Tile {

    protected Sprite sprite;
    protected List<SpriteImpl> sprites;
    private final int levelColor;
    protected String name;
    protected boolean solid;
    protected boolean emitter;
    protected boolean swimmable;
    private static List<TileImpl> tiles = new ArrayList<>();
    public static final int TILE_SIZE = 8;

    protected enum Cardinal {
        N, E, S, W, NE, NW, SE, SW, NE1, NW1, SE1, SW1;
    }
    
    public static final Tile GREATWALL1 = new BasicSolidTile("GreatWall", 0xFF8595A1, SpriteImpl.GREATWALL1);
    // public static final Tile GREATWALL2 = new BasicSolidTile("S
    public static final Tile SHAFT = new BasicSolidTile("Shaft", 0xFFD27D2C, SpriteImpl.SHAFT);
    public static final Tile WOODBRIDGE = new BasicTile("WoodBridge", 0xFFA9934D, SpriteImpl.WOODBRIDGE);

    public static final Tile VOID = new BasicSolidTile("Void", 0xFF000000, SpriteImpl.VOID);
    public static final Tile GRASS = new GrassTile("Grass", 0xFF00FF00, null);
    public static final Tile SAND = new SandTile("Sand", 0xFFF4DD89, null);
    public static final Tile PATH = new PathTile("Path", 0xFF875D10, null);
    public static final Tile PATH_ROCK = new PathRockTile("Rock path", 0xFF9D8672, null);
    public static final Tile TREE = new BasicSolidTile("Tree", 0xFF00CC00, SpriteImpl.TREETRUNK);
    public static final Tile ROCK = new BasicSolidTile("Rock", 0xFF7F7F7F, SpriteImpl.ROCK);
    public static final Tile WALL1 = new WallTile("Wall1", 0xFF6DC2CA, null);
    public static final Tile BRIDGE = new BridgeTile("Bridge", 0xFF464646, null);
    public static final Tile FLOOR = new FloorTile("Floor", 0xFFD04648, null);

    public static final Tile FLOWER = new BasicTile("Flower", 0xFFFFFF33, SpriteImpl.FLOWER);
    public static final Tile FLOWER2 = new BasicTile("Flower2", 0xFFFFFF00, SpriteImpl.FLOWER2);
    public static final Tile FLOWER3 = new BasicTile("Flower3", 0xFFFFFF88, SpriteImpl.FLOWER3);
    public static final Tile WALL = new BasicSolidTile("Wall", 0xFF7F0000, SpriteImpl.WALL);

    public static final Tile WATER = new AnimatedSwimmableTile("Water", 0xFF0000FF, AnimatedSprite.WATER_ANIMATION);
    public static final Tile TORCH = new EmitterTile("Torch", 0xFFFFFFFF, SpriteImpl.TORCH, 4);

    public static final List<Vector2<Integer>> cardinalVectors = Arrays.asList(new Vector2Impl<Integer>(0, -1),
            new Vector2Impl<Integer>(1, 0), new Vector2Impl<Integer>(0, 1), new Vector2Impl<Integer>(-1, 0),
            new Vector2Impl<Integer>(1, -1), new Vector2Impl<Integer>(-1, -1), new Vector2Impl<Integer>(1, 1),
            new Vector2Impl<Integer>(-1, 1));

    public TileImpl(final String name, final boolean solid, final boolean emitter, final int levelColor,
            final Sprite sprite) {
        this.name = name;
        this.solid = solid;
        this.emitter = emitter;
        this.levelColor = levelColor;
        this.sprite = sprite;
        if (!name.equals("Void")) {
            tiles.add(this);
        }
    }

    public abstract void update();

    public abstract void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity);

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

    public String getName() {
        return name;
    }

    public void setSprite(final Sprite sprite) {
        this.sprite = sprite;
    }

    public Sprite getSpriteFromPosition(final Vector2<Integer> position, final Level level, final Tile tile,
            final Sprite[] sprites) {
        if (level.getTile2(position, cardinalVectors.get(Cardinal.E.ordinal())) == tile.getLevelColor()
                || level.getTile2(position, cardinalVectors.get(Cardinal.W.ordinal())) == tile.getLevelColor()
                || level.getTile2(position, cardinalVectors.get(Cardinal.S.ordinal())) == tile.getLevelColor()
                || level.getTile2(position, cardinalVectors.get(Cardinal.N.ordinal())) == tile.getLevelColor()) {
            if (level.getTile2(position, cardinalVectors.get(Cardinal.E.ordinal())) == tile.getLevelColor()) {
                if (level.getTile2(position, cardinalVectors.get(Cardinal.N.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NE.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, cardinalVectors.get(Cardinal.S.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.E.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.W.ordinal())) == tile.getLevelColor()) {
                if (level.getTile2(position, cardinalVectors.get(Cardinal.N.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, cardinalVectors.get(Cardinal.S.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SW.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.W.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.S.ordinal())) == tile.getLevelColor()) {
                if (level.getTile2(position, cardinalVectors.get(Cardinal.W.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, cardinalVectors.get(Cardinal.E.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.S.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.N.ordinal())) == tile.getLevelColor()) {
                if (level.getTile2(position, cardinalVectors.get(Cardinal.W.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, cardinalVectors.get(Cardinal.E.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.N.ordinal()];
                return sprite;
            }
        } else {
            if (level.getTile2(position, cardinalVectors.get(Cardinal.SE.ordinal())) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.SE1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.NE.ordinal())) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.NE1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.SW.ordinal())) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.SW1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.NW.ordinal())) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.NW1.ordinal()];
                return sprite;
            }
        }
        return null;
    }

    public int getLevelColor() {
        return levelColor;
    }

}
