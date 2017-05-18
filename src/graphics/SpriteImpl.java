package graphics;

import java.awt.Dimension;
import java.util.List;

import util.Vector2;
import util.Vector2Impl;

/** Classe Sprite. */
public class SpriteImpl implements Sprite {

    private final Dimension dimension;
    private int[] pixels;
    /** Spritesheet di tipo protected per la classe. */
    protected SpriteSheet sheet;
    private final static Dimension dim8 = new Dimension(8, 8);
    private final static Dimension dim16 = new Dimension(16, 16);
    private final static Dimension dim16x8 = new Dimension(16, 8);
    private final static Dimension particleDim = new Dimension(2, 2);
    private static final int VOIDCOLOR = 0x000000;
    private static final int REDSUPERPARTCOLOR = 0xFF7F27;
    private static final int SUPERPARTCOLOR = 0x3F9EFF;
    private static final int PARTCOLOR = 0x7F7F7F;

    // VA MESSA NELLA CLASSE SHEEP QUANDO CI SARA
    public static final List<AnimatedSprite> SHEEP_ANIMATIONS = AnimatedSprite.createAnimation(1,
            new Dimension[] { new Dimension(1, 3), new Dimension(1, 3) }, new int[] { 5 }, SpriteSheetImpl.ENEMY);

    /** Sprite Void. */
    public static final Sprite VOID = SpriteImpl.spriteFromColor(dim8, VOIDCOLOR);

    /** Sprite cave. */
    public static final Sprite CAVE = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(14, 0),
            SpriteSheetImpl.TILESET);

    /**
     * Sprites ambientali: grass, sand, path, rock, wall, redwall, cave, bridge,
     * floor.
     */
    public static final Sprite GRASS1 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite GRASS2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(1, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite GRASS3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(2, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite GRASS4 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(3, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] GRASS_SPRITES = new Sprite[] { GRASS1, GRASS2, GRASS3, GRASS4 };
    public static final Sprite[] GRASS_WATER_SPRITES = SpriteSheetImpl.GRASS_WATER.getSprites();
    public static final Sprite[] GRASS_SAND_SPRITES = SpriteSheetImpl.GRASS_SAND.getSprites();
    public static final Sprite[][] GRASS_TRANSITION_SPRITES = new Sprite[][] { GRASS_WATER_SPRITES,
            GRASS_SAND_SPRITES };
    public static final Sprite SAND1 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 2),
            SpriteSheetImpl.TILESET);
    public static final Sprite SAND2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(1, 2),
            SpriteSheetImpl.TILESET);
    public static final Sprite SAND3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(2, 2),
            SpriteSheetImpl.TILESET);
    public static final Sprite SAND4 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(3, 2),
            SpriteSheetImpl.TILESET);
    public static final Sprite SAND_STEP = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 9),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] SAND_SPRITES = new Sprite[] { SAND1, SAND2, SAND3, SAND4, SAND_STEP };
    public static final Sprite[] SAND_WATER_SPRITES = SpriteSheetImpl.SAND_WATER.getSprites();
    public static final Sprite[][] SAND_TRANSITION_SPRITES = new Sprite[][] { SAND_WATER_SPRITES };
    public static final Sprite PATH1 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 7),
            SpriteSheetImpl.TILESET);
    public static final Sprite PATH2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(1, 7),
            SpriteSheetImpl.TILESET);
    public static final Sprite PATH3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 8),
            SpriteSheetImpl.TILESET);
    public static final Sprite PATH4 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(1, 8),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] PATH_SPRITES = new Sprite[] { PATH1, PATH2, PATH3, PATH4 };
    public static final Sprite[] PATH_GRASS_SPRITES = SpriteSheetImpl.PATH_GRASS.getSprites();
    public static final Sprite[] PATH_WATER_SPRITES = SpriteSheetImpl.PATH_WATER.getSprites();
    public static final Sprite[] PATH_SAND_SPRITES = SpriteSheetImpl.PATH_SAND.getSprites();
    public static final Sprite[][] PATH_TRANSITION_SPRITES = new Sprite[][] { PATH_GRASS_SPRITES, PATH_SAND_SPRITES,
            PATH_WATER_SPRITES };

    public static final Sprite PATH_ROCK1 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(4, 9),
            SpriteSheetImpl.TILESET);
    public static final Sprite PATH_ROCK2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 9),
            SpriteSheetImpl.TILESET);
    public static final Sprite PATH_ROCK3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(6, 9),
            SpriteSheetImpl.TILESET);
    public static final Sprite PATH_ROCK4 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(7, 9),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] PATH_ROCK_SPRITES = new Sprite[] { PATH_ROCK1, PATH_ROCK2, PATH_ROCK3, PATH_ROCK4 };
    public static final Sprite[] PATH_ROCK_GRASS_SPRITES = SpriteSheetImpl.PATH_ROCK_GRASS.getSprites();
    public static final Sprite[] PATH_ROCK_WATER_SPRITES = SpriteSheetImpl.PATH_ROCK_WATER.getSprites();
    public static final Sprite[] PATH_ROCK_SAND_SPRITES = SpriteSheetImpl.PATH_ROCK_SAND.getSprites();
    public static final Sprite[][] PATH_ROCK_TRANSITION_SPRITES = new Sprite[][] { PATH_ROCK_GRASS_SPRITES,
            PATH_ROCK_SAND_SPRITES, PATH_ROCK_WATER_SPRITES };

    public static final Sprite CAVE1 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(14, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite CAVE2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(15, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite CAVE3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(14, 1),
            SpriteSheetImpl.TILESET);
    public static final Sprite CAVE4 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(15, 1),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] CAVE_SPRITES = new Sprite[] { CAVE1, CAVE2, CAVE3, CAVE4 };
    public static final Sprite[] CAVE_WATER_SPRITES = SpriteSheetImpl.CAVE_WATER.getSprites();
    public static final Sprite[][] CAVE_TRANSITION_SPRITES = new Sprite[][] { CAVE_WATER_SPRITES };

    public static final Sprite WALL_HORIZONTAL = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(8, 9),
            SpriteSheetImpl.TILESET);
    public static final Sprite WALL_ANGLE_DOWN = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(8, 5), SpriteSheetImpl.TILESET);
    public static final Sprite WALL_ANGLE_UP = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(9, 5), SpriteSheetImpl.TILESET);
    public static final Sprite WALL_VERTICAL = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(9, 9),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] WALL_SPRITES = new Sprite[] { WALL_HORIZONTAL, WALL_VERTICAL };

    public static final Sprite[] WALL_TOP_SPRITES = new Sprite[] { WALL_VERTICAL, WALL_ANGLE_UP, WALL_ANGLE_DOWN };

    public static final Sprite RED_WALL_HORIZONTAL = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(14, 9), SpriteSheetImpl.TILESET);
    public static final Sprite RED_WALL_ANGLE_DOWN = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(14, 5), SpriteSheetImpl.TILESET);
    public static final Sprite RED_WALL_ANGLE_UP = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(15, 5), SpriteSheetImpl.TILESET);
    public static final Sprite RED_WALL_VERTICAL = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(15, 9), SpriteSheetImpl.TILESET);
    public static final Sprite[] RED_WALL_SPRITES = new Sprite[] { RED_WALL_HORIZONTAL, RED_WALL_VERTICAL };

    public static final Sprite[] RED_WALL_TOP_SPRITES = new Sprite[] { RED_WALL_VERTICAL, RED_WALL_ANGLE_UP,
            RED_WALL_ANGLE_DOWN };

    public static final Sprite CAVE_WALL_HORIZONTAL = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(14, 16), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_VERTICAL = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(14, 17), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_UP_LEFT_TOP = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(12, 7), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_UP_RIGHT_TOP = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(13, 7), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_DOWN_LEFT_TOP = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(12, 8), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_DOWN_RIGHT_TOP = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(13, 8), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_UP_LEFT = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(15, 16), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_UP_RIGHT = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(15, 17), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_DOWN_LEFT = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(15, 15), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_DOWN_RIGHT = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(15, 14), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_DOWN_LEFT1 = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(15, 19), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_ANGLE_DOWN_RIGHT1 = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(15, 18), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_HORIZONTAL_UP = SpriteImpl.spriteFromSpriteSheet(new Dimension(8, 16),
            new Vector2Impl<Integer>(14, 7), SpriteSheetImpl.TILESET);
    public static final Sprite CAVE_WALL_HORIZONTAL1 = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(14, 18), SpriteSheetImpl.TILESET);
    public static final Sprite[] CAVE_WALL_SPRITES = new Sprite[] { CAVE_WALL_HORIZONTAL, CAVE_WALL_VERTICAL,
            CAVE_WALL_ANGLE_UP_RIGHT, CAVE_WALL_ANGLE_UP_LEFT, CAVE_WALL_ANGLE_DOWN_RIGHT, CAVE_WALL_ANGLE_DOWN_LEFT,
            CAVE_WALL_ANGLE_DOWN_RIGHT1, CAVE_WALL_ANGLE_DOWN_LEFT1, CAVE_WALL_HORIZONTAL1 };

    public static final Sprite[] CAVE_WALL_TOP_SPRITES = new Sprite[] { CAVE_WALL_HORIZONTAL_UP, CAVE_WALL_VERTICAL,
            CAVE_WALL_ANGLE_UP_RIGHT_TOP, CAVE_WALL_ANGLE_UP_LEFT_TOP, CAVE_WALL_ANGLE_DOWN_RIGHT_TOP,
            CAVE_WALL_ANGLE_DOWN_LEFT_TOP };

    public static final Sprite BRIDGE = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(10, 11),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] BRIDGE_SPRITES = SpriteSheetImpl.BRIDGE.getSprites();
    public static final Sprite FLOOR = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(8, 2),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] FLOOR_SPRITES = SpriteSheetImpl.FLOOR.getSprites();

    public static final Sprite HOUSE = SpriteImpl.spriteFromSpriteSheet(new Dimension(36, 42),
            new Vector2Impl<Integer>(0, 4), SpriteSheetImpl.TILESET);

    /** Sprites dei bastoni(oggetto ambientale). */
    public static final Sprite SHAFT = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 6),
            SpriteSheetImpl.TILESET);
    public static final Sprite SHAFTSAND = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 7),
            SpriteSheetImpl.TILESET);

    public static final Sprite LADDER = SpriteImpl.spriteFromSpriteSheet(new Dimension(16, 24),
            new Vector2Impl<Integer>(7, 2), SpriteSheetImpl.TILESET);

    public static final Sprite WOOD_FLOOR1 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(4, 10),
            SpriteSheetImpl.TILESET);
    public static final Sprite WOOD_FLOOR2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 10),
            SpriteSheetImpl.TILESET);
    public static final Sprite WOOD_FLOOR3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(4, 11),
            SpriteSheetImpl.TILESET);
    public static final Sprite WOOD_FLOOR4 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 11),
            SpriteSheetImpl.TILESET);
    public static final Sprite[] WOOD_FLOOR_SPRITES = new Sprite[] { WOOD_FLOOR1, WOOD_FLOOR2, WOOD_FLOOR3,
            WOOD_FLOOR4 };

    /** Sprite del pozzo. */
    public static final Sprite WELL = SpriteImpl.spriteFromSpriteSheet(dim16, new Vector2Impl<Integer>(3, 5),
            SpriteSheetImpl.TILESET);
    /** Sprites ambientali: rock, flowers, trees. */
    public static final Sprite ROCK = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(4, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite FLOWER = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite FLOWER2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(4, 2),
            SpriteSheetImpl.TILESET);
    public static final Sprite FLOWER3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 2),
            SpriteSheetImpl.TILESET);
    public static final Sprite TREETRUNK = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(6, 2),
            SpriteSheetImpl.TILESET);
    public static final Sprite TREETOP = SpriteImpl.spriteFromSpriteSheet(dim16, new Vector2Impl<Integer>(3, 0),
            SpriteSheetImpl.TILESET);
    public static final Sprite TREETOP2 = SpriteImpl.spriteFromSpriteSheet(dim16, new Vector2Impl<Integer>(4, 0),
            SpriteSheetImpl.TILESET);

    /** Sprite del palo di Torch. */
    public static final Sprite TORCH = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(7, 2),
            SpriteSheetImpl.TILESET);
    /** Sprite animata di Torchflame. */
    public static final AnimatedSprite TORCHFLAME = new AnimatedSprite(dim8, 2, 15, SpriteSheetImpl.TORCHFLAME);
    /** Sprite animata di BlueTorchflame. */
    public static final AnimatedSprite BLUETORCHFLAME = new AnimatedSprite(dim8, 2, 15, SpriteSheetImpl.BLUETORCHFLAME);

    /** Sprites dei proiettili nell'Hud. */
    public static final Sprite PROJECTILE_HUD = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 10),
            SpriteSheetImpl.TILESET);
    public static final Sprite SUPERPROJECTILE_HUD = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(1, 10), SpriteSheetImpl.TILESET);

    public static final Sprite REDSUPERPROJECTILE_HUD = SpriteImpl.spriteFromSpriteSheet(dim8,
            new Vector2Impl<Integer>(2, 10), SpriteSheetImpl.TILESET);

    /** Sprite proiettile normale. */
    public static final Sprite PROJECTILE = SpriteImpl.spriteFromSpriteSheet(dim16, new Vector2Impl<Integer>(0, 0),
            SpriteSheetImpl.PROJECTILES);
    /** Sprite animata super-proiettile. */
    public static final AnimatedSprite SUPERPROJECTILE = new AnimatedSprite(dim16, 2, 15,
            SpriteSheetImpl.SUPERPROJECTILE);
    /** Sprite animata super-proiettile rosso. */
    public static final AnimatedSprite REDSUPERPROJECTILE = new AnimatedSprite(dim16, 2, 15,
            SpriteSheetImpl.REDSUPERPROJECTILE);

    /**
     * Sprites dei vari particle, ricavati da dei colori: grigio, azzurro e
     * rosso.
     */
    public static final Sprite PARTICLE = SpriteImpl.spriteFromColor(particleDim, PARTCOLOR);
    public static final Sprite SUPERPARTICLE = SpriteImpl.spriteFromColor(particleDim, SUPERPARTCOLOR);
    public static final Sprite REDSUPERPARTICLE = SpriteImpl.spriteFromColor(particleDim, REDSUPERPARTCOLOR);

    /** Sprite dell'elmo. */
    public static final Sprite HELM = SpriteImpl.spriteFromSpriteSheet(dim16x8, new Vector2Impl<Integer>(5, 0),
            SpriteSheetImpl.TILESET);
    /** Sprites della chiave. */
    public static final Sprite KEY = SpriteImpl.spriteFromSpriteSheet(dim16x8, new Vector2Impl<Integer>(5, 2),
            SpriteSheetImpl.TILESET);

    public static final Sprite GOLDCHEST = SpriteImpl.spriteFromSpriteSheet(dim16x8, new Vector2Impl<Integer>(5, 1),
            SpriteSheetImpl.TILESET);
    public static final Sprite AMMOCHEST = SpriteImpl.spriteFromSpriteSheet(dim16x8, new Vector2Impl<Integer>(6, 5),
            SpriteSheetImpl.TILESET);
    public static final Sprite BIGAMMOCHEST = SpriteImpl.spriteFromSpriteSheet(dim16x8, new Vector2Impl<Integer>(7, 5),
            SpriteSheetImpl.TILESET);

    /** Sprite dei cuori (salute del player) da renderizzare nell'Hud. */
    public static final AnimatedSprite HEART = new AnimatedSprite(new Dimension(16, 10), 2, 15,
            SpriteSheetImpl.HEARTBIT);
    /** Sprite di pozione. */
    public static final Sprite POTION = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(4, 1),
            SpriteSheetImpl.TILESET);
    /** Sprite di pozione grande. */
    public static final Sprite BIGPOTION = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 1),
            SpriteSheetImpl.TILESET);

    /**
     * Sprite animato della cornice "di sangue" dopo che il player ha subito
     * gravi ferite.
     */
    public static final AnimatedSprite BLOOD = new AnimatedSprite(new Dimension(300, 168), 2, 15,
            SpriteSheetImpl.BLOOD);

    /** Sprite animato dello scorrere dell'acqua. */
    public static final AnimatedSprite WATER_ANIMATION = new AnimatedSprite(dim8, 4, 50, SpriteSheetImpl.WATER);

    public static final AnimatedSprite DARK_WATER_ANIMATION = new AnimatedSprite(dim8, 4, 50,
            SpriteSheetImpl.DARK_WATER);

    /**
     * Costruttore per sprite che prende come param la dimensione
     * 
     * @param dimension
     *            dimensione dello sprite.
     */
    public SpriteImpl(final Dimension dimension) {
        this.dimension = new Dimension(dimension);
    }

    /**
     * Costruttore per sprite da uno SpriteSheet.
     * 
     * @param dimension
     *            dimensione sprite.
     * @param position
     *            posizione nello sheet.
     * @param sheet
     *            sheet da cui prenderlo.
     * @return
     */
    public static Sprite spriteFromSpriteSheet(final Dimension dimension, final Vector2<Integer> position,
            final SpriteSheet sheet) {
        SpriteImpl s = new SpriteImpl(dimension);
        s.pixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        s.sheet = sheet;
        s.loadFromSheet(new Vector2Impl<Integer>((int) (position.getX() * dimension.getWidth()),
                (int) (position.getY() * dimension.getHeight())));
        return s;
    }

    /**
     * Costruttore da un colore.
     * 
     * @param dimension
     *            dimensione sprite.
     * @param color
     *            colore.
     * @return
     */
    public static Sprite spriteFromColor(final Dimension dimension, final int color) {
        SpriteImpl s = new SpriteImpl(dimension);
        s.pixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        for (int i = 0; i < dimension.getWidth() * dimension.getHeight(); i++) {
            s.pixels[i] = color;
        }
        return s;
    }

    /**
     * Costruttore sprite da pixels
     * 
     * @param dimension
     *            dimensione
     * @param pixels
     *            vettore di pixels
     * @return
     */
    public static SpriteImpl spriteFromPixels(final Dimension dimension, final int[] pixels) {
        SpriteImpl s = new SpriteImpl(dimension);
        s.pixels = pixels.clone();
        return s;
    }

    /**
     * Costruttore sprite da un altro sprite
     * 
     * @param dimension
     *            dimensione sprite
     * @param position
     *            posizione da cui "ritagliarlo"
     * @param sprite
     *            sprite da cui "ritagliarlo"
     * @return
     */
    public static Sprite spriteFromSprite(final Dimension dimension, final Vector2<Integer> position,
            final Sprite sprite) {
        SpriteImpl s = new SpriteImpl(dimension);
        s.pixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        s.loadFromSprite(new Vector2Impl<Integer>(position.getX() * (int) dimension.getWidth(),
                position.getY() * (int) dimension.getHeight()), sprite);
        return s;
    }

    private void loadFromSheet(final Vector2<Integer> position) {
        for (int y = 0; y < dimension.getHeight(); y++) {
            for (int x = 0; x < dimension.getWidth(); x++) {
                pixels[x + y * (int) dimension.getWidth()] = sheet.getPixels()[(x + position.getX())
                        + (y + position.getY()) * (int) sheet.getDimension().getWidth()];
            }
        }
    }

    private void loadFromSprite(final Vector2<Integer> position, final Sprite sprite) {
        for (int y = 0; y < dimension.getHeight(); y++) {
            for (int x = 0; x < dimension.getWidth(); x++) {
                pixels[x + y * (int) dimension.getWidth()] = sprite.getPixels()[(x + position.getX())
                        + (y + position.getY()) * (int) dimension.getWidth()];
            }
        }
    }

    @Override
    public int[] getPixels() {
        return pixels;
    }

    @Override
    public void setPixels(int[] pixels) {
        this.pixels = pixels;
    }

    @Override
    public Dimension getDimension() {
        return new Dimension(dimension);
    }

}