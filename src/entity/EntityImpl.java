package entity;

import java.awt.Rectangle;
import java.util.List;

import entity.items.Items;
import entity.mob.Mob;
import entity.mob.MobImpl;
import graphics.Sprite;
import level.Level;
import level.tile.Tile;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione dell'interfaccia entity.
 */
public abstract class EntityImpl implements Entity {

    private Sprite sprite;
    private Vector2<Integer> position;
    private boolean removed;
    private Level level;
    private Rectangle hitbox;

    /**
     * Costruttore di Entity.
     */
    public EntityImpl() {
    }

    /**
     * Costruttore di Entity con posizione.
     * 
     * @param position
     *            posizione dell' entità
     */
    public EntityImpl(final Vector2<Integer> position) {
        this.position = new Vector2Impl<Integer>(position);
    }

    @Override
    public void update() {
        hitbox.setLocation(position.getX(), position.getY());
    }

    @Override
    public void setRemove() {
        removed = true;
    }

    @Override
    public Vector2<Integer> getPosition() {
        return this.position;
    }

    @Override
    public void setPosition(final Vector2<Integer> position) {
        this.position = position;
    }

    @Override
    public Sprite getSprite() {
        return this.sprite;
    }

    @Override
    public boolean isRemoved() {
        return this.removed;
    }

    @Override
    public void init(final Level level) {
        this.level = level;

    }

    @Override
    public boolean tileCollision(final Vector2<Integer> movement) {
        /* se x < 0 direzione ovest */
        if (movement.getX() < 0) {
            for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
                if (isSolidTile(new Vector2Impl<Integer>((int) hitbox.getMinX(), y), movement)) {
                    return isSolidTile(new Vector2Impl<Integer>((int) hitbox.getMinX(), y), movement);
                }
            }
        } else if (movement.getX() > 0) {
            for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
                if (isSolidTile(new Vector2Impl<Integer>((int) hitbox.getMaxX(), y), movement)) {
                    return true;
                }
            }
        }
        /* se y > 0 direzione nord */
        if (movement.getY() > 0) {
            for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
                if (isSolidTile(new Vector2Impl<Integer>(x, (int) hitbox.getMaxY()), movement)) {
                    return true;
                }
            }
        } else if (movement.getY() < 0) {
            for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
                if (isSolidTile(new Vector2Impl<Integer>(x, (int) hitbox.getMinY()), movement)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public Mob mobCollision(final Vector2<Integer> movement, final boolean projectile) {

        final int range = 20;
        List<Mob> mobs = level.getMobs(this, range);

        Rectangle nextHitbox = new Rectangle((int) hitbox.getMinX() + movement.getX(),
                (int) hitbox.getMinY() + movement.getY(), hitbox.width, hitbox.height);

        for (Mob e : mobs) {
            if (projectile && e instanceof Player) {
                continue;
            }
            if (movement.getX() < 0) {
                if (nextHitbox.intersectsLine(e.getHitbox().getMaxX(), e.getHitbox().getMinY(), e.getHitbox().getMaxX(),
                        e.getHitbox().getMaxY())) {
                    return e;
                }
            } else if (movement.getX() > 0) {
                if (nextHitbox.intersectsLine(e.getHitbox().getMinX(), e.getHitbox().getMinY(), e.getHitbox().getMinX(),
                        e.getHitbox().getMaxY())) {
                    return e;
                }
            }
            if (movement.getY() > 0) {
                if (nextHitbox.intersectsLine(e.getHitbox().getMinX(), e.getHitbox().getMinY(), e.getHitbox().getMaxX(),
                        e.getHitbox().getMinY())) {
                    return e;
                }
            } else if (movement.getY() < 0) {
                if (nextHitbox.intersectsLine(e.getHitbox().getMinX(), e.getHitbox().getMaxY(), e.getHitbox().getMaxX(),
                        e.getHitbox().getMaxY())) {
                    return e;
                }
            }
            if (movement.getX() == 0 && movement.getY() == 0) {
                if (nextHitbox.intersects(e.getHitbox())) {
                    return e;
                }
            }
        }

        return null;
    }

    @Override
    public Items itemCollision(final Vector2<Integer> movement) {
        final int cost60 = 60;

        List<Items> items = getLevel().getItems(this, cost60);

        Rectangle nextHitbox = new Rectangle((int) getHitbox().getMinX() + movement.getX(),
                (int) getHitbox().getMinY() + movement.getY(), getHitbox().width, getHitbox().height);

        for (Items e : items) {
            if (movement.getX() < 0) {
                if (nextHitbox.intersectsLine(e.getHitbox().getMaxX(), e.getHitbox().getMinY(), e.getHitbox().getMaxX(),
                        e.getHitbox().getMaxY())) {
                    return e;
                }
            } else if (movement.getX() > 0) {
                if (nextHitbox.intersectsLine(e.getHitbox().getMinX(), e.getHitbox().getMinY(), e.getHitbox().getMinX(),
                        e.getHitbox().getMaxY())) {
                    return e;
                }
            }
            if (movement.getY() > 0) {
                if (nextHitbox.intersectsLine(e.getHitbox().getMinX(), e.getHitbox().getMinY(), e.getHitbox().getMaxX(),
                        e.getHitbox().getMinY())) {
                    return e;
                }
            } else if (movement.getY() < 0) {
                if (nextHitbox.intersectsLine(e.getHitbox().getMinX(), e.getHitbox().getMaxY(), e.getHitbox().getMaxX(),
                        e.getHitbox().getMaxY())) {
                    return e;
                }
            }
        }

        return null;
    }

    /**
     * 
     * @param position
     *            posizione dove si trova
     * @param movement
     *            coordinate dove va
     * @return se la tile è solida
     */
    protected boolean isSolidTile(final Vector2<Integer> position, final Vector2<Integer> movement) {
        Tile newTile = level
                .getTile(new Vector2Impl<Integer>(Math.floorDiv(position.getX() + movement.getX(), TileImpl.TILE_SIZE),
                        Math.floorDiv(position.getY() + movement.getY(), TileImpl.TILE_SIZE)));

        if (newTile.isSolid() || (this instanceof Mob && newTile.isSwimmable() && !((MobImpl) this).isCanSwim())) {
            return true;
        }

        return false;
    }

    @Override
    public Rectangle getHitbox() {
        return hitbox;
    }

    /**
     * @param lev
     *            setter di lever
     */
    protected void setLevel(final Level lev) {
        this.level = lev;
    }

    /**
     * @return getter di lever
     */
    protected Level getLevel() {
        return this.level;
    }

    /**
     * @param hit
     *            setter di hitbox
     */
    protected void setHitbox(final Rectangle hit) {
        this.hitbox = hit;
    }

    /**
     * @param newsprite
     *            nuova sprite
     */
    protected void setSprite(final Sprite newsprite) {
        this.sprite = newsprite;
    }
}
