package entity.mob;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import entity.EntityImpl;
import entity.projectile.NormalProjectile;
import entity.projectile.Projectile;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.tile.Tile;
import level.tile.TileImpl;
import util.Node;
import util.Vector2;
import util.Vector2Impl;

public abstract class MobImpl extends EntityImpl implements Mob {

	protected boolean walking = false;
	protected boolean swimming = false;
	protected boolean attacking = false;
	protected boolean damaged = false;
	public final String name;
	public final int levelColor;
	protected boolean canSwim;
	protected int renderXOffset;
	protected int renderXOffsetEditor;
	protected Random random = new Random();
	protected int time = 0;
	protected int health = 100;
	public static final MobImpl[] ENEMIES = new MobImpl[] { new Player(0xFF00FF7B, "Player"), new Enemy(0xFFFF0000, "Enemy") };

	protected int timer;
	private int damagedTimer;

	protected enum Direction {
		UP, DOWN, LEFT, RIGHT;
	}

	protected Direction dir = Direction.DOWN;

	public MobImpl(final Vector2<Integer> position, final boolean canSwim, final int levelColor, final String name) {
		super(position);
		this.name = name;
		this.levelColor = levelColor;
		this.canSwim = canSwim;
	}

	public void move(final Vector2<Integer> movement, final boolean knockback) {
		if (movement.getX() != 0 && movement.getY() != 0) {
			move(new Vector2Impl<Integer>(movement.getX(), 0), false);
			move(new Vector2Impl<Integer>(0, movement.getY()), false);
			return;
		}

		if (!knockback) {
			if (movement.getX() > 0) {
				dir = Direction.RIGHT;
			}
			if (movement.getX() < 0) {
				dir = Direction.LEFT;
			}
			if (movement.getY() > 0) {
				dir = Direction.DOWN;
			}
			if (movement.getY() < 0) {
				dir = Direction.UP;
			}
		}

		if (!tileCollision(movement) && mobCollision(movement, false) == null) {
			position.setX(position.getX() + movement.getX());
			position.setY(position.getY() + movement.getY());
		}
	}

	public void update() {
		time++;
		timer--;
		damagedTimer--;
		if (damagedTimer == 0) {
			damaged = false;
		}
		if (health <= 0) {
			remove();
		}
	}

	public void renderBodies(final boolean editor) {
		SpriteImpl animationSprite = getAnimationSprite();
		sprite = SpriteImpl.spriteFromSprite(new Vector2Impl<Integer>(animationSprite.getDimension().getX(), animationSprite.getDimension().getY() / 2), new Vector2Impl<Integer>(0, 1), animationSprite);
		double light = level.getLightIntensity(position, this);
		if (light != -1) {
			if (damaged) {
				ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - (editor ? renderXOffsetEditor : renderXOffset), position.getY()), sprite, light, true);
			} else {
				ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - (editor ? renderXOffsetEditor : renderXOffset), position.getY()), sprite, light, false);
			}
		} else {
			if (damaged) {
				ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - (editor ? renderXOffsetEditor : renderXOffset), position.getY()), sprite, 1.0, true);
			} else {
				ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - (editor ? renderXOffsetEditor : renderXOffset), position.getY()), sprite, 1.0, false);
			}
		}
	}

	public void renderHeads(final boolean editor) {
		SpriteImpl animationSprite = getAnimationSprite();
		sprite = SpriteImpl.spriteFromSprite(new Vector2Impl<Integer>(animationSprite.getDimension().getX(), animationSprite.getDimension().getY() / 2), new Vector2Impl<Integer>(0, 0), animationSprite);
		double light = level.getLightIntensity(position, this);
		if (light != -1) {
			if (damaged) {
				ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - (editor ? renderXOffsetEditor : renderXOffset), position.getY() - (sprite.getDimension().getY())), sprite, light, true);
			} else {
				ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - (editor ? renderXOffsetEditor : renderXOffset), position.getY() - (sprite.getDimension().getY())), sprite, light, false);
			}
		} else {
			if (damaged) {
				ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - (editor ? renderXOffsetEditor : renderXOffset), position.getY() - (sprite.getDimension().getY())), sprite, 1.0, true);
			} else {
				ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - (editor ? renderXOffsetEditor : renderXOffset), position.getY() - (sprite.getDimension().getY())), sprite, 1.0, false);
			}
		}
	}

	protected boolean isSolidTile(final Vector2<Integer> position, final Vector2<Integer> movement) {
		Tile newTile = level.getTile(new Vector2Impl<Integer>(Math.floorDiv(position.getX() + movement.getX(), TileImpl.TILE_SIZE), Math.floorDiv(position.getY() + movement.getY(), TileImpl.TILE_SIZE)));

		if (newTile.isSolid() || (!canSwim && newTile.isSwimmable())) {
			return true;
		}

		return false;
	}

	public abstract SpriteImpl getAnimationSprite();

	protected boolean attack() {
		List<MobImpl> mobs = level.getMobs(this, 20);

		for (MobImpl e : mobs) {
			if (dir == Direction.UP && e.position.getY() < position.getY() && position.getX() < e.getPosition().getX() + 4 && position.getX() > e.getPosition().getX() - 12) {
				e.move(new Vector2Impl<Integer>(0, -3), true);
				e.health -= random.nextInt(3) + 1;
				e.damaged = true;
				e.damagedTimer = 10;
				return true;
			}
			if (dir == Direction.DOWN && e.position.getY() > position.getY() && position.getX() < e.getPosition().getX() + 12 && position.getX() > e.getPosition().getX() - 4) {
				e.move(new Vector2Impl<Integer>(0, 3), true);
				e.health -= random.nextInt(3) + 1;
				e.damaged = true;
				e.damagedTimer = 10;
				return true;
			}
			if (dir == Direction.LEFT && e.position.getX() < position.getX() && position.getY() < e.getPosition().getY() + 5 && position.getY() > e.getPosition().getY() - 2) {
				e.move(new Vector2Impl<Integer>(-3, 0), true);
				e.health -= random.nextInt(3) + 1;
				e.damaged = true;
				e.damagedTimer = 10;
				return true;
			}
			if (dir == Direction.RIGHT && e.position.getX() > position.getX() && position.getY() < e.getPosition().getY() + 2 && position.getY() > e.getPosition().getY() - 5) {
				e.move(new Vector2Impl<Integer>(3, 0), true);
				e.health -= random.nextInt(3) + 1;
				e.damaged = true;
				e.damagedTimer = 10;
				return true;
			}
		}
		return false;

	}

	protected void shoot(final Vector2<Integer> position,final double dir) {
		Projectile p = new NormalProjectile(position, dir);
		level.add(p);
	}

	List<Integer> indices = Arrays.asList(1, 5, 7, 3, 2, 8, 6, 0);

	public List<Node> findPath(final Vector2<Integer> start, final Vector2<Integer> goal) {
		List<Node> openList = new ArrayList<>();
		List<Node> closedList = new ArrayList<>();
		Node current = new Node(start, null, 0, Vector2Impl.getDistance(start, goal));
		openList.add(current);
		while (openList.size() > 0) {
			Collections.sort(openList, (Node n0, Node n1) -> n0.fCost < n1.fCost ? -1 : n0.fCost > n1.fCost ? 1 : 0);
			current = openList.get(0);
			if (current.tile.equals(goal)) {
				List<Node> path = new ArrayList<>();
				while (current.parent != null) {
					path.add(current);
					current = current.parent;
				}
				openList.clear();
				closedList.clear();
				return path;
			}
			openList.remove(current);
			closedList.add(current);
			if (closedList.size() > 1000) {
				break;
			}
			boolean[] solid = { false, false, false, false };
			Iterator<Integer> it = indices.iterator();
			while (it.hasNext()) {
				int i = it.next();
				int xi = (i % 3) - 1;
				int yi = (i / 3) - 1;

				Tile at = level.getTile(new Vector2Impl<Integer>(current.tile.getX() + xi, current.tile.getY() + yi));

				if (at == null) {
					continue;
				}

				if (at.isSolid() || at.isSwimmable()) {
					if (i == 1) {
						solid[0] = true;
					}
					if (i == 5) {
						solid[1] = true;
					}
					if (i == 7) {
						solid[2] = true;
					}
					if (i == 3) {
						solid[3] = true;
					}
					continue;
				}

				if ((i == 2 && (solid[0] || solid[1])) || (i == 8 && (solid[1] || solid[2])) || (i == 6 && (solid[2] || solid[3])) || (i == 0 && (solid[3] || solid[0]))) {
					continue;
				}

				Vector2<Integer> vect = new Vector2Impl<Integer>(current.tile.getX() + xi, current.tile.getY() + yi);
				double gCost;
				if (xi != 0 && yi != 0) {
					gCost = current.gCost + 1.414;
				} else {
					gCost = current.gCost + 1;
				}

				double hCost = Vector2Impl.getDistance(vect, goal);
				Node neighbour = new Node(vect, current, gCost, hCost);
				Node n = vecInList(closedList, vect);
				Node n1 = vecInList(openList, vect);
				if (n != null) {
					continue;
				}
				if (n1 == null) {
					openList.add(neighbour);
				} else if (gCost + hCost >= n1.fCost) {
					continue;
				} else {
					openList.remove(n1);
					openList.add(neighbour);
				}
			}

		}
		closedList.clear();
		return null;
	}

	private Node vecInList(final List<Node> list, final Vector2<Integer> vector) {
		for (Node n : list) {
			if (n.tile.equals(vector)) {
				return n;
			}
		}
		return null;
	}

	public int getRenderXOffset() {
		return renderXOffset;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(final int health) {
		this.health = health;
	}

	public void setDamaged(final boolean isDamaged) {
		damaged = isDamaged;
	}

	public void setDamagedTimer(final int timer) {
		damagedTimer = timer;
	}

	public Vector2<Integer> tileCoordinate(final Vector2<Integer> position, final Vector2<Integer> offset) {
		return new Vector2Impl<Integer>((position.getX() / TileImpl.TILE_SIZE) + offset.getX(), (position.getY() / TileImpl.TILE_SIZE) + offset.getY());
	}
}
