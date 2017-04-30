package game;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

import entity.Player;
import graphics.*;
import input.keyBoardInput.KeyBoardInputImpl;
import input.mouseInput.MouseInputImpl;
import level.Level;
import level.LevelImpl;
import menu.menu.MenuImpl;
import util.Vector2Impl;

import java.awt.image.DataBufferInt;

public class Game extends Canvas implements Runnable {
    /**
    * 
    */
    private static final long serialVersionUID = 1L;
    public static int width = 300;
    public static int height = width / 16 * 9;
    public static int scale = 3;

    private Thread thread;
    private boolean running = false;

    private JFrame frame;

    private Screen screen;
    
    //immagine finale da mostrare
    private BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
    private int[] pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
    private static Level level;
    private static Player player;
    private static Vector2Impl playerPos;
    private static KeyBoardInputImpl keyboard;
    private MenuImpl menu;
    //private GUI gui;
    private static boolean enabled = true;
    BufferStrategy bs;
    MouseInputImpl mouse;

  
    public Game() {

        Dimension size = new Dimension(width * scale, height * scale);
        setPreferredSize(size);

        frame = new JFrame();
        screen = ScreenImpl.getScreen();
        level = LevelImpl.LEVEL;
        keyboard = new KeyBoardInputImpl();
        addKeyListener(keyboard);
        player = new Player(playerPos, keyboard);
        level.add(player);

        mouse = new MouseInputImpl();
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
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

        long lastTime = System.nanoTime();
        long timer = System.currentTimeMillis();
        final double ns = 1000000000.0 / 60.0;
        double delta = 0;
        int frames = 0;
        int updates = 0;
        
        requestFocus();
        setMenu(new MenuImpl());

        while (running) {
            boolean limitFps = false;
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;

            while (delta >= 1) {
              if (!enabled) {
                gui.update();
            } else{
                update();
              updates++;
              delta--;
              limitFps = false;
                  }
            }
            
            if (!limitFps) {
              if (!enabled) {
                  gui.render();
              } else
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

    public static int getWindowWidth() {
      return width * scale;
  }

  public static int getWindowHeight() {
      return height * scale;
  }

  
    public void update() {
      if (menu != null && enabled) {
        menu.update();
    } else {
        level.update(-1);
    }
    if (enabled == false) {
        frame.setEnabled(false);
        if (gui == null) {
            gui = new GUI();
        }
        if (!gui.isVisible()) {
            gui.setVisible(true);
        }
    } else {
        frame.setEnabled(true);
        if (menu != null) {
            keyboard.reset();
        }
        if (gui != null) {
            gui = null;
        }
        requestFocus();
        ScreenImpl.getScreen().setOffset(0, 0);
    }
    }

    public void render() {

      BufferStrategy bs = getBufferStrategy();
      if (bs == null) {
          requestFocus();
          createBufferStrategy(3);
          return;
      }

      double xScroll = player.getPosition().getX() - ScreenImpl.getScreen().width / 2;
      double yScroll = player.getPosition().getY() - ScreenImpl.getScreen().height / 2;
      if (menu != null) {

          menu.render();

      } else {
          level.render((int) xScroll, (int) yScroll);
      }

      for (int i = 0; i < pixels.length; i++) {
          pixels[i] = ScreenImpl.getScreen().getPixels()[i];
      }

        // creo link tra graphics e buffer
        Graphics g = bs.getDrawGraphics();

        g.drawImage(image, 0, 0, getWidth(), getHeight(), null);

        // rilascio le grafiche vecchie
        g.dispose();

        bs.show();

    }

        public void setMenu(MenuImpl menu) {
            this.menu = menu;
            if (menu != null)
            menu.init(this, keyboard);
        }

      public static void setEnable(boolean enabled) {
        Game.enabled = enabled;
       }

    public static void addPlayer(Vector2Impl position) {
    playerPos = position;
    }
  
    public static void main(String[] args) {
        Game game = new Game();
        // non ridimensionabile dall'utente
        game.frame.setResizable(false);
        game.frame.setTitle("Jgame");
        // schermata impostata a valori preferiti
        game.frame.add(game);
        game.frame.pack();
        game.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // centro la schermata
        game.frame.setLocationRelativeTo(null);
        game.frame.setVisible(true);

        game.start();
    }

}
