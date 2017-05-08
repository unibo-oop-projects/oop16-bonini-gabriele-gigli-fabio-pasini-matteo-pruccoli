package level;

import java.util.List;

import entity.Entity;
import entity.mob.MobImpl;
import entity.Player;
import entity.projectile.Projectile;
import level.tile.Tile;
import util.Vector2;

public interface Level {

	void addMobs();

	void findMaxRadius();

	int getWidth();

	int getHeight();

	Tile getTile(Vector2<Integer> position);

	int getTile2(Vector2<Integer> position, Vector2<Integer> offset);

	double getLightIntensity(Vector2<Integer> position, MobImpl m);

	void update(int fixedLuminosity);

	void add(Entity e);

	List<MobImpl> getMobs(MobImpl e, int radius);

	List<MobImpl> getMobsProjectile(Projectile e, int radius);

	void render(Vector2<Integer> scroll);

	Player getPlayer();

	List<Projectile> getProjectiles();

	int getPlayerXOffset();

	int getPlayerYOffset();

	void setTiles(int[] tiles);
	
	void setDamage(int damage);

}