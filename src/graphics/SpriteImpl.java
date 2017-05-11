package graphics;

import util.Vector2;
import util.Vector2Impl;

public class SpriteImpl implements Sprite {

	private final Vector2<Integer> dimension;
	private int[] pixels;
	protected SpriteSheet sheet;

  private static final int VOIDCOLOR = 0x000000;
  //private static final int DIMENS = 8; // Dimesione standard di 8pixel
  //private static final int PART_DIMENSION = 2;    //SAREBBE MEGLIO FARLE VECTOR(2,2)
  //private static final int PROJ_DIMENSION = 16;
  private static final int REDSUPERPARTCOLOR = 0xFF7F27;
  private static final int SUPERPARTCOLOR = 0x3F9EFF;
  private static final int PARTCOLOR = 0x7F7F7F;
 
	public static final Sprite VOID = SpriteImpl.spriteFromColor(new Vector2Impl<Integer>(8, 8), VOIDCOLOR);
	public static final Sprite GRASS1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS2 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS3 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS4 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERN = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERS = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 5), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERNE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERNW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 5), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 5), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERNE1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERNW1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSE1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSW1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSPRITES[] = { GRASSWATERN, GRASSWATERE, GRASSWATERS, GRASSWATERW, GRASSWATERNE, GRASSWATERNW, GRASSWATERSE, GRASSWATERSW, GRASSWATERNE1, GRASSWATERNW1, GRASSWATERSE1, GRASSWATERSW1 };

	public static final Sprite GRASSSANDN = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 6), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDS = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDNE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 6), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDNW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 6), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDNE1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDNW1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSE1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSW1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSPRITES[] = { GRASSSANDN, GRASSSANDE, GRASSSANDS, GRASSSANDW, GRASSSANDNE, GRASSSANDNW, GRASSSANDSE, GRASSSANDSW, GRASSSANDNE1, GRASSSANDNW1, GRASSSANDSE1, GRASSSANDSW1 };

	public static final Sprite SAND1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND2 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND3 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND4 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 6), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERN = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 3), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 4), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERS = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 4), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERNE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 3), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERNW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 3), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERNE1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 6), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERNW1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 6), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSE1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSW1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSPRITES[] = { SANDWATERN, SANDWATERE, SANDWATERS, SANDWATERW, SANDWATERNE, SANDWATERNW, SANDWATERSE, SANDWATERSW, SANDWATERNE1, SANDWATERNW1, SANDWATERSE1, SANDWATERSW1 };

	public static final Sprite GRASSMOUNTAINN = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(9, 2), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(10, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINS = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(9, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(8, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINNE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(10, 2), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINNW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(8, 2), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINSE = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(10, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINSW = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(8, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINNE1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINNW1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINSE1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINSW1 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSMOUNTAINSPRITES[] = { GRASSMOUNTAINN, GRASSMOUNTAINE, GRASSMOUNTAINS, GRASSMOUNTAINW, GRASSMOUNTAINNE, GRASSMOUNTAINNW, GRASSMOUNTAINSE, GRASSMOUNTAINSW, GRASSMOUNTAINNE1, GRASSMOUNTAINNW1, GRASSMOUNTAINSE1, GRASSMOUNTAINSW1 };

	
	
	//AMBIENTALI
	public static final Sprite WALL = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 7), SpriteSheetImpl.TILESET);
	public static final Sprite ROCK = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 0), SpriteSheetImpl.TILESET);
  	public static final Sprite FLOWER = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 0), SpriteSheetImpl.TILESET);
  	public static final Sprite FLOWER2 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 6), SpriteSheetImpl.TILESET);
  	public static final Sprite FLOWER3 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 6), SpriteSheetImpl.TILESET);
  
  	public static final Sprite TREETRUNK = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 2), SpriteSheetImpl.TILESET);
	public static final Sprite TREETOP = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(16, 16), new Vector2Impl<Integer>(3, 0), SpriteSheetImpl.TILESET);
	public static final Sprite TREETOP2 = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(16, 16), new Vector2Impl<Integer>(4,0), SpriteSheetImpl.TILESET);
  
	//TORCH
	public static final Sprite TORCH = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 2), SpriteSheetImpl.TILESET);
	public static final AnimatedSprite TORCHFLAME = new AnimatedSprite(new Vector2Impl<Integer>(8, 8), 2, 15, SpriteSheetImpl.TORCHFLAME);
	public static final AnimatedSprite BLUETORCHFLAME = new AnimatedSprite(new Vector2Impl<Integer>(8, 8), 2, 15, SpriteSheetImpl.BLUETORCHFLAME);

	
	//PROJECTILE
	public static final AnimatedSprite SUPERPROJECTILE = new AnimatedSprite(new Vector2Impl<Integer>(16,16), 2, 15, SpriteSheetImpl.SUPERPROJECTILE);
	public static final AnimatedSprite SUPERPROJECTILE2 = new AnimatedSprite(new Vector2Impl<Integer>(16,16), 2, 15, SpriteSheetImpl.SUPERPROJECTILE2);
	public static final Sprite PROJECTILE =  SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(16,16), new Vector2Impl<Integer>(0, 0), SpriteSheetImpl.PROJECTILES);
	public static final Sprite SUPERPARTICLE = SpriteImpl.spriteFromColor(new Vector2Impl<Integer>(2, 2), SUPERPARTCOLOR);
	public static final Sprite SUPERPARTICLE2 = SpriteImpl.spriteFromColor(new Vector2Impl<Integer>(2, 2), REDSUPERPARTCOLOR);
	public static final Sprite PARTICLE = SpriteImpl.spriteFromColor(new Vector2Impl<Integer>(2, 2), PARTCOLOR);
	
	//ITEMS
	public static final Sprite HELM = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(16, 8), new Vector2Impl<Integer>(5,0), SpriteSheetImpl.TILESET);

	public static final Sprite HEART = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(9, 8), new Vector2Impl<Integer>(2, 2), SpriteSheetImpl.TILESET);
	public static final Sprite POTION = SpriteImpl.spriteFromSpriteSheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 1), SpriteSheetImpl.TILESET);

	//WATER ANIMATION
  public static final AnimatedSprite WATER_ANIMATION = new AnimatedSprite(new Vector2Impl<Integer>(8, 8), 4, 50, SpriteSheetImpl.WATER);
  
  
  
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
