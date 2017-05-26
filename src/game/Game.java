package game;

import java.awt.Canvas;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;

import cursor.CursorImpl;
import editor.Editor;
import editor.EditorImpl;
import entity.Player;
import entity.items.Items;
import entity.mob.Mob;
import graphics.ScreenImpl;
import input.ModelInput;
import input.ModelInputImpl;
import input.keyBoardInput.KeyBoardInputImpl;
import input.mouseInput.MouseInputImpl;
import level.Level;
import level.LevelImpl;
import menu.menu.MenuBuilderImpl;
import menu.menu.MenuImpl;
import sound.SoundImpl;
import statistics.StatisticsImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Creazione oggetto statico game e game loop.
 */

public final class Game extends Canvas implements Runnable {

    private static final long serialVersionUID = 1L;
    /**
     * campo statico per la larghezza del gioco.
     * 
     */
    public static final int WIDTH = 300;
    /**
     * Campo statico per l' altezza del gioco.
     * 
     */
    public static final int HEIGHT = WIDTH * 9 / 16;
    /**
     * scale del gioco.
     * 
     */
    public static final int SCALE = 3;
    private static final Game GAME = new Game();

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
    private ModelInput modelInput;
    private MenuImpl menuavvio = new MenuBuilderImpl().startMenu();
    private MenuImpl menugioco = new MenuBuilderImpl().settingsMenu();
    private MouseInputImpl mouse;
    private Vector2<Integer> lastPosition;
    private int lastBrightness;
    private boolean lastDay;
    private Vector2<Integer> lastMovement = new Vector2Impl<Integer>(0, 0);
    private int lastTime;
    private List<List<Mob>> oldMobs = new ArrayList<>();
    private List<List<Items>> oldItems = new ArrayList<>();
    private LevelImpl.Level namelevel;
    private Editor ed = EditorImpl.EDITOR;
    private boolean editor;
    private Cursor cursor = CursorImpl.getCursorSpinner();
    private boolean gameOver = false;
    private boolean gameWin = false;
    private boolean gameEnabled = false;

    private Game() {

        Dimension size = new Dimension(WIDTH * SCALE, HEIGHT * SCALE);
        setPreferredSize(size);
        modelInput = new ModelInputImpl();
        keyboard = new KeyBoardInputImpl(modelInput);
        addKeyListener(keyboard);
        for (int i = 0; i < LevelImpl.Level.values().length; i++) {
            oldMobs.add(null);
            oldItems.add(null);
        }
        setLevel(LevelImpl.Level.MAIN, false);

        mouse = new MouseInputImpl(modelInput);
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
        this.panelMain.setPreferredSize(this.getPreferredSize());
        this.frame.pack();
        this.setCursor(cursor);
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
        menuavvio.enableCommand(false);
        menugioco.enableCommand(false);

        long lastTime = System.nanoTime();
        long timer = System.currentTimeMillis();
        final double ns = 1000000000.0 / 60.0;
        double delta = 0;
        int updates = 0;
        int frames = 0;
        int timeToSave = 0;
        if (!editor) {
            SoundImpl.BACKGROUND.play(true);
        }

        boolean limitFps;
        long now;
        int updateStat = 0;
        while (running) {
            limitFps = true;
            now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;
            if (ScreenImpl.getScreen().isEndGame()) {
                ScreenImpl.getScreen().setEndGame(false);
                gameOver = false;
                gameWin = false;
                gameReset();
                panelMain.setPreferredSize(menuavvio.getPreferredSize());
                menuavvio.setVisible(true);
                setVisible(false);
                menuavvio.enableCommand(true);
                openmenu();
                now = System.nanoTime();
                lastTime = now;
                menuavvio.setVisible(false);
                setVisible(true);
                menuavvio.enableCommand(false);
                modelInput.resetKeyBoard();
                requestFocus();
            }

            if (modelInput.isPressedEsc()) {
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
                modelInput.resetKeyBoard();
                requestFocus();
            }

            if (gameEnabled) {
                gameEnabled = false;
                gameReset();
                panelMain.setPreferredSize(menuavvio.getPreferredSize());
                menuavvio.setVisible(true);
                setVisible(false);
                menuavvio.enableCommand(true);
                openmenu();
                now = System.nanoTime();
                lastTime = now;
                menuavvio.setVisible(false);
                setVisible(true);
                menuavvio.enableCommand(false);
                modelInput.resetKeyBoard();
                requestFocus();
            }

            while (delta >= 1) {
                if (editor) {
                    ed.update();
                } else {
                    update();
                    updateStat++;
                }
                updates++;
                delta--;
                limitFps = false;
            }

            if (updateStat >= 60) {
                updateStat = 0;
                StatisticsImpl.getStatistics().incrementTime(1);
            }
            if (!limitFps) {
                if (editor) {
                    ed.render();
                } else {
                    render();
                }
                frames++;
            }

            if (Game.GAME.getPlayer().getHealth() <= 0) {

                SoundImpl.HEART.stop();
                if (SoundImpl.GAMEOVER.isStopped()) {
                    SoundImpl.GAMEOVER.play(false);
                }
                gameOver = true;

            }
            if (System.currentTimeMillis() - timer > 1000) {
                timer = timer + 1000;
                // System.out.println(updates + " ups, " + frames + " fps");
                frame.setTitle("Jgame ups " + updates + "| frame " + frames);
                updates = 0;
                frames = 0;
                timeToSave++;
                if (timeToSave >= 10) {
                    timeToSave = 0;
                    StatisticsImpl.getStatistics().save();
                }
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

        ScreenImpl.getScreen().renderDraws(g);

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
     * setta il lever iniziale.
     * 
     * @param level
     *            livello
     * 
     * @param reset
     *            resetta il lever iniziale
     */
    public void setLevel(final LevelImpl.Level level, final boolean reset) {

        if (this.level != null) {
            oldMobs.set(namelevel.ordinal(), this.level.getMobs());
            oldItems.set(namelevel.ordinal(), this.level.getItems());
        }
        setNamelevel(level);
        if (level != LevelImpl.Level.MAIN) {
            lastPosition = this.level.getPlayer().getPosition();
            lastBrightness = this.level.getBrightness();
            lastDay = this.level.isDay();
            lastMovement.set(player.getLastMovement());
            lastTime = this.level.getTime();
        }
        this.level = new LevelImpl(level.getlevelPath(), level.getmobsItemsPath(), level.getLuminosity());
        if (!reset) {
            if (oldMobs.get(namelevel.ordinal()) != null) {
                this.level.setMobs(oldMobs.get(namelevel.ordinal()));
            }
            if (oldItems.get(namelevel.ordinal()) != null) {
                this.level.setItems(oldItems.get(namelevel.ordinal()));
            }
        }
        if (level != LevelImpl.Level.MAIN) {
            player.setPosition(this.level.getPlayerPos());
        } else {
            if (player == null) {
                player = new Player(this.level.getPlayerPos(), modelInput);
            } else {
                player.setPosition(new Vector2Impl<Integer>(lastPosition.getX() - lastMovement.getX() * 10,
                        lastPosition.getY() - lastMovement.getY() * 10));
                this.level.setBrightness(lastBrightness);
                this.level.setDay(lastDay);
                this.level.setTime(lastTime);
            }
        }
        this.level.add(player);
        // HO MESSO TIME > 10 PERCHE CREA IL LEVEL PRIMA CHE CI SIA SCREEN E
        // DOPO NON PUO FARE IL CONTROLLO SOTTO.
        if (level == LevelImpl.Level.MAIN && getLevel().getTime() > 10) {
            if (getLevel().getTime() > 1) {
                ScreenImpl.getScreen().setChangeLevel(true);
            }
            SoundImpl.HOUSE.stop();
            SoundImpl.CAVE.stop();
            if (!ScreenImpl.getScreen().isRain()) { // SE LO FA A CREAZIONE GAME
                                                    // DA' UN ERRORE
                if (SoundImpl.BACKGROUND.isStopped() && getLevel().isDay()) {
                    SoundImpl.BACKGROUND.play(true);
                } else if (SoundImpl.NIGHT.isStopped() && !getLevel().isDay()) {
                    SoundImpl.NIGHT.play(true);
                }
            } else {
                SoundImpl.RAIN.play(true);
            }
        }

        if (level == LevelImpl.Level.PIT) {
            ScreenImpl.getScreen().setChangeLevel(true);
            SoundImpl.RAIN.stop();
            SoundImpl.NIGHT.stop();
            SoundImpl.BACKGROUND.stop();
            SoundImpl.CAVE.play(true);
        } else if (level == LevelImpl.Level.HOUSE) {
            ScreenImpl.getScreen().setChangeLevel(true);
            SoundImpl.RAIN.stop();
            SoundImpl.NIGHT.stop();
            SoundImpl.BACKGROUND.stop();
            SoundImpl.HOUSE.play(true);
        }

    }

    /**
     * @param level
     *            setter del level
     */
    public void setLevel(final Level level) {
        this.level = level;
    }

    /**
     * @return se l'editor � attivo
     */
    public boolean isEditor() {
        return editor;
    }

    /**
     * @param editor
     *            setta il timer attivo
     */
    public void setEditor(final boolean editor) {
        this.editor = editor;
        if (!editor) {
            gameEnabled = true;
            EditorImpl.EDITOR.reset();
        }
    }

    /**
     * @return getter il player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * main .
     * 
     * @param args
     *            main
     */
    public static void main(final String[] args) {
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

    /**
     * @return il nome del liverllo
     */
    public LevelImpl.Level getNamelevel() {
        return namelevel;
    }

    /**
     * @param namelevel
     *            setta il nome del level
     */
    public void setNamelevel(final LevelImpl.Level namelevel) {
        this.namelevel = namelevel;
    }

    /**
     * @return se � game over
     */
    public boolean getGameOver() {
        return gameOver;
    }

    /**
     * @return se game win
     */
    public boolean getGamewin() {
        return gameWin;
    }

    /**
     * @param win
     *            setter se game è win
     */
    public void setGameWin(final boolean win) {
        SoundImpl.HEART.stop();
        SoundImpl.RAIN.stop();
        SoundImpl.NIGHT.stop();
        SoundImpl.BACKGROUND.stop();
        // Dopo aver controllato che tutti i suoni in loop sono stati stoppati,
        // avvio il sound GAMEWIN.
        SoundImpl.GAMEWIN.play(false);
        StatisticsImpl.getStatistics().updateMaxScore(player.getExp());
        StatisticsImpl.getStatistics().save();
        gameWin = win;
    }

    /**
     * resetta il game per iniziare una nuova partita.
     */
    public void gameReset() {
        this.level = null;
        player = null;
        SoundImpl.BACKGROUND.stop();
        setLevel(LevelImpl.Level.MAIN, true);
    }

}