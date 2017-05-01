package entity;

import java.awt.Rectangle;
import java.util.List;

import entity.mob.Mob;
import entity.mob.MobImpl;
import entity.projectile.Projectile;
import graphics.Sprite;
import level.Level;
import level.tile.Tile;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

public abstract class EntityImpl implements Entity {

	protected Sprite sprite;
	protected Vector2<Integer> position;
	private boolean removed;
	protected Level level;
	protected Rectangle hitbox;

	protected Vector2<Integer> hitboxOffset = new Vector2Impl<Integer>(0, 0);

	public EntityImpl() {

	}

	public EntityImpl(final Vector2<Integer> position) {
		this.position = new Vector2Impl<Integer>(position);
	}

	public void update() {

	}

	public void render() {

	}

	public void remove() {
		removed = true;
	}

	public Vector2<Integer> getPosition() {
		return new Vector2Impl<Integer>(position);
	}

	public Sprite getSprite() {
		return sprite;
	}

	public boolean isRemoved() {
		return removed;
	}

	public void init(final Level level) {
		this.level = level;
	}

	public boolean tileCollision(final Vector2<Integer> movement) {

		if (movement.getX() < 0) {
			for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
				if (isSolidTile(new Vector2Impl<Integer>((int) hitbox.getMinX(), y), new Vector2Impl<Integer>(movement.getX(), movement.getY()))) {
					return true;
				}
			}
		} else if (movement.getX() > 0) {
			for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
				if (isSolidTile(new Vector2Impl<Integer>((int) hitbox.getMaxX(), y), new Vector2Impl<Integer>(movement.getX(), movement.getY()))) {
					return true;
				}
			}
		}
		if (movement.getY() > 0) {
			for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
				if (isSolidTile(new Vector2Impl<Integer>(x, (int) hitbox.getMaxY()), new Vector2Impl<Integer>(movement.getX(), movement.getY()))) {
					return true;
				}
			}
		} else if (movement.getY() < 0) {
			for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
				if (isSolidTile(new Vector2Impl<Integer>(x, (int) hitbox.getMinY()), new Vector2Impl<Integer>(movement.getX(), movement.getY()))) {
					return true;
				}
			}
		}
		return false;
	}

	public Mob mobCollision(final Vector2<Integer> movement, final boolean projectile) {

		List<MobImpl> mobs = null;
		if (projectile) {
			mobs = level.getMobsProjectile((Projectile) this, 20);
		} else {
			mobs = level.getMobs((MobImpl) this, 20);
		}
		Rectangle nextHitbox = new Rectangle((int) hitbox.getMinX() + movement.getX(), (int) hitbox.getMinY() + movement.getY(), hitbox.width, hitbox.height);

		for (MobImpl e : mobs) {
			if (movement.getX() < 0) {
				if (nextHitbox.intersectsLine(e.hitbox.getMaxX(), e.hitbox.getMinY(), e.hitbox.getMaxX(), e.hitbox.getMaxY())) {
					return e;
				}
			}
			if (movement.getX() > 0) {
				if (nextHitbox.intersectsLine(e.hitbox.getMinX(), e.hitbox.getMinY(), e.hitbox.getMinX(), e.hitbox.getMaxY())) {
					return e;
				}
			}
			if (movement.getY() > 0) {
				if (nextHitbox.intersectsLine(e.hitbox.getMinX(), e.hitbox.getMinY(), e.hitbox.getMaxX(), e.hitbox.getMinY())) {
					return e;
				}
			}
			if (movement.getY() < 0) {
				if (nextHitbox.intersectsLine(e.hitbox.getMinX(), e.hitbox.getMaxY(), e.hitbox.getMaxX(), e.hitbox.getMaxY())) {
					return e;
				}
			}
		}

		return null;
	}

	protected boolean isSolidTile(final Vector2<Integer> position, final Vector2<Integer> movement) {
		Tile newTile = level.getTile(new Vector2Impl<Integer>(Math.floorDiv(position.getX() + movement.getX(), TileImpl.TILE_SIZE), Math.floorDiv(position.getY() + movement.getY(), TileImpl.TILE_SIZE)));

		if (newTile.isSolid()) {
			return true;
		}

		return false;
	}
}
