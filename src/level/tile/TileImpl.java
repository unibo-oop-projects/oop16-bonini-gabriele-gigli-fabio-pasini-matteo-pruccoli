package level.tile;

import java.util.ArrayList;
import java.util.List;

import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import util.Vector2;

/** Classe Tile. */
public abstract class TileImpl implements Tile {

    private Sprite sprite;
    private final int levelColor;
    private String name;
    private boolean solid;
    private boolean emitter;
    private boolean swimmable;
    private static List<Tile> tiles = new ArrayList<>();
    /** Dimensione delle tiles. */
    public static final int TILE_SIZE = 8;

    /** Tile Palo. */
    public static final Tile SHAFT = new BasicSolidTile("Shaft", 0xFFD27D2C, SpriteImpl.SHAFT);

    /** Tile Nulla. */
    public static final Tile VOID = new BasicSolidTile("Void", 0xFF000000, SpriteImpl.VOID);
    /** Tile Acqua. */
    public static final Tile WATER = new AnimatedSwimmableTile("Water", 0xFF0000FF, AnimatedSprite.WATER_ANIMATION);
    /** Tile Sand. */
    public static final Tile SAND = new TerrainTile("Sand", 0xFFF4DD89, SpriteImpl.SAND_SPRITES,
            SpriteImpl.SAND_TRANSITION_SPRITES, new Tile[] { WATER });
    /** Tile Erba. */
    public static final Tile GRASS = new TerrainTile("Grass", 0xFF00FF00, SpriteImpl.GRASS_SPRITES,
            SpriteImpl.GRASS_TRANSITION_SPRITES, new Tile[] { WATER, SAND });
    /** Tile Sentiero. */
    public static final Tile PATH = new TerrainTile("Path", 0xFF875D10, SpriteImpl.PATH_SPRITES,
            SpriteImpl.PATH_TRANSITION_SPRITES, new Tile[] { GRASS, SAND, WATER });
    /** Tile Sentiero di roccia. */
    public static final Tile PATH_ROCK = new TerrainTile("Rock path", 0xFF9D8672, SpriteImpl.PATH_ROCK_SPRITES,
            SpriteImpl.PATH_ROCK_TRANSITION_SPRITES, new Tile[] { GRASS, SAND, WATER });
    /** Tile Albero. */
    public static final Tile TREE = new TreeTile("Tree", 0xFF00CC00, SpriteImpl.TREETRUNK, SpriteImpl.TREETOP);
    /** Tile Albero. */
    public static final Tile TREE1 = new TreeTile("Tree1", 0xFF22B14C, SpriteImpl.TREETRUNK, SpriteImpl.TREETOP2);
    /** Tile Albero. */
    public static final Tile TREE2 = new TreeTile("Tree2", 0xFF45A045, SpriteImpl.TREETRUNK, SpriteImpl.TREETOP4);
    /** Tile Roccia. */
    public static final Tile ROCK = new BasicSolidTile("Rock", 0xFF7F7F7F, SpriteImpl.ROCK);

    public static final Tile PLATEAU = new SolidTerrainTile("Plateau", 0xFF567789, SpriteImpl.PLATEAU_SPRITES,
            SpriteImpl.PLATEAU_TRANSITION_SPRITES, new Tile[] { GRASS, SAND, WATER });
    /** Tile Muro. */
    public static final Tile WALL1 = new SimpleWallTile("Wall1", 0xFF6DC2CA, SpriteImpl.WALL_SPRITES,
            SpriteImpl.WALL_TOP_SPRITES);
    /** Tile Muro rosso. */
    public static final Tile RED_WALL = new SimpleWallTile("Red Wall", 0xFF772D2D, SpriteImpl.RED_WALL_SPRITES,
            SpriteImpl.RED_WALL_TOP_SPRITES);
    public static final Tile CAVE_WALL = new ComplexWallTile("Cave Wall", 0xFF7F3300, SpriteImpl.CAVE_WALL_SPRITES,
            SpriteImpl.CAVE_WALL_TOP_SPRITES);

    public static final Tile HOUSE_WALL = new ComplexWallTile("House Wall", 0xFFB88528, SpriteImpl.HOUSE_WALL_SPRITES,
            SpriteImpl.HOUSE_WALL_TOP_SPRITES);
    /** Tile Ponte. */
    public static final Tile VERTICAL_BRIDGE = new BlockTile("Vertical Bridge", 0xFF464646,
            SpriteImpl.VERTICAL_BRIDGE_SPRITES, SpriteImpl.VERTICAL_BRIDGE);
    /** Tile Ponte. */
    public static final Tile HORIZONTAL_BRIDGE = new BlockTile("Horizontal Bridge", 0xFF461586,
            SpriteImpl.HORIZONTAL_BRIDGE_SPRITES, SpriteImpl.HORIZONTAL_BRIDGE);
    /** Tile Pavimento. */
    public static final Tile FLOOR = new BlockTile("Floor", 0xFFD04648, SpriteImpl.FLOOR_SPRITES, SpriteImpl.FLOOR);

    public static final Tile WOOD_FLOOR = new TerrainTile("Wood Floor", 0xFFD8A068, SpriteImpl.WOOD_FLOOR_SPRITES,
            new Sprite[][] {}, new Tile[] {});

    public static final Tile BRICK_FLOOR = new TerrainTile("Brick Floor", 0xFF854C30, SpriteImpl.BRICK_SPRITES,
            new Sprite[][] {}, new Tile[] {});

    public static final Tile OLD_BRICK_FLOOR = new TerrainTile("Old Brick Floor", 0xFF757161,
            SpriteImpl.OLD_BRICK_SPRITES, new Sprite[][] {}, new Tile[] {});

    /** Tile Fiore. */
    public static final Tile FLOWER = new BasicTile("Flower", 0xFFFFFF33, SpriteImpl.FLOWER);
    /** Tile Fiore. */
    public static final Tile FLOWER2 = new BasicTile("Flower2", 0xFFFFFF00, SpriteImpl.FLOWER2);
    /** Tile Fiore. */
    public static final Tile FLOWER3 = new BasicTile("Flower3", 0xFFFFFF88, SpriteImpl.FLOWER3);
    public static final Tile DARK_WATER = new AnimatedSwimmableTile("Dark Water", 0xFF154AA8,
            AnimatedSprite.DARK_WATER_ANIMATION);
    public static final Tile WATERFALL = new AnimatedSolidTile("Waterfall", 0xFF1B87E0, SpriteImpl.WATERFALL_ANIMATION);

    public static final Tile CAVE = new TerrainTile("Cave", 0xFF4C1E00, SpriteImpl.CAVE_SPRITES,
            SpriteImpl.CAVE_TRANSITION_SPRITES, new Tile[] { DARK_WATER });
    /** Tile Torcia . */
    public static final Tile TORCH = new TorchTile("Torch", 0xFFFFFFFF, SpriteImpl.TORCH, 4, SpriteImpl.TORCHFLAME);
    /** Tile Torcia blu . */
    public static final Tile BLUE_TORCH = new TorchTile("Blue Torch", 0xFFEEEEEE, SpriteImpl.TORCH, 4,
            SpriteImpl.BLUETORCHFLAME);

    /**
     * Costruttore per creare una tile dato un nome, le proprietà della tile ,
     * il colore associato ed una sprite.
     * 
     * @param name
     *            Nome della tile.
     * @param solid
     *            Solidità della tile.
     * @param emitter
     *            Emissività della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Immagine da visualizzare quando la tile viene renderizzata.
     */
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

    @Override
    public abstract void update();

    @Override
    public abstract void render(final Vector2<Integer> position, final double luminosity);

    @Override
    public boolean isSolid() {
        return solid;
    }

    @Override
    public boolean isEmitter() {
        return emitter;
    }

    @Override
    public boolean isSwimmable() {
        return swimmable;
    }

    @Override
    public void setSwimmable(final boolean swimmable) {
        this.swimmable = swimmable;
    }

    @Override
    public void setSolid(final boolean solid) {
        this.solid = solid;
    }

    @Override
    public void setEmitter(final boolean emitter) {
        this.emitter = emitter;
    }

    /**
     * Ritorna l'array contenente tutti i tipi di tile che possone essere
     * creati.
     * 
     * @return Array contenente tutte le tiles.
     */
    public static List<Tile> getTiles() {
        return tiles;
    }

    @Override
    public Sprite getSprite() {
        return sprite;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setSprite(final Sprite sprite) {
        this.sprite = sprite;
    }

    @Override
    public int getLevelColor() {
        return levelColor;
    }

}
