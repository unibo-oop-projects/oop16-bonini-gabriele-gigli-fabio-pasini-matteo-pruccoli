package game;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JPanel;

import cursor.MyCursor;
import editor.Editor;
import editor.EditorImpl;
import entity.Player;
import graphics.ScreenImpl;
import input.keyBoardInput.KeyBoardInputImpl;
import input.mouseInput.MouseInputImpl;
import level.Level;
import level.LevelImpl;
import menu.menu.MenuBuilderImpl;
import menu.menu.MenuImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Creazione oggetto statico game e game loop.
 */
public final class Game extends Canvas implements Runnable {

    private static final long serialVersionUID = 1L;
    public static int WIDTH = 300;
    public static int HEIGHT = WIDTH * 9 / 16;
    public static int SCALE = 3;
    private static final Game GAME = new Game();
    private final int xHud = 40;
    private final int yHud = 80;
    private final int yHud2 = 110;
    private final int xoffsetLevelUp = 70;
    private final int yoffsetLevelUp = 40;
    private final int timeLevelUp = 60;
    private final int lumGameOver = 240;
    private static final String FONT_PATH = "res/font/myFont.ttf";
    private static final int FONT_SIZE = 25;
    private static final int FONT_SIZE2 = 60;
    private static final Font DEFAULT_FONT = new Font("Algerian", Font.BOLD, FONT_SIZE);
    private int oldTime;

    private Thread thread;
    private boolean running = false;

    private JFrame frame = new JFrame();
    private JPanel panelMain = new JPanel();

    // immagine finale da mostrare
    private BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
    private int[] pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
    private Level level;
    private Player player;
    private KeyBoardInputImpl keyboard;
    private MenuImpl menuavvio = new MenuBuilderImpl().startMenu();
    private MenuImpl menugioco = new MenuBuilderImpl().stettingsMenu();
    private MouseInputImpl mouse;
    private Vector2<Integer> lastPosition;
    private int lastBrightness;
    private boolean lastDay;
    private Vector2<Integer> lastMovement = new Vector2Impl<Integer>(0, 0);
    private Font font;
    private Font font2;
    private Editor ed = EditorImpl.EDITOR;
    private boolean editor;

    private Game() {

        Dimension size = new Dimension(WIDTH * SCALE, HEIGHT * SCALE);
        setPreferredSize(size);
        keyboard = new KeyBoardInputImpl();
        addKeyListener(keyboard);
        setLevel(LevelImpl.Level.MAIN);
        try {
            font = Font.createFont(Font.TRUETYPE_FONT, new FileInputStream(new File(FONT_PATH))).deriveFont(Font.BOLD,
                    FONT_SIZE);
            font2 = Font.createFont(Font.TRUETYPE_FONT, new FileInputStream(new File(FONT_PATH))).deriveFont(Font.BOLD,
                    FONT_SIZE2);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        mouse = new MouseInputImpl();
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
        menuavvio.enableCommand(true);
        panelMain.add(this);
        panelMain.add(menuavvio);
        panelMain.add(menugioco);
        menugioco.setVisible(false);
        menuavvio.setVisible(true);
        setVisible(false);
        frame.addKeyListener(keyboard);
        frame.add(panelMain);
        frame.pack();
        frame.setCursor(new MyCursor("/cursors/mirino.png").createCursor());
    }

    /**
     * start del thread.
     */
    public synchronized void start() {
        running = true;
        thread = new Thread(this, "Display");
        thread.run();
    }

    /**
     * stop del thread.
     */
    public synchronized void stop() {
        try {
            running = false;
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        openmenu();
        menugioco.setVisible(false);
        menuavvio.setVisible(false);
        setVisible(true);
        menugioco.enableCommand(false);

        long lastTime = System.nanoTime();
        long timer = System.currentTimeMillis();
        final double ns = 1000000000.0 / 60.0;
        double delta = 0;
        int updates = 0;
        int frames = 0;
        if (!editor) {
            SoundImpl.BACKGROUND.play(true);
        }

        boolean limitFps;
        long now;
        while (running) {
            limitFps = true;
            now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;

            if (keyboard.isPressedEsc()) {
                panelMain.setPreferredSize(menugioco.getPreferredSize());
                menugioco.setVisible(true);
                setVisible(false);
                menugioco.enableCommand(true);
                openmenu();
                now = System.nanoTime();
                lastTime = now;
                menugioco.setVisible(false);
                setVisible(true);
                menugioco.enableCommand(false);
                keyboard.reset();
                requestFocus();
            }

            while (delta >= 1) {
                if (editor) {
                    ed.update();
                } else {
                    update();
                }
                updates++;
                delta--;
                limitFps = false;
            }

            if (!limitFps) {
                if (editor) {
                    ed.render();
                } else {
                    render();
                }
                frames++;
            }

            if (System.currentTimeMillis() - timer > 1000) {
                timer = timer + 1000;
                System.out.println(updates + " ups, " + frames + " fps");
                frame.setTitle("Jgame ups " + updates + "| frame " + frames);
                updates = 0;
                frames = 0;
            }
        }
        stop();
    }

    /**
     * 
     * @return la lunghezza della finestra
     */
    public int getWindowWidth() {
        return WIDTH * SCALE;
    }

    /**
     * 
     * @return l altezza della finestra
     */
    public int getWindowHeight() {
        return HEIGHT * SCALE;
    }

    /**
     * update del gioco.
     */
    public void update() {
        level.update(level.getLuminosity());
    }

    /**
     * render del gioco.
     */
    public void render() {

        BufferStrategy bs = getBufferStrategy();
        if (bs == null) {
            requestFocus();
            createBufferStrategy(3);
            return;
        }

        Vector2<Integer> scroll = new Vector2Impl<>(
                player.getPosition().getX() - (int) ScreenImpl.getScreen().getDimension().getWidth() / 2,
                player.getPosition().getY() - (int) ScreenImpl.getScreen().getDimension().getHeight() / 2);

        level.render(scroll);

        for (int i = 0; i < pixels.length; i++) {
            pixels[i] = ScreenImpl.getScreen().getPixels()[i];
        }

        // creo link tra graphics e buffer
        Graphics g = bs.getDrawGraphics();

        g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
        g.setColor(Color.WHITE);
        try { // Setto il Font con quello del gioco personalizzato, presente
              // anche in Menu.
            g.setFont(font);
        } catch (Exception e) {
            g.setFont(DEFAULT_FONT);
            System.out.println(e);
        }
        if (!(player.getHealth() <= 0)) {
            g.drawString("" + player.getAmmo()[0], xHud, yHud);
            g.drawString("" + player.getAmmo()[1], xHud, yHud2);
        }

        if (!player.isLevelUpAnimation()) {
            oldTime = level.getTime();
        }

        if (player.isLevelUpAnimation()) {

            g.drawString("LEVEL UP!", level.getPlayerOffset().getX() - xoffsetLevelUp,
                    level.getPlayerOffset().getY() - yoffsetLevelUp);
            // La scritta LEVEL UP! rimane fino ad un certo tempo.

            if ((level.getTime() - oldTime) >= timeLevelUp) {
                player.setLevelUpAnimation(false);
            }

        }

        if (player.getHealth() <= 0) {
            try {
                g.setFont(font2);
            } catch (Exception e) {
                g.setFont(DEFAULT_FONT);
                System.out.println(e);
            }
            level.setLuminosity(lumGameOver);
            g.drawString("GAME OVER", WIDTH / 2 + xoffsetLevelUp, HEIGHT / 2 * SCALE);
            g.setFont(font);
            g.drawString("Punteggio: " + player.getExp(), WIDTH / 2 + xoffsetLevelUp,
                    HEIGHT / 2 * SCALE + yoffsetLevelUp);
        }

        // rilascio le grafiche vecchie
        g.dispose();

        bs.show();

    }

    /**
     * 
     * @return del level
     */
    public Level getLevel() {
        return level;
    }

    /**
     * 
     * @return dimensioni della scermata di gioco
     */
    public Dimension getDimension() {
        return new Dimension(WIDTH, HEIGHT);
    }

    /**
     * sveglia il game dal wait.
     */
    public void wakeUp() {
        synchronized (GAME) {
            try {
                GAME.notifyAll();
            } catch (Exception e) {

            }
            panelMain.setPreferredSize(getPreferredSize());
            GAME.frame.pack();
            GAME.frame.setLocationRelativeTo(null);
        }
    }

    private void openmenu() {

        synchronized (GAME) {
            try {

                GAME.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

    }

    /**
     * 
     * @return il game statico
     */
    public static Game getGame() {
        return GAME;
    }

    /**
     * 
     * @return il thread
     */
    public Thread getThread() {
        return this.thread;
    }

    /**
     *
     * @param level
     *            setta il lever iniziale
     */
    public void setLevel(final LevelImpl.Level level) {
        if (level != LevelImpl.Level.MAIN) {
            lastPosition = this.level.getPlayer().getPosition();
            lastBrightness = this.level.getBrightness();
            lastDay = this.level.isDay();
            lastMovement.set(player.getLastMovement());
        }
        this.level = new LevelImpl(level.getlevelPath(), level.getmobsItemsPath(), level.getLuminosity());
        if (level != LevelImpl.Level.MAIN) {
            player.setPosition(this.level.getPlayerPos());
        } else {
            if (player == null) {
                player = new Player(this.level.getPlayerPos(), keyboard);
            } else {
                player.setPosition(new Vector2Impl<Integer>(lastPosition.getX() - lastMovement.getX() * 10,
                        lastPosition.getY() - lastMovement.getY() * 10));
                this.level.setBrightness(lastBrightness);
                this.level.setDay(lastDay);
            }
        }
        this.level.add(player);
    }

    public void setLevel(final Level level) {
        this.level = level;
    }

    public boolean isEditor() {
        return editor;
    }

    public void setEditor(boolean editor) {
        this.editor = editor;
    }

    public static void main(String[] args) {
        // non ridimensionabile dall'utente
        GAME.frame.setResizable(false);
        GAME.frame.setTitle("Jgame");
        // schermata impostata a valori preferiti

        GAME.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // centro la schermata
        GAME.frame.setLocationRelativeTo(null);
        GAME.frame.setVisible(true);

        GAME.start();
    }
}