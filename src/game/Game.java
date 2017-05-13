package game;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

import javax.swing.JFrame;
import javax.swing.JPanel;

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

public class Game extends Canvas implements Runnable {
        /**
        * 
        */

        private static final long serialVersionUID = 1L;
        public static int WIDTH = 300;
        public static int HEIGHT = WIDTH * 9 / 16;
        public static int SCALE = 3;

        private Thread thread;
        private boolean running = false;

        private JFrame frame = new JFrame();
        public JPanel panelMain = new JPanel();
    private JPanel panelMenu = new JPanel();
    private JPanel panelCanvas = new JPanel();
    
        // immagine finale da mostrare
        private BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        private int[] pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
        private static Level level;
        private static Player player;
        private static Vector2Impl<Integer> playerPos;
        private static KeyBoardInputImpl keyboard;
        private MenuImpl menuavvio = new MenuBuilderImpl().menuAvvio(frame);
        private MenuImpl menugioco = new MenuBuilderImpl().menuImpostazioni(frame); 
        BufferStrategy bs;
        MouseInputImpl mouse;

        public Game() {

                Dimension size = new Dimension(WIDTH * SCALE, HEIGHT * SCALE);
                setPreferredSize(size);
                level = LevelImpl.LEVEL;
                keyboard = new KeyBoardInputImpl();
                addKeyListener(keyboard);
                player = new Player(playerPos, keyboard);
                level.add(player);

                mouse = new MouseInputImpl();
                addMouseListener(mouse);
                addMouseMotionListener(mouse);
                menuavvio.enableCommand(true);
        panelCanvas.add(this);
        panelMenu.add(menuavvio);
        panelMenu.add(menugioco);
        
        panelMain.add(panelCanvas);
        panelMain.add(menuavvio);
        panelMain.add(menugioco);
        
        menugioco.setVisible(false);
        menuavvio.setVisible(false);
        panelCanvas.setVisible(true);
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

                long lastTime = System.nanoTime();
                long timer = System.currentTimeMillis();
                final double ns = 1000000000.0 / 60.0;
                double delta = 0;
                int frames = 0;
                int updates = 0;

                requestFocus();

                SoundImpl.background.play(true);
                
                //openmenu();
                
                while (running) {

                        boolean limitFps = false;
                        long now = System.nanoTime();
                        delta += (now - lastTime) / ns;
                        lastTime = now;

                        if(keyboard.isPressedEsc()){
                                menugioco.setVisible(true);
                                panelCanvas.setVisible(false);
                                //mettere qualcosa command false
                                openmenu();
                        }
                        
                        
                        
                        while (delta >= 1) {
                                render();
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

        public static int getWindowWidth() {
                return WIDTH * SCALE;
        }

        public static int getWindowHeight() {
                return HEIGHT * SCALE;
        }

        public void update() {

                level.update(-1);
                requestFocus();
                ScreenImpl.getScreen().setOffset(new Vector2Impl<Integer>(0, 0));
        }

        public void render() {

                BufferStrategy bs = getBufferStrategy();
                if (bs == null) {
                        requestFocus();
                        createBufferStrategy(3);
                        return;
                }

                Vector2<Integer> scroll = new Vector2Impl<>(player.getPosition().getX() - (int) ScreenImpl.getScreen().getDimension().getWidth() / 2, player.getPosition().getY() - (int) ScreenImpl.getScreen().getDimension().getHeight() / 2);

                level.render(scroll);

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

        public static void addPlayer(Vector2<Integer> position) {
                playerPos = (Vector2Impl<Integer>) position;
        }

        public static Level getLevel() {
                return level;
        }

        public static void main(String[] args) {
                Game game = new Game();
                // non ridimensionabile dall'utente
                game.frame.setResizable(true);
                game.frame.setTitle("Jgame");
                // schermata impostata a valori preferiti
                
                game.frame.pack();
                game.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                // centro la schermata
                game.frame.setLocationRelativeTo(null);
                game.frame.setVisible(true);

                game.start();
        }

        public static Dimension getDimension() {
                return new Dimension(WIDTH, HEIGHT);
        }


        public void sveglia() {
                thread.notify();
        }
        
        private void openmenu(){
                
                synchronized(thread){
            try{
                
                thread.wait();
            }catch(InterruptedException e){
                e.printStackTrace();
            }

        }

        }
}