package level;

import entity.Entity;
import entity.mob.Mob;
import level.tile.Tile;
import util.Vector2;

public interface Level {

	int getWidth();

	int getHeight();

	Tile getTile(Vector2 position);

	void update();

	void add(Entity e);
	
	void remove();
	
	double getLightIntensity(Vector2 position, Mob m);

	void render(int xScroll, int yScroll);

}