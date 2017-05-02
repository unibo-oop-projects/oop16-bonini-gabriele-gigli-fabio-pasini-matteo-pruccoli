package level;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

import entity.Entity;
import entity.Player;
import entity.mob.Mob;
import game.Game;
import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.tile.EmitterTile;
import level.tile.Tile;
import level.tile.TileImpl;
import util.LightTile;
import util.Vector2;
import util.Vector2Impl;

public class LevelImpl implements Level {

	private int width, height;
	private int[] tiles;
	private int[] mobsItems;
	private int time = 0;
	public static int brightness = 0;
	public static int maxBrightness = 210;
	private boolean day;
	private Player player;
	public List<Mob> mobs = new ArrayList<>();
	private List<Vector2<Integer>> treeCoordinates = new ArrayList<>();
	private List<Vector2<Integer>> torchCoordinates = new ArrayList<>();
	private int playerXOffset;
	private AnimatedSprite animSprite = SpriteImpl.TORCHFLAME;
	private int playerYOffset;
	private Vector2<Integer> playerPos;
	private boolean editor;
	private int maxRadius;

	public static final LevelImpl LEVEL = new LevelImpl("/levels/level.png", "/levels/mobs-items/level.png");
	public static final int DAY_DURATION = 4;

	public LevelImpl(String levelPath, String mobsItemsPath) {
		BufferedImage image;
		BufferedImage image1;
		try {
			image = ImageIO.read(LevelImpl.class.getResource(levelPath));
			image1 = ImageIO.read(LevelImpl.class.getResource(mobsItemsPath));
			width = image.getWidth();
			height = image.getHeight();
			tiles = new int[width * height];
			mobsItems = new int[width * height];
			image.getRGB(0, 0, width, height, tiles, 0, width);
			image1.getRGB(0, 0, width, height, mobsItems, 0, width);
		} catch (IOException e) {
			e.printStackTrace();
		}
		addMobs();
		Game.addPlayer(playerPos);
		editor = false;
		findMaxRadius();
	}

	public LevelImpl(int[] tiles, int[] mobsItems, int width, int height) {
		this.tiles = new int[width * height];
		this.mobsItems = new int[width * height];
		for (int i = 0; i < tiles.length; i++) {
			this.tiles[i] = tiles[i];
		}
		for (int i = 0; i < mobsItems.length; i++) {
			this.mobsItems[i] = mobsItems[i];
		}
		this.width = width;
		this.height = height;
		addMobs();
		if (playerPos != null) {
			this.add(new Player(playerPos, null));
		}
		editor = true;
		findMaxRadius();
	}

	public void addMobs() {
		for (int i = 0; i < mobsItems.length; i++) {
			for (int i2 = 0; i2 < Mob.ENEMIES.length; i2++) {
				if (mobsItems[i] == Mob.ENEMIES[i2].levelColor) {
					if (Mob.ENEMIES[i2] instanceof Player) {
						playerPos = new Vector2Impl<Integer>((i % width) * TileImpl.TILE_SIZE, (i / width) * TileImpl.TILE_SIZE);
					} else {
						try {
							this.add(Mob.ENEMIES[i2].getClass().getConstructor(Vector2.class).newInstance(new Vector2Impl<Integer>((i % width) * TileImpl.TILE_SIZE, (i / width) * TileImpl.TILE_SIZE)));
						} catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
							e.printStackTrace();
						}
					}
				}
			}
		}
	}
	
	public void findMaxRadius() {
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				Tile t = getTile(new Vector2Impl<Integer>(x, y));
				if (t instanceof EmitterTile) {
					maxRadius = ((EmitterTile) t).getLightRadius() > maxRadius ? ((EmitterTile) t).getLightRadius() : maxRadius;
				}
			}
		}
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public Tile getTile(Vector2<Integer> position) {
		if (position.getX() < 0 || position.getY() < 0 || position.getX() >= width || position.getY() >= height) {
			return TileImpl.VOID;
		}
		for (int i = 0; i < TileImpl.getTiles().size(); i++) {
			Tile tile = TileImpl.getTiles().get(i);
			if (tiles[position.getX() + position.getY() * width] == tile.getLevelColor()) {
				return tile;
			}
		}

		return TileImpl.VOID;

	}

	public int getTile2(Vector2<Integer> position, Vector2<Integer> offset) {
		int x = position.getX() + offset.getX();
		int y = position.getY() + offset.getY();
		if (x < 0 || y < 0 || x >= width || y >= height) {
			return -1;
		}
		return tiles[x + y * width];
	}

	public double getLightIntensity(Vector2<Integer> position, Mob m) {
		double radius, distance, light, lightIntensity = Double.MAX_VALUE;

		for (int i = 0; i < torchCoordinates.size(); i++) {
			Vector2<Integer> l = torchCoordinates.get(i);
			EmitterTile t = (EmitterTile) getTile(new Vector2Impl<Integer>(l.getX(), l.getY()));
			distance = Vector2Impl.getDistance(new Vector2Impl<Integer>(l.getX() * TileImpl.TILE_SIZE + TileImpl.TILE_SIZE / 2, l.getY() * TileImpl.TILE_SIZE), new Vector2Impl<Integer>(position.getX() + (m.getSprite().getWidth() / 2 - m.getRenderXOffset()), position.getY()));
			radius = t.getLightRadius();
			if (distance <= (radius * TileImpl.TILE_SIZE) + (TileImpl.TILE_SIZE / 2)) {
				light = distance / ((radius * TileImpl.TILE_SIZE) + (TileImpl.TILE_SIZE / 2));
			} else {
				light = Double.MAX_VALUE;
			}
			if (light < lightIntensity) {
				lightIntensity = light;
			}
		}

		if (lightIntensity == Double.MAX_VALUE) {
			return -1;
		}
		return lightIntensity;
	}

	public void update(int fixedLuminosity) {
		if (time++ >= Integer.MAX_VALUE - 1) {
			time = 0;
		}
		animSprite.update();
		if (time % DAY_DURATION == 0) {
			time(fixedLuminosity);
		}
		for (int i = 0; i < mobs.size(); i++) {
			mobs.get(i).update();
		}
		
		for (Tile t : TileImpl.getTiles()) {
			t.update();
		}
		remove();
	}

	private void time(int fixedLuminosity) {

		if (fixedLuminosity != -1) {
			brightness = fixedLuminosity;
		} else {

			if (brightness == 0) {
				day = true;
			}
			if (brightness == maxBrightness) {
				day = false;
			}
			if (day) {
				brightness++;
			} else {
				brightness--;
			}
		}
	}

	public void add(Entity e) {
		e.init(this);
		if (e instanceof Player) {
			player = (Player) e;
			mobs.add((Player)e);
		} else {
			mobs.add((Mob)e);
		}
	}

	private void remove() {
		for (int i = 0; i < mobs.size(); i++) {
			if (mobs.get(i).isRemoved()) {
				mobs.remove(i);
			}
		}
	}

	public List<Mob> getMobs(Mob e, int radius) {
		List<Mob> result = new ArrayList<>();
		for (int i = 0; i < mobs.size(); i++) {
			Entity entity = mobs.get(i);
			if (entity.equals(e)) {
				continue;
			}
			double distance = Vector2Impl.getDistance(entity.getPosition(), e.getPosition());
			if (distance <= radius && entity instanceof Mob) {
				result.add((Mob) entity);
			}
		}
		return result;
	}

	public void render(Vector2<Integer> scroll) {
		if (scroll.getX() < 0 || scroll.getX() > ((width * TileImpl.TILE_SIZE) - ScreenImpl.getScreen().width) || scroll.getY() < 0 || scroll.getY() > ((height * TileImpl.TILE_SIZE) - ScreenImpl.getScreen().height)) {
			if (scroll.getX() < 0) {
				playerXOffset = Game.getWindowWidth() / 2 + scroll.getX() * Game.SCALE;
				scroll.setX(0);
			}
			if (scroll.getX() > ((width * TileImpl.TILE_SIZE) - ScreenImpl.getScreen().width)) {
				playerXOffset = Game.getWindowWidth() / 2 + (scroll.getX() - ((width * TileImpl.TILE_SIZE) - ScreenImpl.getScreen().width)) * Game.SCALE;
				scroll.setX(((width * TileImpl.TILE_SIZE) - ScreenImpl.getScreen().width));
			}
			if (scroll.getY() < 0) {
				playerYOffset = Game.getWindowHeight() / 2 + scroll.getY() * Game.SCALE;
				scroll.setY(0);
			}
			if (scroll.getY() > ((height * TileImpl.TILE_SIZE) - ScreenImpl.getScreen().height)) {
				playerYOffset = Game.getWindowHeight() / 2 + (scroll.getY() - ((height * TileImpl.TILE_SIZE) - ScreenImpl.getScreen().height)) * Game.SCALE;
				scroll.setY(((height * TileImpl.TILE_SIZE) - ScreenImpl.getScreen().height));
			}
		} else {
			playerXOffset = Game.getWindowWidth() / 2;
			playerYOffset = Game.getWindowHeight() / 2;
		}

		ScreenImpl.getScreen().setOffset(scroll.getX(), scroll.getY());

		int x0 = scroll.getX() / TileImpl.TILE_SIZE;
		int x1 = (scroll.getX() + ScreenImpl.getScreen().width + TileImpl.TILE_SIZE) / TileImpl.TILE_SIZE;
		int y0 = scroll.getY() / TileImpl.TILE_SIZE;
		int y1 = (scroll.getY() + ScreenImpl.getScreen().height + (TileImpl.TILE_SIZE * 3)) / TileImpl.TILE_SIZE;

		Tile t;

		for (int y = y0; y < y1; y++) {
			for (int x = x0; x < x1; x++) {
				t = getTile(new Vector2Impl<Integer>(x, y));
				if (t.equals(TileImpl.TREE)) {
					treeCoordinates.add(new Vector2Impl<Integer>(x, y));
				}
				if (t.equals(TileImpl.TORCH)) {
					torchCoordinates.add(new Vector2Impl<Integer>(x, y));
				}
				if (!(t instanceof EmitterTile)) {
					t.render(new Vector2Impl<Integer>(x, y), this);
				}
			}
		}

		for (int y = y0 - maxRadius; y < y1 + maxRadius; y++) {
			for (int x = x0 - maxRadius; x < x1 + maxRadius; x++) {
				t = getTile(new Vector2Impl<Integer>(x, y));
				if (t instanceof EmitterTile) {
					t.render(new Vector2Impl<Integer>(x, y), this);
				}
			}
		}

		for (int i = 0; i < mobs.size(); i++) {
			mobs.get(i).renderBodies(editor);
		}
		/*for (int i = 0; i < entities.size(); i++) {
			entities.get(i).render();
		}*/
		for (int i = 0; i < mobs.size(); i++) {
			mobs.get(i).renderHeads(editor);
		}
	
		for (Vector2<Integer> c : treeCoordinates) {
			ScreenImpl.getScreen().render((c.getX() * TileImpl.TILE_SIZE) - 4, (c.getY() * TileImpl.TILE_SIZE) - 16, SpriteImpl.TREETOP, 1.0, false);
		}
		for (Vector2<Integer> c : torchCoordinates) {
			ScreenImpl.getScreen().render((c.getX() * TileImpl.TILE_SIZE), (c.getY() * TileImpl.TILE_SIZE) - 8, animSprite.getSprite(), 0.0, false);
		}
		if (player != null && player.getInput() != null) {
			ScreenImpl.getScreen().renderHud(player.getHealth(), player.getMaxHealth());
		}
		LightTile.lightTiles.clear();
		treeCoordinates.clear();
		torchCoordinates.clear();
	}

	public Player getPlayer() {
		return player;
	}

	public int getPlayerXOffset() {
		return playerXOffset;
	}

	public int getPlayerYOffset() {
		return playerYOffset;
	}

	public void setTiles(int[] tiles) {
		this.tiles = tiles;
	}
}
