package entity.mob;

import java.util.List;

import graphics.SpriteImpl;
import util.Node;
import util.Vector2;

public interface Mob {

	void move(Vector2<Integer> movement, boolean knockback);

	void update();

	void renderBodies(boolean editor);

	void renderHeads(boolean editor);

	SpriteImpl getAnimationSprite();

	List<Node> findPath(Vector2<Integer> start, Vector2<Integer> goal);

	int getRenderXOffset();

	int getHealth();

	void setHealth(int health);

	void setDamaged(boolean isDamaged);

	void setDamagedTimer(int timer);

	Vector2<Integer> tileCoordinate(Vector2<Integer> position, Vector2<Integer> offset);

}