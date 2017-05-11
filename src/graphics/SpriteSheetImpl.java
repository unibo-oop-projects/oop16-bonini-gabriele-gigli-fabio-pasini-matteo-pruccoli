package graphics;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import util.Vector2;
import util.Vector2Impl;

public class SpriteSheetImpl implements SpriteSheet {

	private Vector2<Integer> dimension;
	private int[] pixels;
	private SpriteImpl[] sprites;

	public static final SpriteSheetImpl TILESET = new SpriteSheetImpl("/spritesheets/tileset.png", new Vector2Impl<Integer>(128, 128));
	public static final SpriteSheetImpl PROJECTILES = new SpriteSheetImpl("/spritesheets/projectiles.png", new Vector2Impl<Integer>(48, 48));
  
	public static SpriteSheet SUPERPROJECTILE = new SpriteSheetImpl(PROJECTILES, new Vector2Impl<Integer>(1,0), new Vector2Impl<Integer>(2,1), new Vector2Impl<Integer>(16,16));
	public static SpriteSheet SUPERPROJECTILE2 = new SpriteSheetImpl(PROJECTILES, new Vector2Impl<Integer>(1,1), new Vector2Impl<Integer>(2,1), new Vector2Impl<Integer>(16,16));

	public static SpriteSheetImpl PLAYER = new SpriteSheetImpl("/spritesheets/player.png", new Vector2Impl<Integer>(64, 224));
	//SKIN 2 public static SpriteSheetImpl PLAYER = new SpriteSheetImpl("/spritesheets/player2.png", new Vector2Impl<Integer>(64, 224));
	//SKIN 3 public static SpriteSheetImpl PLAYER = new SpriteSheetImpl("/spritesheets/player3.png", new Vector2Impl<Integer>(64, 224));
	
	public static SpriteSheet PLAYER_DOWN = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(0, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_UP = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(1, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_LEFT = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(2, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_RIGHT = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(3, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_SWIMMING_DOWN = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(0, 4), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_SWIMMING_UP = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_SWIMMING_LEFT = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(2, 4), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_SWIMMING_RIGHT = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(3, 4), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_ATTACK_DOWN = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(0, 8), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_ATTACK_UP = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(1, 8), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_ATTACK_LEFT = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(2, 8), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_ATTACK_RIGHT = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(3, 8), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_ATTACK_MOVING_DOWN = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(0, 11), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_ATTACK_MOVING_UP = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(1, 11), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_ATTACK_MOVING_LEFT = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(2, 11), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER_ATTACK_MOVING_RIGHT = new SpriteSheetImpl(PLAYER, new Vector2Impl<Integer>(3, 11), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	
	//SKIN 2
  public static SpriteSheetImpl PLAYER2 = new SpriteSheetImpl("/spritesheets/player2.png", new Vector2Impl<Integer>( 64, 224));
  public static SpriteSheet PLAYER2_DOWN = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(0, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
  public static SpriteSheet PLAYER2_UP = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(1, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
  public static SpriteSheet PLAYER2_LEFT = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(2, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
  public static SpriteSheet PLAYER2_RIGHT = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(3, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
  public static SpriteSheet PLAYER2_SWIMMING_DOWN = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(0, 4), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
  public static SpriteSheet PLAYER2_SWIMMING_UP = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
  public static SpriteSheet PLAYER2_SWIMMING_LEFT = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(2, 4), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
  public static SpriteSheet PLAYER2_SWIMMING_RIGHT = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(3, 4), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER2_ATTACK_DOWN = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(0, 8), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER2_ATTACK_UP = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(1, 8), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER2_ATTACK_LEFT = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(2, 8), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER2_ATTACK_RIGHT = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(3, 8), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER2_ATTACK_MOVING_DOWN = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(0, 11), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER2_ATTACK_MOVING_UP = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(1, 11), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER2_ATTACK_MOVING_LEFT = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(2, 11), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet PLAYER2_ATTACK_MOVING_RIGHT = new SpriteSheetImpl(PLAYER2, new Vector2Impl<Integer>(3, 11), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	
	//SKIN 3
	  public static SpriteSheetImpl PLAYER3 = new SpriteSheetImpl("/spritesheets/player3.png", new Vector2Impl<Integer>( 64, 224));

		
		
  //ENEMY
   public static SpriteSheetImpl ENEMY = new SpriteSheetImpl("/spritesheets/enemy.png",new Vector2Impl<Integer>( 64, 112));
   public static SpriteSheet ENEMY_DOWN = new SpriteSheetImpl(ENEMY, new Vector2Impl<Integer>(0, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
   public static SpriteSheet ENEMY_UP = new SpriteSheetImpl(ENEMY, new Vector2Impl<Integer>(1, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
   public static SpriteSheet ENEMY_LEFT = new SpriteSheetImpl(ENEMY, new Vector2Impl<Integer>(2, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
   public static SpriteSheet ENEMY_RIGHT = new SpriteSheetImpl(ENEMY, new Vector2Impl<Integer>(3, 0), new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet ENEMY_ATTACK_DOWN = new SpriteSheetImpl(ENEMY, new Vector2Impl<Integer>(0, 4), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet ENEMY_ATTACK_UP = new SpriteSheetImpl(ENEMY, new Vector2Impl<Integer>(1, 4), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet ENEMY_ATTACK_LEFT = new SpriteSheetImpl(ENEMY, new Vector2Impl<Integer>(2, 4), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	public static SpriteSheet ENEMY_ATTACK_RIGHT = new SpriteSheetImpl(ENEMY, new Vector2Impl<Integer>(3, 4), new Vector2Impl<Integer>(1, 3), new Vector2Impl<Integer>(16, 16));
	
	
   //AMBIENTE
	public static SpriteSheet WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 1), new Vector2Impl<Integer>(4, 1), new Vector2Impl<Integer>(8, 8));
	public static SpriteSheet TORCHFLAME = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(4, 1), new Vector2Impl<Integer>(1, 2), new Vector2Impl<Integer>(8, 8));
	public static SpriteSheet BLUETORCHFLAME = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 8), new Vector2Impl<Integer>(1, 2), new Vector2Impl<Integer>(8, 8));
	public static SpriteSheet GRASS_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(0, 3), new Vector2Impl<Integer>(4, 3), new Vector2Impl<Integer>(8, 8));
	public static SpriteSheet SAND_WATER = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(4, 3), new Vector2Impl<Integer>(4, 3), new Vector2Impl<Integer>(8, 8));
	public static SpriteSheet GRASS_SAND = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(8, 3), new Vector2Impl<Integer>(4, 3), new Vector2Impl<Integer>(8, 8));
	public static SpriteSheet GRASS_GRASS_MOUNTAIN = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(3, 6), new Vector2Impl<Integer>(4, 3), new Vector2Impl<Integer>(8, 8));
	public static SpriteSheet GRASS_SAND_MOUNTAIN = new SpriteSheetImpl(TILESET, new Vector2Impl<Integer>(7, 7), new Vector2Impl<Integer>(4, 3), new Vector2Impl<Integer>(8, 8));


	public SpriteSheetImpl(final String path, final Vector2<Integer> dimension) {
		this.dimension = new Vector2Impl<>(dimension);
		pixels = new int[dimension.getX() * dimension.getY()];
		load(path);
	}

	public SpriteSheetImpl(final SpriteSheetImpl sheet, final Vector2<Integer> position, final Vector2<Integer> dimension, final Vector2<Integer> spriteDimension) {
		this.dimension = new Vector2Impl<>(dimension.getX() * spriteDimension.getX(), dimension.getY() * spriteDimension.getY());
		pixels = new int[this.dimension.getX() * this.dimension.getY()];
		Vector2<Integer> v = new Vector2Impl<Integer>(0, 0);
		for (int y = 0; y < this.dimension.getY(); y++) {
			v.setY(position.getY() * spriteDimension.getY() + y);
			for (int x = 0; x < this.dimension.getX(); x++) {
				v.setX(position.getX() * spriteDimension.getX() + x);
				pixels[x + y * this.dimension.getX()] = sheet.pixels[v.getX() + v.getY() * sheet.getDimension().getX()];
			}
		}

		int frame = 0;
		sprites = new SpriteImpl[dimension.getX() * dimension.getY()];
		for (int y = 0; y < dimension.getY(); y++) {
			for (int x = 0; x < dimension.getX(); x++) {
				int[] spritePixels = new int[spriteDimension.getX() * spriteDimension.getY()];
				for (int y1 = 0; y1 < spriteDimension.getY(); y1++) {
					for (int x1 = 0; x1 < spriteDimension.getX(); x1++) {
						spritePixels[x1 + y1 * spriteDimension.getX()] = pixels[(x1 + x * spriteDimension.getX()) + (y1 + y * spriteDimension.getY()) * this.dimension.getX()];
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

	public SpriteImpl[] getSprites() {
		return sprites;
	}

	public Vector2<Integer> getDimension() {
		return new Vector2Impl<Integer>(dimension);
	}

}
