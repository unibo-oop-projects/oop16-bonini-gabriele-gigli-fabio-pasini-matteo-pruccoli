package level;

import java.awt.Dimension;
import java.util.List;

import entity.Entity;
import entity.Player;
import entity.items.Item;
import entity.mob.Mob;
import entity.projectile.Projectile;
import level.tile.Tile;
import util.Vector2;

public interface Level {

    void addMobs();

    void findMaxRadius();

    Tile getTile(Vector2<Integer> position);

    int getTile2(Vector2<Integer> position, Vector2<Integer> offset);

    double getLightIntensity(Vector2<Integer> position, Mob m);

    void update(int fixedLuminosity);

    void add(Entity e);

    List<Mob> getMobs(Entity e, int radius);

    List<Item> getItems(Mob e, int radius);

    void render(Vector2<Integer> scroll);

    Player getPlayer();

    List<Projectile> getProjectiles();

    int getPlayerXOffset();

    int getPlayerYOffset();

    void setTiles(int[] tiles);

    void setDamage(int damage);

    Dimension getDimension();

    void addSandStep(Vector2<Integer> position);

    public List<Vector2<Integer>> getSandSteps();

}