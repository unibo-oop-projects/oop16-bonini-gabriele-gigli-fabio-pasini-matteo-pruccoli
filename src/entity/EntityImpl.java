package entity;

import java.awt.Rectangle;
import java.util.List;

import entity.mob.Mob;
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

    public EntityImpl() {
    }

    public EntityImpl(final Vector2<Integer> position) {
        this.position = new Vector2Impl<Integer>(position);
    }

    public void update() {
        hitbox.setLocation(position.getX(), position.getY());
    }

    @Override
    public void setRemove() {
        removed = true;
    }

    @Override
    public Vector2<Integer> getPosition() {
        return new Vector2Impl<Integer>(this.position);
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
    public void init(Level level) {
        this.level = level;

    }

    @Override
    public boolean tileCollision(Vector2<Integer> movement) {
        /* se x < 0 direzione ovest */
        if (movement.getX() < 0) {
            for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
                if (isSolidTile((int) (movement.getX() + hitbox.getMinX()), (int) movement.getY() + y)) {
                    return true;
                }
            }
        } else if (movement.getX() > 0) {
            for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
                if (isSolidTile((int) (movement.getX() + hitbox.getMaxX()), (int) movement.getY() + y)) {
                    return true;
                }
            }
        }
        /* se y > 0 direzione nord */
        if (movement.getY() > 0) {
            for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
                if (isSolidTile((int) movement.getX() + x, (int) (movement.getY() + hitbox.getMaxY()))) {
                    return true;
                }
            }
        } else if (movement.getY() < 0) {
            for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
                if (isSolidTile((int) movement.getX() + x, (int) (movement.getY() + hitbox.getMinY()))) {
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * position è la posizione in cui si sposterà l'entità, la posizione va
     * divisa per la grandezza della tile per capire in quale tile si troverà
     */
    protected boolean isSolidTile(int positionX, int positionY) {
        Tile newTile = level.getTile(new Vector2Impl<Integer>(Math.floorDiv(positionX, TileImpl.TILE_SIZE),
                Math.floorDiv(positionY, TileImpl.TILE_SIZE)));
        return newTile.isSolid();
    }

    @Override
    public Mob mobCollision(final Vector2<Integer> movement, final boolean projectile) {

        List<Mob> mobs = level.getMobs(this, 20);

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

    protected boolean isSolidTile(final Vector2<Integer> position, final Vector2<Integer> movement) {
        Tile newTile = level
                .getTile(new Vector2Impl<Integer>(Math.floorDiv(position.getX() + movement.getX(), TileImpl.TILE_SIZE),
                        Math.floorDiv(position.getY() + movement.getY(), TileImpl.TILE_SIZE)));

        if (newTile.isSolid()) {
            return true;
        }

        return false;
    }
    
    public Rectangle getHitbox(){
        return hitbox;
    }
}
