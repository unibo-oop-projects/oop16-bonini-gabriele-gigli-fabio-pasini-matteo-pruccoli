package graphics;

import util.Vector2;
import util.Vector2Impl;

public class SpriteImpl implements Sprite {

	private final Vector2<Integer> dimension;
	private int[] pixels;
	protected Spritesheet sheet;

	public static final Sprite VOID = SpriteImpl.spriteFromColor(new Vector2Impl<Integer>(8, 8), 0x000000);
	public static final Sprite GRASS1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS2 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS3 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASS4 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 0), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERN = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERS = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 5), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERNE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERNW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(2, 5), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 5), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERNE1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERNW1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 4), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSE1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSW1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 3), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSWATERSPRITES[] = { GRASSWATERN, GRASSWATERE, GRASSWATERS, GRASSWATERW, GRASSWATERNE, GRASSWATERNW, GRASSWATERSE, GRASSWATERSW, GRASSWATERNE1, GRASSWATERNW1, GRASSWATERSE1, GRASSWATERSW1 };

	public static final Sprite GRASSSANDN = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 6), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDS = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDNE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 6), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDNW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 6), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDNE1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDNW1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 8), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSE1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSW1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 7), SpriteSheetImpl.TILESET);
	public static final Sprite GRASSSANDSPRITES[] = { GRASSSANDN, GRASSSANDE, GRASSSANDS, GRASSSANDW, GRASSSANDNE, GRASSSANDNW, GRASSSANDSE, GRASSSANDSW, GRASSSANDNE1, GRASSSANDNW1, GRASSSANDSE1, GRASSSANDSW1 };

	public static final Sprite SAND1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND2 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND3 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 2), SpriteSheetImpl.TILESET);
	public static final Sprite SAND4 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 6), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERN = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 3), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 4), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERS = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(6, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 4), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERNE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 3), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERNW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 3), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSE = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(7, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSW = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERNE1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 6), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERNW1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 6), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSE1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(3, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSW1 = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 5), SpriteSheetImpl.TILESET);
	public static final Sprite SANDWATERSPRITES[] = { SANDWATERN, SANDWATERE, SANDWATERS, SANDWATERW, SANDWATERNE, SANDWATERNW, SANDWATERSE, SANDWATERSW, SANDWATERNE1, SANDWATERNW1, SANDWATERSE1, SANDWATERSW1 };

	public static final Sprite TREETRUNK = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(0, 2), SpriteSheetImpl.TILESET);
	public static final Sprite TREETOP = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(16, 16), new Vector2Impl<Integer>(3, 0), SpriteSheetImpl.TILESET);
	public static final Sprite ROCK = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(4, 0), SpriteSheetImpl.TILESET);
	public static final Sprite FLOWER = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 0), SpriteSheetImpl.TILESET);
	public static final Sprite TORCH = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(1, 2), SpriteSheetImpl.TILESET);
	public static final AnimatedSprite TORCHFLAME = new AnimatedSprite(new Vector2Impl<Integer>(8, 8), 2, 15, SpriteSheetImpl.TORCHFLAME);
	public static final AnimatedSprite WATER_ANIMATION = new AnimatedSprite(new Vector2Impl<Integer>(8, 8), 4, 50, SpriteSheetImpl.WATER);
	public static final Sprite PROJECTILE = SpriteImpl.spriteFromColor(new Vector2Impl<Integer>(4, 4), 0x000000);
	public static final Sprite PARTICLE = SpriteImpl.spriteFromColor(new Vector2Impl<Integer>(2, 2), 0x7F7F7F);
	public static final Sprite HEART = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(9, 8), new Vector2Impl<Integer>(2, 2), SpriteSheetImpl.TILESET);
	public static final Sprite LOGO = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(135, 25), new Vector2Impl<Integer>(0, 0), SpriteSheetImpl.LOGO);
	public static final Sprite POTION = SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(5, 1), SpriteSheetImpl.TILESET);

	public SpriteImpl(final Vector2<Integer> dimension) {
		this.dimension = new Vector2Impl<>(dimension);
	}

	public static Sprite spriteFromSpritesheet(final Vector2<Integer> dimension, final Vector2<Integer> position, final Spritesheet sheet) {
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

	public static SpriteImpl SpriteFromPixels(final Vector2<Integer> dimension, final int[] pixels) {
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
