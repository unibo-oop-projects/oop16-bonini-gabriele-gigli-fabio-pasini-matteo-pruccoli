package graphics;

import game.Game;
import level.LevelImpl;
import util.Color;
import util.Vector2;
import util.Vector2Impl;

public class ScreenImpl implements Screen {

	private final Vector2<Integer> dimension;
	private int[] pixels;
	private int[] originalPixels;
	private Vector2<Integer> offset = new Vector2Impl<Integer>(0,0);
	private static final Screen SINGLETON = new ScreenImpl(Game.getDimension());
	
   private static final int BACKCOLOR = 0xFFFF00FF;
    private static final int WHITECOLOR = 0xFFFFFF;

<<<<<<< HEAD
  private ScreenImpl(final Vector2<Integer> dimension) {
		this.dimension = dimension;
		pixels = new int[dimension.getX() * dimension.getY()];
		originalPixels = new int[dimension.getX() * dimension.getY()];
	}
=======
	
	private ScreenImpl(final Vector2<Integer> dimension) {
		this.dimension = dimension;
		pixels = new int[dimension.getX() * dimension.getY()];
		originalPixels = new int[dimension.getX() * dimension.getY()];
	}
>>>>>>> featurebonini

	public static Screen getScreen() {
		return SINGLETON;
	}
	
// Render dell'immagine , con intensità e colore bianco(colpito) in caso di
    // danneggiamento Mob
	public void render(final Vector2<Integer> position,final Sprite sprite,final double intensity,final boolean damaged) {
		Vector2<Integer> pos = new Vector2Impl<>(position);
		pos.set(position.getX()-offset.getX(),position.getY()-offset.getY());
		Vector2<Integer>p=new Vector2Impl<>(0,0);
		for (int y = 0; y < sprite.getDimension().getY(); y++) {
			p.setY(y+pos.getY());
			for (int x = 0; x < sprite.getDimension().getX(); x++) {
				p.setX(x+pos.getX());
				if (p.getX() < -sprite.getDimension().getX() || p.getX() >= dimension.getX() || p.getY() < 0 || p.getY() >= dimension.getY()) {
					break;
				}
				if (p.getX() < 0) {
					p.setX(0);
				}
				if (p.getY() < 0) {
					p.setY(0);
				}
				int col = sprite.getPixels()[x + y * sprite.getDimension().getX()];
				if (col != BACKCOLOR) {
					originalPixels[p.getX() + p.getY() * dimension.getX()] = col;
					if (!damaged) {
						col = Color.alphaBlending(col, LevelImpl.brightness, intensity);
					} else {
						col = WHITECOLOR;
					}
					pixels[p.getX() + p.getY() * dimension.getX()] = col;
				}
			}
		}
	}
	
 // Render dell'Hud(heads-up display), cioè dell'Health(vita player)
	public void renderHud(final int health,final int maxHealth) {
		for (int i = 0; i < Math.ceil(health / Math.ceil(maxHealth / 10.0)); i++) {
			for (int y = 0; y < SpriteImpl.HEART.getDimension().getY(); y++) {
				for (int x = 0; x < SpriteImpl.HEART.getDimension().getX(); x++) {
					int col = SpriteImpl.HEART.getPixels()[x + y * SpriteImpl.HEART.getDimension().getX()];
					if (col != BACKCOLOR)
						pixels[x + y * dimension.getX() + (dimension.getX() * 5 + 5 + (10 * i))] = col;
				}
			}
		}
	}

	public void renderFont(final Vector2<Integer> position,final Sprite character,final int color) {
		Vector2<Integer>p=new Vector2Impl<>(0,0);
		for (int y = 0; y < character.getDimension().getY(); y++) {
			p.setY(y+position.getY());
			for (int x = 0; x < character.getDimension().getX(); x++) {
				p.setX(x+position.getX());
				if (p.getX() < 0 || p.getX() >= dimension.getX() || p.getY() < 0 || p.getY() >= dimension.getY()) {
					break;
				}
				int col = character.getPixels()[x + y * character.getDimension().getX()];
				if (col != BACKCOLOR)
					pixels[p.getX() + p.getY() * dimension.getX()] = color;
			}
		}
	}

	public void setOffset(final Vector2<Integer> offset) {
		this.offset.set(offset);
	}

	public int[] getPixels() {
		return pixels;
	}

	public int[] getOriginalPixels() {
		return originalPixels;
	}

	public void setPixels(final int i,final int color) {
		pixels[i] = color;
	}
	
	public Vector2<Integer> getDimension(){
		return new Vector2Impl<Integer>(dimension);
	}

}