package entity.mob;

import java.awt.Rectangle;
import java.util.List;

import graphics.AnimatedSprite;
import graphics.SpriteImpl;
import graphics.SpriteSheetImpl;
import level.tile.TileImpl;
import util.Node;
import util.Vector2;
import util.Vector2Impl;

public class Enemy extends MobImpl {

	public static final AnimatedSprite DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_DOWN);
	private static final AnimatedSprite UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_UP);
	private static final AnimatedSprite LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_LEFT);
	private static final AnimatedSprite RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_RIGHT);
	private static final AnimatedSprite ATTACK_DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_DOWN);
	private static final AnimatedSprite ATTACK_UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_UP);
	private static final AnimatedSprite ATTACK_LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_LEFT);
	private static final AnimatedSprite ATTACK_RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_RIGHT);
	private static final AnimatedSprite ATTACK_MOVING_DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_DOWN);
	private static final AnimatedSprite ATTACK_MOVING_UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_UP);
	private static final AnimatedSprite ATTACK_MOVING_LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_LEFT);
	private static final AnimatedSprite ATTACK_MOVING_RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_RIGHT);

	private AnimatedSprite animSprite = DOWN;
	private int n = 0;
	private List<Node> path = null;

	public Enemy(final Vector2<Integer> position) {
		super(position, false, -1, null);
		hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 6, 6);
		sprite = animSprite.getSprite();
		renderXOffset = sprite.getDimension().getX() / 4;
		renderXOffsetEditor = sprite.getDimension().getX() / 4;
	}

	public Enemy(final int levelColor, final String name) {
		super(new Vector2Impl<Integer>(0, 0), false, levelColor, name);
		hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 6, 6);
		sprite = animSprite.getSprite();
		renderXOffset = sprite.getDimension().getX() / 4;
		renderXOffsetEditor = sprite.getDimension().getX() / 4;
	}

	public void update() {
		if (level.getPlayer() != null && level.getPlayer().getInput() != null) {
			if (walking || attacking) {
				animSprite.update();
				if (attacking && animSprite.getCount() == 1) {
					animSprite.resetCount();
					attacking = false;
					if (dir == Direction.UP) {
						animSprite = UP;
					}
					if (dir == Direction.DOWN) {
						animSprite = DOWN;
					}
					if (dir == Direction.LEFT) {
						animSprite = LEFT;
					}
					if (dir == Direction.RIGHT) {
						animSprite = RIGHT;
					}
				}
			} else {
				animSprite.setFrame(0);
			}

			Vector2<Integer> movement = new Vector2Impl<>(0, 0);

			Vector2<Integer> start = tileCoordinate(position, new Vector2Impl<Integer>(0, 0));
			Vector2<Integer> destination = tileCoordinate(level.getPlayer().getPosition(), new Vector2Impl<Integer>(0, 0));
			double distance = Vector2Impl.getDistance(position, level.getPlayer().getPosition());
			if (time % 3 == 0) {
				if (distance <= 200 && distance >= 15 && !level.getPlayer().swimming) {
					path = findPath(start, destination);
				} else {
					path = null;
				}
			}

			if (path != null && path.size() > 0) {
				Node step = path.get(path.size() - 1);
				if (position.getY() < step.tile.getY() * TileImpl.TILE_SIZE) {
					animSprite = DOWN;
					if (attacking) {
						animSprite = ATTACK_MOVING_DOWN;
					}
					movement.setY(movement.getX() + (time & 1));
				}
				if (position.getY() > step.tile.getY() * TileImpl.TILE_SIZE) {
					animSprite = UP;
					if (attacking) {
						animSprite = ATTACK_MOVING_UP;
					}
					movement.setY(movement.getY() - (time & 1));
				}
				if (position.getX() < step.tile.getX() * TileImpl.TILE_SIZE) {
					animSprite = RIGHT;
					if (attacking) {
						animSprite = ATTACK_MOVING_RIGHT;
					}
					movement.setX(movement.getX() + (time & 1));
				}
				if (position.getX() > step.tile.getX() * TileImpl.TILE_SIZE) {
					animSprite = LEFT;
					if (attacking) {
						animSprite = ATTACK_MOVING_LEFT;
					}
					movement.setX(movement.getX() - (time & 1));
				}
			} else if (distance >= 15) {
				if (time % 60 == 0) {
					n = random.nextInt(6);
				}

				if (n <= 3) {
					if (n == 0 && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, 1))).isSolid() && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, 1))).isSwimmable()) {
						animSprite = DOWN;
						movement.setY(movement.getX() + (time & 1));
					}
					if (n == 1 && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, -1))).isSolid() && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, -1))).isSwimmable()) {
						animSprite = UP;
						movement.setY(movement.getX() - (time & 1));
					}
					if (n == 2 && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(1, 0))).isSolid() && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(1, 0))).isSwimmable()) {
						animSprite = RIGHT;
						movement.setX(movement.getX() + (time & 1));
					}
					if (n == 3 && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(-1, 0))).isSolid() && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(-1, 0))).isSwimmable()) {
						animSprite = LEFT;
						movement.setX(movement.getX() - (time & 1));
					}
				}
			} else {
				if (timer <= 0) {
					attacking = true;
					timer = 60;
					if (dir == Direction.UP && attacking && !walking) {
						animSprite = ATTACK_UP;
					}
					if (dir == Direction.DOWN && attacking && !walking) {
						animSprite = ATTACK_DOWN;
					}
					if (dir == Direction.LEFT && attacking && !walking) {
						animSprite = ATTACK_LEFT;
					}
					if (dir == Direction.RIGHT && attacking && !walking) {
						animSprite = ATTACK_RIGHT;
					}
					if (!attack()) {
						if (level.getPlayer().getPosition().getY() < position.getY()) {
							dir = Direction.UP;
							movement.setY(movement.getY() - 1);
						} else if (level.getPlayer().getPosition().getY() > position.getY()) {
							dir = Direction.DOWN;
							movement.setY(movement.getY() + 1);
						}
						if (level.getPlayer().getPosition().getX() < position.getX()) {
							dir = Direction.LEFT;
							movement.setX(movement.getX() - 1);
						} else if (level.getPlayer().getPosition().getX() > position.getX()) {
							dir = Direction.RIGHT;
							movement.setX(movement.getX() + 1);
						}
					}
				}
			}

			super.update();
			hitbox.setLocation(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY());

			if (movement.getX() != 0 || movement.getY() != 0) {
				move(movement, false);
				walking = true;
			} else if ((time & 1) == 0)
				walking = false;

		}
	}

	public SpriteImpl getAnimationSprite() {
		return animSprite.getSprite();
	}

}
