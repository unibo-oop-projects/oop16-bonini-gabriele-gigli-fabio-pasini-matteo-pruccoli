package level.tile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;

/** Classe Tile. */
public abstract class TileImpl implements Tile {

    /** Immagine da renderizzare. */
    protected Sprite sprite;
    /** Lista di immagini da renderizzare. */
    protected List<Sprite> sprites;
    private final int levelColor;
    /** Nome della tile. */
    protected String name;
    /** Solidità della tile. */
    protected boolean solid;
    /** Emissività della tile. */
    protected boolean emitter;
    /** Nuotabilità della tile. */
    protected boolean swimmable;
    private static List<Tile> tiles = new ArrayList<>();
    /** Dimensione delle tiles. */
    public static final int TILE_SIZE = 8;

    /** Tile Muro. */
    public static final Tile GREATWALL1 = new BasicSolidTile("GreatWall", 0xFF8595A1, SpriteImpl.GREATWALL1);
    // public static final Tile GREATWALL2 = new BasicSolidTile("S
    /** Tile Palo. */
    public static final Tile SHAFT = new BasicSolidTile("Shaft", 0xFFD27D2C, SpriteImpl.SHAFT);
    /** Tile Ponte. */
    public static final Tile WOODBRIDGE = new BasicTile("WoodBridge", 0xFFA9934D, SpriteImpl.WOODBRIDGE);

    /** Tile Nulla. */
    public static final Tile VOID = new BasicSolidTile("Void", 0xFF000000, SpriteImpl.VOID);
    /** Tile Erba. */
    public static final Tile GRASS = new GrassTile("Grass", 0xFF00FF00, null);
    /** Tile Sand. */
    public static final Tile SAND = new SandTile("Sand", 0xFFF4DD89, null);
    /** Tile Sentiero. */
    public static final Tile PATH = new PathTile("Path", 0xFF875D10, null);
    /** Tile Sentiero di roccia. */
    public static final Tile PATH_ROCK = new PathRockTile("Rock path", 0xFF9D8672, null);
    /** Tile Albero. */
    public static final Tile TREE = new BasicSolidTile("Tree", 0xFF00CC00, SpriteImpl.TREETRUNK);
    /** Tile Roccia. */
    public static final Tile ROCK = new BasicSolidTile("Rock", 0xFF7F7F7F, SpriteImpl.ROCK);
    /** Tile Muro. */
    public static final Tile WALL1 = new WallTile("Wall1", 0xFF6DC2CA, null, SpriteImpl.WALL_SPRITES);
    /** Tile Muro rosso. */
    public static final Tile RED_WALL = new WallTile("Red Wall", 0xFF772D2D, null, SpriteImpl.RED_WALL_SPRITES);
    /** Tile Ponte. */
    public static final Tile BRIDGE = new BridgeTile("Bridge", 0xFF464646, null);
    /** Tile Pavimento. */
    public static final Tile FLOOR = new FloorTile("Floor", 0xFFD04648, null);

    /** Tile Fiore. */
    public static final Tile FLOWER = new BasicTile("Flower", 0xFFFFFF33, SpriteImpl.FLOWER);
    /** Tile Fiore. */
    public static final Tile FLOWER2 = new BasicTile("Flower2", 0xFFFFFF00, SpriteImpl.FLOWER2);
    /** Tile Fiore. */
    public static final Tile FLOWER3 = new BasicTile("Flower3", 0xFFFFFF88, SpriteImpl.FLOWER3);
    /** Tile Muro. */
    public static final Tile WALL = new BasicSolidTile("Wall", 0xFF7F0000, SpriteImpl.WALL);

    /** Tile Acqua. */
    public static final Tile WATER = new AnimatedSwimmableTile("Water", 0xFF0000FF, AnimatedSprite.WATER_ANIMATION);
    /** Tile Torcia . */
    public static final Tile TORCH = new EmitterTile("Torch", 0xFFFFFFFF, SpriteImpl.TORCH, 4);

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

    /**
     * Funzione eseguita 60 volte al secondo, gestisce la ligica delle tile.
     */

    public abstract void update();

    /**
     * Renderizza le tile in una certa posizione e con una certa luminosità.
     * 
     * @param position
     *            Posizione in cui renderizzare la tile.
     * @param level
     *            Livello di apparteneza della tile.
     * @param luminosity
     *            Moltiplicatore di luminosità.
     */

    public abstract void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity);

    /**
     * Ritorna lo stato di solidità della tile.
     * 
     * @return True se la tile è solida, false altrimenti.
     */

    public boolean isSolid() {
        return solid;
    }

    /**
     * Ritorna lo stato di emissione della tile.
     * 
     * @return True se la tile emmette luce, false altrimenti.
     */

    public boolean isEmitter() {
        return emitter;
    }

    /**
     * Ritorna lo stato di nuotabilità della tile.
     * 
     * @return True se la tile è nuotabile, false altrimenti.
     */

    public boolean isSwimmable() {
        return swimmable;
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

    /**
     * Ritorna la sprite associata alla tile.
     * 
     * @return sprite che viene visualizzata quando la tile viene renderizzata.
     */

    public Sprite getSprite() {
        return sprite;
    }

    /**
     * Ritorna il nome associato alla tile.
     * 
     * @return Denominazione della tile.
     */

    public String getName() {
        return name;
    }

    /**
     * Setta la sprite della tile.
     * 
     * @param sprite
     *            Sprite da associare alla tile.
     */

    public void setSprite(final Sprite sprite) {
        this.sprite = sprite;
    }

    /**
     * Ritorna il colore che deve essere usato nel file di creazione del livello
     * per associare una posizione ad una tile.
     * 
     * @return Colore associato alla tile.
     */

    public int getLevelColor() {
        return levelColor;
    }

}
