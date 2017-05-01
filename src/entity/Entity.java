package entity;

import entity.mob.Mob;
import graphics.Sprite;
import level.Level;
import util.Vector2;

public interface Entity {

	void update();

	void render();

	void remove();

	Vector2<Integer> getPosition();

	Sprite getSprite();

	boolean isRemoved();

	void init(Level level);

	boolean tileCollision(Vector2<Integer> movement);

	Mob mobCollision(Vector2<Integer> movement, boolean projectile);

}