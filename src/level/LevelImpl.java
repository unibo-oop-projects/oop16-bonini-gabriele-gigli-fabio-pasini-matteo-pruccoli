package level;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

import entity.Entity;
import graphics.ScreenImpl;
import level.tile.EmitterTile;
import level.tile.Tile;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

public class LevelImpl {

	private int width, height;
	private int[] tiles;
	private int time = 0;
	public static int brightness = 0;
	public static final int maxBrightness = 210;
	private boolean day;
	public List<Entity> entities = new ArrayList<>();
	public static final int DAY_DURATION = 4;
	private int maxRadius;

	public LevelImpl(String path) {
		BufferedImage image;
		try {
			image = ImageIO.read(LevelImpl.class.getResource(path));
			width = image.getWidth();
			height = image.getHeight();
			tiles = new int[width * height];
			image.getRGB(0, 0, width, height, tiles, 0, width);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		Tile t;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                t = getTile(new Vector2Impl(x, y));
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

	public Tile getTile(Vector2 position) {
		if (position.getX() < 0 || position.getY() < 0 || position.getX() >= width || position.getY() >= height) {
			return null;
		}
		for (int i = 0; i < TileImpl.getTiles().size(); i++) {
			TileImpl tile = TileImpl.getTiles().get(i);
			if (tiles[(int) position.getX() + (int) position.getY() * width] == tile.levelColor) {
				return tile;
			}
		}

		return null;

	}

	public void update() {
		if (time++ >= Integer.MAX_VALUE - 1) {
			time = 0;
		}

		if (time % DAY_DURATION == 0) {
			time();
		}

		for (int i = 0; i < entities.size(); i++) {
			entities.get(i).update();
		}

		remove();

		for (Tile t : TileImpl.getTiles()) {
			t.update();
		}
	}

	private void time() {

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

	public void add(Entity e) {
		e.init(this);
		entities.add(e);
	}

	private void remove() {
		for (int i = 0; i < entities.size(); i++) {
			if (entities.get(i).isRemoved()) {
				entities.remove(i);
			}
		}
	}

	public void render(int xScroll, int yScroll) {

		if (xScroll < 0) {
			xScroll = 0;
		}
		if (xScroll > ((width * Tile.TILE_SIZE) - ScreenImpl.getScreen().width)) {

			xScroll = ((width * Tile.TILE_SIZE) - ScreenImpl.getScreen().width);
		}
		if (yScroll < 0) {

			yScroll = 0;
		}
		if (yScroll > ((height * Tile.TILE_SIZE) - ScreenImpl.getScreen().height)) {

			yScroll = ((height * Tile.TILE_SIZE) - ScreenImpl.getScreen().height);
		}

		ScreenImpl.getScreen().setOffset(xScroll, yScroll);

		int x0 = xScroll / Tile.TILE_SIZE;
		int x1 = (xScroll + ScreenImpl.getScreen().width + Tile.TILE_SIZE) / Tile.TILE_SIZE;
		int y0 = yScroll / Tile.TILE_SIZE;
		int y1 = (yScroll + ScreenImpl.getScreen().height + Tile.TILE_SIZE) / Tile.TILE_SIZE;

		Tile t;

		for (int y = y0; y < y1; y++) {
			for (int x = x0; x < x1; x++) {
				t = getTile(new Vector2Impl(x, y));
				t.render(new Vector2Impl(x, y));
			}
		}
		
		for (int y = y0 - maxRadius; y < y1 + maxRadius; y++) {
            for (int x = x0 - maxRadius; x < x1 + maxRadius; x++) {
                t = getTile(new Vector2Impl(x, y));
                if (t instanceof EmitterTile) {
                    t.render(new Vector2Impl(x, y));
                }
            }
        }

		for (int i = 0; i < entities.size(); i++) {
			entities.get(i).renderBodies();
		}
		for (int i = 0; i < entities.size(); i++) {
			entities.get(i).render();
		}
		for (int i = 0; i < entities.size(); i++) {
			entities.get(i).renderHeads();
		}
	}
}
