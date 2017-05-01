package game;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

import javax.swing.JFrame;

import editor.EditorImpl;
import entity.mob.Player;
import graphics.ScreenImpl;
import input.KeyboardImpl;
import input.MouseImpl;
import level.Level;
import level.LevelImpl;
import menu.Menu;
import menu.TitleMenu;
import util.Vector2;
import util.Vector2Impl;

public class Game extends Canvas implements Runnable {
	private static final long serialVersionUID = 1L;

	private static final Vector2<Integer> DIMENSION= new Vector2Impl<>(160,160*9/12);
	public static final int SCALE = 3;
	public static final String TITLE = "Prova";
	private Thread thread;
	private JFrame frame;
	private boolean running = false;
	private BufferedImage image = new BufferedImage(DIMENSION.getX(), DIMENSION.getY(), BufferedImage.TYPE_INT_RGB);
	private int[] pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
	private static Level level;
	private static Player player;
	private static Vector2<Integer> playerPos;
	private static KeyboardImpl keyboard;
	private Menu menu;
	private EditorImpl gui;
	private static boolean enabled = true;
	BufferStrategy bs;
	MouseImpl mouse;

	public Game() {
		Dimension size = new Dimension(DIMENSION.getX() * SCALE, DIMENSION.getY() * SCALE);
		setPreferredSize(size);
		frame = new JFrame();
		level = LevelImpl.LEVEL;
		keyboard = new KeyboardImpl();
		addKeyListener(keyboard);
		player = new Player(playerPos, keyboard);
		level.add(player);

		mouse = new MouseImpl();
		addMouseListener(mouse);
		addMouseMotionListener(mouse);
	}

	public synchronized void start() {
		running = true;
		thread = new Thread(this, "Display");
		thread.start();
	}

	public synchronized void stop() {
		running = false;
		try {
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
		setMenu(new TitleMenu());
		while (running) {
			long now = System.nanoTime();
			delta += (now - lastTime) / ns;
			lastTime = now;
			boolean limitFps = true;
			while (delta >= 1) {
				if (!enabled) {
					gui.update();
				} else
					update();
				updates++;
				delta--;
				limitFps = false;
			}

			if (!limitFps) {

				if (!enabled) {
					gui.render();
				} else
					render();
				frames++;
			}
			if (System.currentTimeMillis() - timer > 1000) {
				timer += 1000;
				System.out.println(updates + " ups, " + frames + " fps");
				updates = 0;
				frames = 0;
			}
		}
		stop();

	}

	public static int getWindowWidth() {
		return DIMENSION.getX() * SCALE;
	}

	public static int getWindowHeight() {
		return DIMENSION.getY() * SCALE;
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
				gui = new EditorImpl();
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
			ScreenImpl.getScreen().setOffset(new Vector2Impl<Integer>(0, 0));
		}
	}

	public void render() {
		BufferStrategy bs = getBufferStrategy();
		if (bs == null) {
			requestFocus();
			createBufferStrategy(3);
			return;
		}
		
		Vector2<Integer> scroll = new Vector2Impl<>(player.getPosition().getX() - ScreenImpl.getScreen().getDimension().getX() / 2,player.getPosition().getY() - ScreenImpl.getScreen().getDimension().getY() / 2);
		
		if (menu != null) {

			menu.render();

		} else {
			level.render(scroll);
		}

		for (int i = 0; i < pixels.length; i++) {
			pixels[i] = ScreenImpl.getScreen().getPixels()[i];
		}

		Graphics g = bs.getDrawGraphics();
		g.drawImage(image, 0, 0, getWidth(), getHeight(), null);

		g.dispose();
		bs.show();
	}

	public void setMenu(final Menu menu) {
		this.menu = menu;
		if (menu != null)
			menu.init(this, keyboard);
	}

	public static void setEnable(final boolean enabled) {
		Game.enabled = enabled;
	}

	public static void addPlayer(final Vector2<Integer> position) {
		playerPos = position;
	}
	
	public static Vector2<Integer> getDimension(){
		return new Vector2Impl<Integer>(DIMENSION);
	}

	public static void main(final String[] args) {
		Game game = new Game();
		game.frame.setResizable(false);
		game.frame.setTitle(Game.TITLE);
		game.frame.add(game);
		game.frame.pack();
		game.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		game.frame.setLocationRelativeTo(null);
		game.frame.setVisible(true);
		game.start();
	}

}
