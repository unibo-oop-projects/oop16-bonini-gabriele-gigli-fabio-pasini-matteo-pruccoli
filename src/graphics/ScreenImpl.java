package graphics;

import java.awt.Dimension;

import entity.Player;
import game.Game;
import util.Color;
import util.Vector2;
import util.Vector2Impl;

/** Classe SpriteSheet. */
public final class ScreenImpl implements Screen {

    private final Dimension dimension;
    private int[] pixels;
    private int[] originalPixels;
    private Vector2<Integer> offset = new Vector2Impl<Integer>(0, 0);
    private static final Screen SINGLETON = new ScreenImpl(Game.getGame().getDimension());

    private static final int BACKCOLOR = 0xFFFF00FF;
    private static final int WHITECOLOR = 0xFFFFFF;
    private final int cost5 = 5;
    private final int cost10 = 10;
    private static final Vector2<Integer> POS_KEY = new Vector2Impl<Integer>(4, 40);
    private static final Vector2<Integer> POS_PROJ = new Vector2Impl<Integer>(5, 19);
    private static final Vector2<Integer> POS_SUPPROJ = new Vector2Impl<Integer>(5, 29);

    private ScreenImpl(final Dimension dimension) {
        this.dimension = dimension;
        pixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        originalPixels = new int[(int) (dimension.getWidth() * dimension.getHeight())];
    }

    /**
     * Ritorna lo screen del gioco singleton. Serve per accervi.
     * 
     * @return screen Singleton.
     */
    public static Screen getScreen() {
        return SINGLETON;
    }

    @Override
    public void render(final Vector2<Integer> position, final Sprite sprite, final double intensity,
            final boolean damaged, final boolean fixed) {
        Vector2<Integer> pos = new Vector2Impl<>(position);
        if (!fixed) {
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
                        col = Color.alphaBlending(col, Game.getGame().getLevel().getBrightness(), intensity);
                    } else {
                        col = WHITECOLOR;
                    }
                    pixels[p.getX() + p.getY() * (int) dimension.getWidth()] = col;
                }
            }
        }
    }

    @Override
    public void renderHud(final int health, final int maxHealth) {
        Player player = Game.getGame().getLevel().getPlayer();

        for (int i = 0; i < Math.ceil(health / Math.ceil(maxHealth / 10.0)); i++) {
            for (int y = 0; y < SpriteImpl.HEART.getDimension().getHeight(); y++) {
                for (int x = 0; x < SpriteImpl.HEART.getDimension().getWidth(); x++) {
                    int col = SpriteImpl.HEART.getPixels()[x + y * (int) SpriteImpl.HEART.getDimension().getWidth()];
                    if (col != BACKCOLOR) {
                        pixels[x + y * (int) dimension.getWidth()
                                + ((int) dimension.getWidth() * cost5 + cost5 + (cost10 * i))] = col;
                    }

                }
            }
        }
        // Render Hud della chiave se raccolta
        if (player.getGotKey()) {
            render(POS_KEY, SpriteImpl.KEY, 1.0, false, true);
        }

        // Render Hud dei proiettili, con controllo con skin 1 o skin 2
        render(POS_PROJ, SpriteImpl.PROJECTILE_HUD, 1.0, false, true);

        if (player.getSkin() == 0 || player.getSkin() == 2) {
            render(POS_SUPPROJ, SpriteImpl.SUPERPROJECTILE_HUD, 1.0, false, true);
        } else if (player.getSkin() == 1) {
            render(POS_SUPPROJ, SpriteImpl.REDSUPERPROJECTILE_HUD, 1.0, false, true);

        }

        if (player.isInjured()) {
            render(new Vector2Impl<Integer>(0, 0), SpriteImpl.BLOOD, 1.0, false, true);
        }

    }

    @Override
    public void setOffset(final Vector2<Integer> offset) {
        this.offset.set(offset);
    }

    @Override
    public int[] getPixels() {
        return pixels;
    }

    @Override
    public int[] getOriginalPixels() {
        return originalPixels;
    }

    @Override
    public void setPixels(final int i, final int color) {
        pixels[i] = color;
    }

    @Override
    public Dimension getDimension() {
        return new Dimension(dimension);
    }

}