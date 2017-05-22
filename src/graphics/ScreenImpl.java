package graphics;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Random;

import entity.Player;
import entity.items.NormalChest;
import game.Game;
import level.Level;
import sound.SoundImpl;
import util.Color;
import util.Vector2;
import util.Vector2Impl;

/** Classe SpriteSheet. */

public final class ScreenImpl implements Screen {

    public int a;
    // FARSI DIRE LA PRUCCO LA LUMINOSITA' UFFICIALE
    // SISTEMARE MAGIC NUMBER

    private final Dimension dimension;
    private int[] pixels;
    private int[] originalPixels;
    private Vector2<Integer> offset = new Vector2Impl<Integer>(0, 0);
    private static final Screen SINGLETON = new ScreenImpl(Game.getGame().getDimension());
    private final int scale = 3;
    private final int xHud = 40;
    private final int yHud = 80;
    private final int yHud2 = 110;
    private final int xoffsetLevelUp = 70;
    private final int xoffsetGather = 30;
    private final int yoffsetPlayer = 40;
    private final int time60 = 60;
    private final int time80 = 80;
    private final int time120 = 120;
    private final int lumGameOver = 210;
    private static final String FONT_PATH = "res/font/myFont.ttf";
    private static final int FONT_SIZE = 25;
    private static final int FONT_SIZE2 = 60;
    private static final int FONT_SIZE3 = 15;
    private static final Font DEFAULT_FONT = new Font("Algerian", Font.BOLD, FONT_SIZE);
    private int oldTimeLevelUp;
    private int oldTimeGather;
    private int oldTimePotion;
    private int oldTime2;
    private int oldTime3;

    private int oldTimeThunder;
    private boolean thunder = false;
    private int timeThunderMax;
    private static final int FLASH_TIME = 25;

    private Font font;
    private Font font2;
    private Font font3;
    private boolean endGame = false;
    private boolean rain = false;
    private int lum;
    private final int timeRain = 200;
    private Random random = new Random();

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
        try {
            font = Font.createFont(Font.TRUETYPE_FONT, new FileInputStream(new File(FONT_PATH))).deriveFont(Font.BOLD,
                    FONT_SIZE);
            font2 = Font.createFont(Font.TRUETYPE_FONT, new FileInputStream(new File(FONT_PATH))).deriveFont(Font.BOLD,
                    FONT_SIZE2);
            font3 = Font.createFont(Font.TRUETYPE_FONT, new FileInputStream(new File(FONT_PATH))).deriveFont(Font.BOLD,
                    FONT_SIZE3);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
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
        Level level = Game.getGame().getLevel();
        Player player = level.getPlayer();

        if (player.isInjured()) {
            render(new Vector2Impl<Integer>(0, 0), SpriteImpl.BLOOD, 1.0, false, true);
        }

        if (rain) {
            // render(new Vector2Impl<Integer>(0, 0), SpriteImpl.RAIN, 0.0,
            // false, true);
            render(new Vector2Impl<Integer>(0, 0), SpriteImpl.RAIN1, 0.0, false, true);

            if (!thunder) {
                oldTimeThunder = level.getTime();
                lum = level.getLuminosity();
                // 120 è troppo spesso
                if (random.nextInt(100) == 1 && (level.getTime() - timeThunderMax) > time120) {
                    thunderStart();
                }
            }

            if (thunder) {
                if ((level.getTime() - oldTimeThunder) > FLASH_TIME) {
                    timeThunderMax = level.getTime();
                    if (level.getLuminosity() != lum) {
                        level.setLuminosity(lum);
                    }
                }
                if ((level.getTime() - oldTimeThunder) > time120) {
                    thunderStop();
                }
            }

        }

        if (!player.isWinGame()) {
            for (int i = 0; i < Math.ceil(health / Math.ceil(maxHealth / 10.0)); i++) {
                for (int y = 0; y < SpriteImpl.HEART.getDimension().getHeight(); y++) {
                    for (int x = 0; x < SpriteImpl.HEART.getDimension().getWidth(); x++) {
                        int col = SpriteImpl.HEART.getPixels()[x
                                + y * (int) SpriteImpl.HEART.getDimension().getWidth()];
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

        }
    }

    private void rainStart() {
        setRain(true);
        Game.getGame().getLevel().setLuminosity(100);
        SoundImpl.BACKGROUND.stop();
        if (SoundImpl.RAIN.isStopped()) {
            SoundImpl.RAIN.play(true);
        }
    }

    private void rainStop() {
        setRain(false);
        Game.getGame().getLevel().setLuminosity(60);
        SoundImpl.RAIN.stop();
        if (SoundImpl.BACKGROUND.isStopped()) {
            SoundImpl.BACKGROUND.play(true);
        }
    }

    private void thunderStart() {
        thunder = true;
        Game.getGame().getLevel().setLuminosity(0);
        SoundImpl.RAIN.stop();
        if (SoundImpl.THUNDER.isStopped()) {
            SoundImpl.THUNDER.play(false);
        }
    }

    private void thunderStop() {
        SoundImpl.THUNDER.stop();
        if (SoundImpl.RAIN.isStopped()) {
            SoundImpl.RAIN.play(true);
        }
        thunder = false;
    }

    @Override
    public void renderDraws(final Graphics g) {
        Level level = Game.getGame().getLevel();
        Player player = level.getPlayer();

        g.setColor(java.awt.Color.WHITE);
        try {
            g.setFont(font);
        } catch (Exception e) {
            g.setFont(DEFAULT_FONT);
            System.out.println(e);
        }

        // MAGARI METTERLA IN LEVEL
        if (level.getTime() > timeRain && level.getTime() < timeRain * 3 && !isRain()) {
            rainStart();
        }
        // Se level = CAVE anche
        if ((level.getTime() > timeRain * 10 && isRain())) {
            rainStop();
        }

        if (!(player.isGameOver()) && !(player.isWinGame())) {
            g.drawString("" + player.getAmmo()[0], xHud, yHud);
            g.drawString("" + player.getAmmo()[1], xHud, yHud2);
        }

        // ------------Animazione LevelUp
        if (!player.isLevelUpAnimation()) {
            oldTimeLevelUp = level.getTime();
        }
        if (player.isLevelUpAnimation()) {
            g.drawString("LEVEL UP!", level.getPlayerOffset().getX() - xoffsetLevelUp,
                    level.getPlayerOffset().getY() - yoffsetPlayer);
            if ((level.getTime() - oldTimeLevelUp) >= time60) {
                player.setLevelUpAnimation(false);
            }
        }

        // ------------Animazione gatherAmmo
        if (!player.isGatherAmmo()) {
            oldTimeGather = level.getTime();
        }
        if (player.isGatherAmmo()) {
            try {
                g.setFont(font3);
            } catch (Exception e) {
                g.setFont(DEFAULT_FONT);
                System.out.println(e);
            }
            g.drawString("+" + NormalChest.getNormalammo() + " +" + NormalChest.getSuperammo(),
                    level.getPlayerOffset().getX() - xoffsetGather, level.getPlayerOffset().getY() - yoffsetPlayer);
            if ((level.getTime() - oldTimeGather) >= time60) {
                player.setGatherAmmo(false);
            }
        }

        // ------------Animazione MaxPotion
        if (!player.isDrinkPotion()) {
            oldTimePotion = level.getTime();
        }
        if (player.isDrinkPotion()) {
            if (player.getHealth() == player.getMaxHealth()) {
                try {
                    g.setFont(font3);
                } catch (Exception e) {
                    g.setFont(DEFAULT_FONT);
                    System.out.println(e);
                }
                g.drawString("max", 290, 15);

            }
            if ((level.getTime() - oldTimePotion) >= time60) {
                player.setDrinkPotion(false);
            }
        }

        // Animazioni GameOver e WinGame
        if (!(player.isGameOver())) {
            oldTime2 = level.getTime();
        }

        if (!(player.isWinGame())) {
            oldTime3 = level.getTime();
        }

        if (player.isGameOver()) {
            drawGameOver(g);
            if ((level.getTime() - oldTime2) >= time80) {
                endGame = true;
            }
        }

        if (player.isWinGame()) {
            drawGameWin(g);
            if ((level.getTime() - oldTime3) >= time80) {
                endGame = true;
            }
        }
    }

    // Grafica per la fine gioco.
    private void drawGameOver(final Graphics g) {
        Level level = Game.getGame().getLevel();
        Player player = level.getPlayer();

        try {
            g.setFont(font2);
        } catch (Exception e) {
            g.setFont(DEFAULT_FONT);
            System.out.println(e);
        }
        level.setLuminosity(lumGameOver);
        g.drawString("GAME OVER", dimension.width / 2 + xoffsetLevelUp, dimension.height / 2 * scale);
        g.setFont(font);
        g.drawString("Punteggio: " + player.getExp(), dimension.width / 2 + xoffsetLevelUp,
                dimension.height / 2 * scale + yoffsetPlayer);
    }

    // Grafica per la vittoria gioco.
    private void drawGameWin(final Graphics g) {
        Level level = Game.getGame().getLevel();
        Player player = level.getPlayer();
        g.setColor(java.awt.Color.YELLOW);
        try {
            g.setFont(font2);
        } catch (Exception e) {
            g.setFont(DEFAULT_FONT);
            System.out.println(e);
        }

        level.setLuminosity(lumGameOver);
        g.drawString("YOU WIN!", dimension.width / 2 + xoffsetLevelUp, dimension.height / 2 * scale);
        g.setFont(font);
        g.drawString("Punteggio: " + player.getExp(), dimension.width / 2 + xoffsetLevelUp,
                dimension.height / 2 * scale + yoffsetPlayer);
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

    @Override
    public boolean isEndGame() {
        return endGame;
    }

    @Override
    public boolean isRain() {
        return rain;
    }

    @Override
    public void setRain(final boolean rain) {
        this.rain = rain;
    }

}