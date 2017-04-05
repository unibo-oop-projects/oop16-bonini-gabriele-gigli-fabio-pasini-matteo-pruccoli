package level;

import entity.Entity;
import level.tile.Tile;
import util.Vector2;

public interface Level {

	int getWidth();

	int getHeight();

	Tile getTile(Vector2 position);

	void update();

	void add(Entity e);

	void render(int xScroll, int yScroll);

}