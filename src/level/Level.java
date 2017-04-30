package level;

import java.util.List;

import entity.Entity;
import entity.Player;
import entity.mob.Mob;
import level.tile.Tile;
import util.Vector2;

public interface Level {

	void addMobs();

	void findMaxRadius();

	int getWidth();

	int getHeight();

	Tile getTile(Vector2<Integer> position);

	int getTile2(Vector2<Integer> position, Vector2<Integer> offset);

	double getLightIntensity(Vector2<Integer> position, Mob m);

	void update(int fixedLuminosity);

	void add(Entity e);

	List<Mob> getMobs(Mob e, int radius);

	void render(Vector2<Integer> scroll);

	Player getPlayer();

	int getPlayerXOffset();

	int getPlayerYOffset();

	void setTiles(int[] tiles);

}