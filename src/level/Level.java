package level;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import level.tile.TileImpl;
import level.tile.Tile;
import util.Vector2;

public class Level {

    private int width, height;
    private int[] tiles;

    public Level(String path) {
        BufferedImage image;
        try {
            image = ImageIO.read(Level.class.getResource(path));
            width = image.getWidth();
            height = image.getHeight();
            tiles = new int[width * height];
            image.getRGB(0, 0, width, height, tiles, 0, width);
        } catch (IOException e) {
            e.printStackTrace();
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
        for (Tile t : TileImpl.getTiles()) {
            t.update();
        }
    }

    public void render(int xScroll, int yScroll) {

    }
}
