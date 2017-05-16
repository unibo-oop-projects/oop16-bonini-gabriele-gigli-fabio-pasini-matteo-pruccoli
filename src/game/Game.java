package game;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

import javax.swing.JFrame;
import javax.swing.JPanel;

import entity.Player;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import input.keyBoardInput.KeyBoardInputImpl;
import input.mouseInput.MouseInputImpl;
import level.Level;
import level.LevelImpl;
import menu.menu.MenuBuilderImpl;
import menu.menu.MenuImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Game extends Canvas implements Runnable {

    /*
     * DANNI; PLAYER: healt=100 ENEMY: healt=100 damage=10 PROIETTIL -NORMAL
     * PROJECTILE damage = 15 --ce ne vogliono 7 per ammazzar -SUPERPROJECTILE
     * damage = 45 ..ce ne vogliono 2 -RED SUPERPROJECTILEelmo damage = 60
     * -PUGNI =damage=20 (+5 ogni livello) (+10 con elmo)
     */

    private static final long serialVersionUID = 1L;
    public static int WIDTH = 300;
    public static int HEIGHT = WIDTH * 9 / 16;
    public static int SCALE = 3;
    public static final Game GAME = new Game();

    private Thread thread;
    private boolean running = false;

    private JFrame frame = new JFrame();
    public JPanel panelMain = new JPanel();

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

    private Game() {

        Dimension size = new Dimension(WIDTH * SCALE, HEIGHT * SCALE);
        setPreferredSize(size);
        keyboard = new KeyBoardInputImpl();
        addKeyListener(keyboard);
        setLevel(LevelImpl.Level.MAIN);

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
        frame.getContentPane().add(panelMain);
        frame.pack();
    }

    public synchronized void start() {
        running = true;
        thread = new Thread(this, "Display");
        thread.run();
    }

    public synchronized void stop() {
        try {
            running = false;
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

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
        int frames = 0;
        int updates = 0;

        requestFocus();

        SoundImpl.BACKGROUND.play(true);

        boolean limitFps;
        long now;
        while (running) {
            limitFps = true;
            now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;

            if (keyboard.isPressedEsc()) {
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
            }

            while (delta >= 1) {

                update();
                updates++;
                delta--;
                limitFps = false;
            }

            if (!limitFps) {
                render();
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

    public int getWindowWidth() {
        return WIDTH * SCALE;
    }

    public int getWindowHeight() {
        return HEIGHT * SCALE;
    }

    public void update() {
        level.update(-1);
    }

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
        if (player.isInjured()) {
            ScreenImpl.getScreen().render(new Vector2Impl<Integer>(0, 0), SpriteImpl.BLOOD, 1.0, false, true);

        }

        for (int i = 0; i < pixels.length; i++) {
            pixels[i] = ScreenImpl.getScreen().getPixels()[i];
        }

        // creo link tra graphics e buffer
        Graphics g = bs.getDrawGraphics();

        g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", 0, 30));
        g.drawString("Ammo:" + player.getAmmo()[0] + ", " + player.getAmmo()[1], 20, 450);
        // rilascio le grafiche vecchie
        g.dispose();

        bs.show();

    }

    public Level getLevel() {
        return level;
    }

    public static void main(String[] args) {
        // non ridimensionabile dall'utente
        GAME.frame.setResizable(false);
        GAME.frame.setTitle("Jgame");
        // schermata impostata a valori preferiti

        GAME.frame.pack();
        GAME.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // centro la schermata
        GAME.frame.setLocationRelativeTo(null);
        GAME.frame.setVisible(true);

        GAME.start();
    }

    public Dimension getDimension() {
        return new Dimension(WIDTH, HEIGHT);
    }

    public void sveglia() {
        synchronized (GAME) {
            try {
                GAME.notifyAll();

            } catch (Exception e) {

            }
            GAME.frame.setSize(WIDTH * SCALE, HEIGHT * SCALE);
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

    public static Game getGame() {
        return GAME;
    }

    public Thread getThread() {
        return this.thread;
    }

    public void setLevel(LevelImpl.Level level) {
        if (level == LevelImpl.Level.PIT) {
            lastPosition=this.level.getPlayer().getPosition();
        }
        this.level = new LevelImpl(level.getlevelPath(), level.getmobsItemsPath());
        if (level == LevelImpl.Level.PIT) {
            player = new Player(this.level.getPlayerPos(), keyboard);
        } else {
            player = new Player(lastPosition != null ? lastPosition : this.level.getPlayerPos(), keyboard);
        }
        this.level.add(player);
    }
}