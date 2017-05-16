package graphics;

import java.awt.Dimension;

import game.Game;
import level.LevelImpl;
import util.Color;
import util.Vector2;
import util.Vector2Impl;

public class ScreenImpl implements Screen {

    private final Dimension dimension;
    private int[] pixels;
    private int[] originalPixels;
    private Vector2<Integer> offset = new Vector2Impl<Integer>(0, 0);
    private static final Screen SINGLETON = new ScreenImpl(Game.GAME.getDimension());

    private static final int BACKCOLOR = 0xFFFF00FF;
    private static final int WHITECOLOR = 0xFFFFFF;

    private ScreenImpl(final Dimension dimension) {
        this.dimension = dimension;
        pixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        originalPixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
    }

    public static Screen getScreen() {
        return SINGLETON;
    }

    // Render dell'immagine , con intensità e colore bianco(colpito) in caso di
    // danneggiamento Mob
    public void render(final Vector2<Integer> position, final Sprite sprite, final double intensity,
            final boolean damaged,final boolean fixed) {
        Vector2<Integer> pos = new Vector2Impl<>(position);
        if(!fixed){
            pos.set(position.getX() - offset.getX(), position.getY() - offset.getY());
        }
        Vector2<Integer> p = new Vector2Impl<>(0, 0);
        for (int y = 0; y < sprite.getDimension().getHeight(); y++) {
            p.setY(y + pos.getY());
            for (int x = 0; x < sprite.getDimension().getWidth(); x++) {
                p.setX(x + pos.getX());
                if (p.getX() < -sprite.getDimension().getWidth() || p.getX() >= dimension.getWidth() || p.getY() < 0
                        || p.getY() >= dimension.getHeight()) {
                    break;
                }
                if (p.getX() < 0) {
                    p.setX(0);
                }
                if (p.getY() < 0) {
                    p.setY(0);
                }
                int col = sprite.getPixels()[x + y * (int) sprite.getDimension().getWidth()];
                if (col != BACKCOLOR) {
                    originalPixels[p.getX() + p.getY() * (int) dimension.getWidth()] = col;
                    if (!damaged) {
                        col = Color.alphaBlending(col, LevelImpl.getBrightness(), intensity);
                    } else {
                        col = WHITECOLOR;
                    }
                    pixels[p.getX() + p.getY() * (int) dimension.getWidth()] = col;
                }
            }
        }
    }

    // Render dell'Hud(heads-up display), cioè dell'Health(vita player)
    public void renderHud(final int health, final int maxHealth) {
        for (int i = 0; i < Math.ceil(health / Math.ceil(maxHealth / 10.0)); i++) {
            for (int y = 0; y < SpriteImpl.HEART.getDimension().getHeight(); y++) {
                for (int x = 0; x < SpriteImpl.HEART.getDimension().getWidth(); x++) {
                    int col = SpriteImpl.HEART.getPixels()[x + y * (int) SpriteImpl.HEART.getDimension().getWidth()];
                    if (col != BACKCOLOR)
                        pixels[x + y * (int) dimension.getWidth()
                                + ((int) dimension.getWidth() * 5 + 5 + (10 * i))] = col;
                }
            }
        }
    }

    public void renderFont(final Vector2<Integer> position, final Sprite character, final int color) {
        Vector2<Integer> p = new Vector2Impl<>(0, 0);
        for (int y = 0; y < character.getDimension().getHeight(); y++) {
            p.setY(y + position.getY());
            for (int x = 0; x < character.getDimension().getWidth(); x++) {
                p.setX(x + position.getX());
                if (p.getX() < 0 || p.getX() >= dimension.getWidth() || p.getY() < 0
                        || p.getY() >= dimension.getHeight()) {
                    break;
                }
                int col = character.getPixels()[x + y * (int) character.getDimension().getWidth()];
                if (col != BACKCOLOR)
                    pixels[p.getX() + p.getY() * (int) dimension.getWidth()] = color;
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

    public void setPixels(final int i, final int color) {
        pixels[i] = color;
    }

    public Dimension getDimension() {
        return new Dimension(dimension);
    }

}