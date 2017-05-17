package graphics;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import util.Vector2;
import util.Vector2Impl;

/** Classe SpriteSheet. */
public class SpriteSheetImpl implements SpriteSheet {

<<<<<<< HEAD
	private Dimension dimension;
	private int[] pixels;
	private SpriteImpl[] sprites;
	/** SpriteSheet principali, contenente tiles e oggetti di gioco. */
	public static final SpriteSheetImpl TILESET = new SpriteSheetImpl("/spritesheets/tileset.png",
			new Dimension(128, 160));

	private static final SpriteSheetImpl BLOODSET = new SpriteSheetImpl("/spritesheets/blood.png",
			new Dimension(600, 168));

	/** SpriteSheet contenente la cornice di salute al limite del giocatore. */
	public static SpriteSheet BLOOD = new SpriteSheetImpl(BLOODSET, new Vector2Impl<Integer>(0, 0), new Dimension(2, 1),
			new Dimension(300, 168));
	/** SpriteSheet contenente tutti i proiettili. */
	public static final SpriteSheetImpl PROJECTILES = new SpriteSheetImpl("/spritesheets/projectiles.png",
			new Dimension(48, 48));
	/** SpriteSheet per sprite animate contenente il super-proiettile. */
	public static SpriteSheet SUPERPROJECTILE = new SpriteSheetImpl(PROJECTILES, new Vector2Impl<Integer>(1, 0),
			new Dimension(2, 1), new Dimension(16, 16));
	/** SpriteSheet per sprite animate contenente il super-proiettile rosso. */
	public static SpriteSheet REDSUPERPROJECTILE = new SpriteSheetImpl(PROJECTILES, new Vector2Impl<Integer>(1, 1),
			new Dimension(2, 1), new Dimension(16, 16));

	/** SpriteSheet delle animazioni del player. */
	public static SpriteSheetImpl PLAYER = new SpriteSheetImpl("/spritesheets/player.png", new Dimension(64, 224));
	/** SpriteSheet delle animazioni della seconda skin del player. */
	public static SpriteSheetImpl PLAYER2 = new SpriteSheetImpl("/spritesheets/player2.png", new Dimension(64, 224));
	/** SpriteSheet delle animazioni della terza skin del player. */
	public static SpriteSheetImpl PLAYER3 = new SpriteSheetImpl("/spritesheets/player3.png", new Dimension(64, 224));

	/** SpriteSheet delle animazioni del enemy. */
	public static SpriteSheetImpl ENEMY = new SpriteSheetImpl("/spritesheets/enemy.png", new Dimension(64, 112));
	/** SpriteSheet delle animazioni della seconda sprite di enemy. */
	public static SpriteSheetImpl ENEMY2 = new SpriteSheetImpl("/spritesheets/enemy2.png", new Dimension(64, 112));

	/** SpriteSheet delle animazioni della pecora. */
	public static SpriteSheetImpl SHEEP = new SpriteSheetImpl("/spritesheets/sheep.png", new Dimension(64, 48));
	/** SpriteSheet delle animazioni dei cuori di salute dell'Hud del gioco. */
	public static SpriteSheet HEARTBIT = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(6, 2),
			new Dimension(2, 1), new Dimension(16, 10));
	/** SpriteSheet delle animazioni di Door. */
	public static SpriteSheet DOORSET = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 5),
			new Dimension(4, 1), new Dimension(16, 24));
	/** SpriteSheet delle animazioni di Chest. */
	public static SpriteSheet CHESTSET = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 9),
			new Dimension(4, 1), new Dimension(16, 16));
	/** SpriteSheet delle animazioni dell'acqua. */
	public static SpriteSheet WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 1), new Dimension(4, 1),
			new Dimension(8, 8));
	/** SpriteSheet delle animazioni della torcia rossa. */
	public static SpriteSheet TORCHFLAME = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(11, 0),
			new Dimension(1, 2), new Dimension(8, 8));
	/** SpriteSheet delle animazioni della torcia blu. */
	public static SpriteSheet BLUETORCHFLAME = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(12, 0),
			new Dimension(1, 2), new Dimension(8, 8));

	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra grass e
	 * water.
	 */
	public static SpriteSheet GRASS_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 3),
			new Dimension(4, 3), new Dimension(8, 8));
	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra sand e
	 * water.
	 */
	public static SpriteSheet SAND_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(4, 3),
			new Dimension(4, 3), new Dimension(8, 8));
	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra grass e
	 * sand.
	 */
	public static SpriteSheet GRASS_SAND = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(8, 3),
			new Dimension(4, 3), new Dimension(8, 8));
	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra path e
	 * grass.
	 */
	public static SpriteSheet PATH_GRASS = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(2, 6),
			new Dimension(4, 3), new Dimension(8, 8));
	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra path e
	 * sand.
	 */
	public static SpriteSheet PATH_SAND = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(6, 6),
			new Dimension(4, 3), new Dimension(8, 8));

	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra path e
	 * water.
	 */
	public static SpriteSheet PATH_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(10, 6),
			new Dimension(4, 3), new Dimension(8, 8));

	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra rock e
	 * grass.
	 */
	public static SpriteSheet PATH_ROCK_GRASS = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 12),
			new Dimension(4, 3), new Dimension(8, 8));
	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra rock e
	 * sand.
	 */
	public static SpriteSheet PATH_ROCK_SAND = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(4, 12),
			new Dimension(4, 3), new Dimension(8, 8));
	/**
	 * SpriteSheet , estratto da tileset, delle tile di contatto tra rock e
	 * water.
	 */
	public static SpriteSheet PATH_ROCK_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(8, 12),
			new Dimension(4, 3), new Dimension(8, 8));
	/**
	 * SpriteSheet , estratto da tileset, delle tile del ponte sospeso
	 * sull'acqua
	 */
	public static SpriteSheet BRIDGE = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(10, 9),
			new Dimension(4, 2), new Dimension(8, 8));
	/** SpriteSheet , estratto da tileset, delle tile di pavimento */
	public static SpriteSheet FLOOR = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(12, 12),
			new Dimension(4, 2), new Dimension(8, 8));

	/**
	 * Costruttore di SpriteSheetImpl tramite un percorso di un immagine.
	 * 
	 * @param path
	 *            Percorso del file png.
	 * @param dimension
	 *            dimensione dello SpriteSheet da creare.
	 * 
	 */
	public SpriteSheetImpl(final String path, final Dimension dimension) {
		this.dimension = new Dimension(dimension);
		pixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
		load(path);
	}

	/**
	 * Costruttore di SpriteSheetImpl estratto da un altro SpriteSheet. Tramite
	 * la posizione e la dimensione delle sprite, crea uno sheet che non è altro
	 * che un "vettore" delle sprite, che appunto così, avranno un'animazione.
	 * 
	 * @param sheet
	 *            SpriteSheet da cui creare il nuovo.
	 * @param position
	 *            posizione x,y di partenza nel selezionare il nuovo SpriteSheet
	 * @param dimension
	 *            dimensione ,cioè numero di elementi in lunghezze e larghezza,
	 *            del vettore di sprite animate.
	 * @param spriteDimension
	 *            dimensione in pixel dello sprite animato
	 */
	public SpriteSheetImpl(final SpriteSheet sheet, final Vector2<Integer> position, final Dimension dimension,
			final Dimension spriteDimension) {
		this.dimension = new Dimension((int) (dimension.getWidth() * spriteDimension.getWidth()),
				(int) (dimension.getHeight() * spriteDimension.getHeight()));
		pixels = new int[(int) this.dimension.getWidth() * (int) this.dimension.getHeight()];
		Vector2<Integer> v = new Vector2Impl<Integer>(0, 0);
		for (int y = 0; y < this.dimension.getHeight(); y++) {
			v.setY(position.getY() * (int) spriteDimension.getHeight() + y);
			for (int x = 0; x < this.dimension.getWidth(); x++) {
				v.setX(position.getX() * (int) spriteDimension.getWidth() + x);
				pixels[x + y * (int) this.dimension.getWidth()] = sheet.getPixels()[v.getX()
						+ v.getY() * (int) sheet.getDimension().getWidth()];
			}
		}

		int frame = 0;
		sprites = new SpriteImpl[(int) dimension.getWidth() * (int) dimension.getHeight()];
		for (int y = 0; y < dimension.getHeight(); y++) {
			for (int x = 0; x < dimension.getWidth(); x++) {
				int[] spritePixels = new int[(int) spriteDimension.getWidth() * (int) spriteDimension.getHeight()];
				for (int y1 = 0; y1 < spriteDimension.getHeight(); y1++) {
					for (int x1 = 0; x1 < spriteDimension.getWidth(); x1++) {
						spritePixels[x1 + y1
								* (int) spriteDimension.getWidth()] = pixels[(x1 + x * (int) spriteDimension.getWidth())
										+ (y1 + y * (int) spriteDimension.getHeight())
												* (int) this.dimension.getWidth()];
					}
				}
				SpriteImpl sprite = SpriteImpl.spriteFromPixels(spriteDimension, spritePixels);
				sprites[frame++] = sprite;
			}
		}
	}

	@Override
	public int[] getPixels() {
		return pixels;
	}

	private void load(final String path) {
		BufferedImage image;
		try {
			image = ImageIO.read(SpriteSheetImpl.class.getResource(path));
			image.getRGB(0, 0, image.getWidth(), image.getHeight(), pixels, 0, image.getWidth());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Sprite[] getSprites() {
		return sprites;
	}

	@Override
	public Dimension getDimension() {
		return new Dimension(dimension);
	}
=======
    private Dimension dimension;
    private int[] pixels;
    private SpriteImpl[] sprites;

    public static final SpriteSheetImpl TILESET = new SpriteSheetImpl("/spritesheets/tileset.png",
            new Dimension(128 , 160));
    public static final SpriteSheetImpl BLOODSET = new SpriteSheetImpl("/spritesheets/blood.png", new Dimension(600, 168));
    public static SpriteSheet BLOOD = new SpriteSheetImpl(BLOODSET, new Vector2Impl<Integer>(0,0),
            new Dimension(2, 1), new Dimension(300,168));
    public static final SpriteSheetImpl PROJECTILES = new SpriteSheetImpl("/spritesheets/projectiles.png",
            new Dimension(48, 48));

    public static SpriteSheet SUPERPROJECTILE = new SpriteSheetImpl(PROJECTILES, new Vector2Impl<Integer>(1, 0),
            new Dimension(2, 1), new Dimension(16, 16));
    public static SpriteSheet REDSUPERPROJECTILE = new SpriteSheetImpl(PROJECTILES, new Vector2Impl<Integer>(1, 1),
            new Dimension(2, 1), new Dimension(16, 16));

    public static SpriteSheetImpl PLAYER = new SpriteSheetImpl("/spritesheets/player.png", new Dimension(64, 224));
    public static SpriteSheetImpl PLAYER2 = new SpriteSheetImpl("/spritesheets/player2.png", new Dimension(64, 224));
    public static SpriteSheetImpl PLAYER3 = new SpriteSheetImpl("/spritesheets/player3.png", new Dimension(64, 224));

    // ENEMY
    public static SpriteSheetImpl ENEMY = new SpriteSheetImpl("/spritesheets/enemy.png", new Dimension(64, 112));
    public static SpriteSheetImpl ENEMY2 = new SpriteSheetImpl("/spritesheets/enemy2.png", new Dimension(64, 112));
    

    // SHEEP
    public static SpriteSheetImpl SHEEP = new SpriteSheetImpl("/spritesheets/sheep.png", new Dimension(64, 48));
   

    public static SpriteSheet HEARTBIT = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(6,2),
            new Dimension(2, 1), new Dimension(16, 10));
    // AMBIENTE
    public static SpriteSheet DOORSET = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 5), new Dimension(4, 1),
            new Dimension(16, 24));
    public static SpriteSheet CHESTSET = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 9), new Dimension(4, 1),
            new Dimension(16, 16));
    
    
    public static SpriteSheet WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 1), new Dimension(4, 1),
            new Dimension(8, 8));
    public static SpriteSheet TORCHFLAME = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(12, 0),
            new Dimension(1, 2), new Dimension(8, 8));
    public static SpriteSheet BLUETORCHFLAME = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(13, 0),
            new Dimension(1, 2), new Dimension(8, 8));

    public static SpriteSheet GRASS_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 3),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet SAND_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(4, 3),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet GRASS_SAND = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(8, 3),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet PATH_GRASS = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(2, 6),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet PATH_SAND = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(6, 6),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet PATH_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(10, 6),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet PATH_ROCK_GRASS = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 12),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet PATH_ROCK_SAND = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(4, 12),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet PATH_ROCK_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(8, 12),
            new Dimension(4, 3), new Dimension(8, 8));
    public static SpriteSheet BRIDGE = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(10, 9),
            new Dimension(4, 2), new Dimension(8, 8));
    public static SpriteSheet FLOOR = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(12, 12),
            new Dimension(4, 2), new Dimension(8, 8));

    public SpriteSheetImpl(final String path, final Dimension dimension) {
        this.dimension = new Dimension(dimension);
        pixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        load(path);
    }

    public SpriteSheetImpl(final SpriteSheet sheet, final Vector2<Integer> position, final Dimension dimension,
            final Dimension spriteDimension) {
        this.dimension = new Dimension((int) (dimension.getWidth() * spriteDimension.getWidth()),
                (int) (dimension.getHeight() * spriteDimension.getHeight()));
        pixels = new int[(int) this.dimension.getWidth() * (int) this.dimension.getHeight()];
        Vector2<Integer> v = new Vector2Impl<Integer>(0, 0);
        for (int y = 0; y < this.dimension.getHeight(); y++) {
            v.setY(position.getY() * (int) spriteDimension.getHeight() + y);
            for (int x = 0; x < this.dimension.getWidth(); x++) {
                v.setX(position.getX() * (int) spriteDimension.getWidth() + x);
                pixels[x + y * (int) this.dimension.getWidth()] = sheet.getPixels()[v.getX()
                        + v.getY() * (int) sheet.getDimension().getWidth()];
            }
        }

        int frame = 0;
        sprites = new SpriteImpl[(int) dimension.getWidth() * (int) dimension.getHeight()];
        for (int y = 0; y < dimension.getHeight(); y++) {
            for (int x = 0; x < dimension.getWidth(); x++) {
                int[] spritePixels = new int[(int) spriteDimension.getWidth() * (int) spriteDimension.getHeight()];
                for (int y1 = 0; y1 < spriteDimension.getHeight(); y1++) {
                    for (int x1 = 0; x1 < spriteDimension.getWidth(); x1++) {
                        spritePixels[x1 + y1
                                * (int) spriteDimension.getWidth()] = pixels[(x1 + x * (int) spriteDimension.getWidth())
                                        + (y1 + y * (int) spriteDimension.getHeight())
                                                * (int) this.dimension.getWidth()];
                    }
                }
                SpriteImpl sprite = SpriteImpl.spriteFromPixels(spriteDimension, spritePixels);
                sprites[frame++] = sprite;
            }
        }
    }

    public int[] getPixels() {
        return pixels;
    }

    private void load(final String path) {
        BufferedImage image;
        try {
            image = ImageIO.read(SpriteSheetImpl.class.getResource(path));
            image.getRGB(0, 0, image.getWidth(), image.getHeight(), pixels, 0, image.getWidth());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Sprite[] getSprites() {
        return sprites;
    }

    public Dimension getDimension() {
        return new Dimension(dimension);
    }
>>>>>>> a101ae39025744e19046475f3db0a49f6db42d46

}
