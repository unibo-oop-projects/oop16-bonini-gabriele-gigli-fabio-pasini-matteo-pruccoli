package graphics;

import util.Vector2;
import util.Vector2Impl;

public class SpriteImpl implements Sprite {

	private final Vector2<Integer> dimension;
	private int[] pixels;
	protected SpriteSheet sheet;
	
  private final static Vector2<Integer> dim8 = new Vector2Impl<>(8,8);
  private final static Vector2<Integer> dim16 = new Vector2Impl<>(16,16); //chiedere a prucco se conviene o no
  private final static Vector2<Integer> particleDim = new Vector2Impl<>(2,2); 
  private static final int VOIDCOLOR = 0x000000;
  private static final int REDSUPERPARTCOLOR = 0xFF7F27;
  private static final int SUPERPARTCOLOR = 0x3F9EFF;
  private static final int PARTCOLOR = 0x7F7F7F;
 
	public static final Sprite VOID = SpriteImpl.spriteFromColor(dim8, VOIDCOLOR);
	public static final Sprite GRASS1 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(1, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(2, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS4 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(3, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS_WATER_SPRITES[] = SpriteSheetImpl.GRASS_WATER.getSprites();
	public static final Sprite GRASS_SAND_SPRITES[] = SpriteSheetImpl.GRASS_SAND.getSprites();

	public static final Sprite SAND1 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(6, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(7, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND4 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 6), SpriteSheetImpl.TILESET);
	public static final Sprite SAND_WATER_SPRITES[] = SpriteSheetImpl.SAND_WATER.getSprites();

	public static final Sprite GRASS_GRASS_MOUNTAIN_SPRITES[] = SpriteSheetImpl.GRASS_GRASS_MOUNTAIN.getSprites();
	public static final Sprite GRASS_SAND_MOUNTAIN_SPRITES[] = SpriteSheetImpl.GRASS_SAND_MOUNTAIN.getSprites();
	
	//AMBIENTALI
	public static final Sprite WALL = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 7), SpriteSheetImpl.TILESET);
	public static final Sprite ROCK = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(4, 0), SpriteSheetImpl.TILESET);
  	public static final Sprite FLOWER = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 0), SpriteSheetImpl.TILESET);
  	public static final Sprite FLOWER2 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(1, 6), SpriteSheetImpl.TILESET);
  	public static final Sprite FLOWER3 = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(2, 6), SpriteSheetImpl.TILESET);
  
  	public static final Sprite TREETRUNK = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(0, 2), SpriteSheetImpl.TILESET);
	public static final Sprite TREETOP = SpriteImpl.spriteFromSpriteSheet(dim16, new Vector2Impl<Integer>(3, 0), SpriteSheetImpl.TILESET);
	public static final Sprite TREETOP2 = SpriteImpl.spriteFromSpriteSheet(dim16, new Vector2Impl<Integer>(4,0), SpriteSheetImpl.TILESET);
  
	//TORCH
	public static final Sprite TORCH = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(1, 2), SpriteSheetImpl.TILESET);
	public static final AnimatedSprite TORCHFLAME = new AnimatedSprite(dim8, 2, 15, SpriteSheetImpl.TORCHFLAME);
	public static final AnimatedSprite BLUETORCHFLAME = new AnimatedSprite(dim8, 2, 15, SpriteSheetImpl.BLUETORCHFLAME);

	
	//PROJECTILE
	public static final AnimatedSprite SUPERPROJECTILE = new AnimatedSprite(dim16, 2, 15, SpriteSheetImpl.SUPERPROJECTILE);
	public static final AnimatedSprite SUPERPROJECTILE2 = new AnimatedSprite(dim16, 2, 15, SpriteSheetImpl.SUPERPROJECTILE2);
	public static final Sprite PROJECTILE =  SpriteImpl.spriteFromSpriteSheet(dim16, new Vector2Impl<Integer>(0, 0), SpriteSheetImpl.PROJECTILES);
	public static final Sprite SUPERPARTICLE = SpriteImpl.spriteFromColor(particleDim, SUPERPARTCOLOR);
	public static final Sprite SUPERPARTICLE2 = SpriteImpl.spriteFromColor(particleDim, REDSUPERPARTCOLOR);
	public static final Sprite PARTICLE = SpriteImpl.spriteFromColor(particleDim, PARTCOLOR);
	
	//ITEMS
	public static final Sprite HELM = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(16, 8), new Vector2Impl<Integer>(5,0), SpriteSheetImpl.TILESET);

	public static final Sprite HEART = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(9, 8), new Vector2Impl<Integer>(2, 2), SpriteSheetImpl.TILESET);
	public static final Sprite POTION = SpriteImpl.spriteFromSpriteSheet(dim8, new Vector2Impl<Integer>(5, 1), SpriteSheetImpl.TILESET);

	//WATER ANIMATION
  public static final AnimatedSprite WATER_ANIMATION = new AnimatedSprite(dim8, 4, 50, SpriteSheetImpl.WATER);
  
  
  
	public SpriteImpl(final Vector2<Integer> dimension) {
		this.dimension = new Vector2Impl<>(dimension);
	}

	public static Sprite spriteFromSpriteSheet(final Vector2<Integer> dimension, final Vector2<Integer> position, final SpriteSheet sheet) {
		SpriteImpl s = new SpriteImpl(dimension);
		s.pixels = new int[dimension.getX() * dimension.getY()];
		s.sheet = sheet;
		s.loadFromSheet(new Vector2Impl<Integer>(position.getX() * dimension.getX(), position.getY() * dimension.getY()));
		return s;
	}

	public static Sprite spriteFromColor(final Vector2<Integer> dimension, final int color) {
		SpriteImpl s = new SpriteImpl(dimension);
		s.pixels = new int[dimension.getX() * dimension.getY()];
		for (int i = 0; i < dimension.getX() * dimension.getY(); i++) {
			s.pixels[i] = color;
		}
		return s;
	}

	public static SpriteImpl spriteFromPixels(final Vector2<Integer> dimension, final int[] pixels) {
		SpriteImpl s = new SpriteImpl(dimension);
		s.pixels = pixels.clone();
		return s;
	}

	public static Sprite spriteFromSprite(final Vector2<Integer> dimension, final Vector2<Integer> position, final SpriteImpl sprite) {
		SpriteImpl s = new SpriteImpl(dimension);
		s.pixels = new int[dimension.getX() * dimension.getY()];
		s.loadFromSprite(new Vector2Impl<Integer>(position.getX() * dimension.getX(), position.getY() * dimension.getY()), sprite);
		return s;
	}

	private void loadFromSheet(final Vector2<Integer> position) {
		for (int y = 0; y < dimension.getY(); y++) {
			for (int x = 0; x < dimension.getX(); x++) {
				pixels[x + y * dimension.getX()] = sheet.getPixels()[(x + position.getX()) + (y + position.getY()) * sheet.getDimension().getX()];
			}
		}
	}

	private void loadFromSprite(final Vector2<Integer> position, final SpriteImpl sprite) {
		for (int y = 0; y < dimension.getY(); y++) {
			for (int x = 0; x < dimension.getX(); x++) {
				pixels[x + y * dimension.getX()] = sprite.pixels[(x + position.getX()) + (y + position.getY()) * dimension.getX()];
			}
		}
	}

	public int[] getPixels() {
		return pixels;
	}

	public void setPixels(int[] pixels) {
		this.pixels = pixels;
	}

	public Vector2<Integer> getDimension() {
		return new Vector2Impl<Integer>(dimension);
	}
}
