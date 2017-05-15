package entity.mob;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import entity.EntityImpl;
import entity.items.Item;
import entity.projectile.Projectile;
import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.tile.SandTile;
import level.tile.Tile;
import level.tile.TileImpl;
import sound.SoundImpl;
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
    protected Random random = new Random();
    protected int time = 0;
    protected int health = 100;
    protected int damage = 10;
    protected Vector2<Integer> movement = new Vector2Impl<>(0, 0);
    protected int hitTimer;
    protected int timer;
    private int damagedTimer;
    protected AnimatedSprite animation;
    protected List<List<AnimatedSprite>> animations = new ArrayList<List<AnimatedSprite>>();
    protected int skin = 1;

    protected enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }

    protected Direction dir = Direction.DOWN;

    /**
     * . costruttore mob per il gioco
     * 
     * @param position
     *            vettore con la posizione
     * @param canSwim
     *            variabile se puo nuotare
     */
    public MobImpl(final Vector2<Integer> position, final boolean canSwim) {
        super(position);
        this.canSwim = canSwim;
        levelColor = 0;
        name = null;
    }

    /**
     * . costruttore mob per l'editor
     * 
     * @param levelColor
     *            .
     * @param name
     *            nome
     */
    public MobImpl(final int levelColor, final String name) {
        this.name = name;
        this.levelColor = levelColor;
    }

    /**
     * . funzione per il calcolo del danno a un mob
     * 
     * @param pos
     *            posizione del mob che colpisce
     * @param mob
     *            mob colpito
     */
    private void damage(final Vector2<Integer> pos, final Mob mob) {
        mob.move(pos, true);
        movement.set(0, 0);
        mob.setHealth(mob.getHealth() - damage);
        mob.setDamaged(true);
        mob.setDamagedTimer(10);
        SoundImpl.damagezombi.play(false);
    }

    public void move(final Vector2<Integer> pos, final boolean knockback) {

        // se ti muovi in diagonale, chiami move 2 volte move(x,0), move(0,y)
        if (pos.getX() != 0 && pos.getY() != 0) {
            move(new Vector2Impl<Integer>(pos.getX(), 0), false);
            move(new Vector2Impl<Integer>(0, pos.getY()), false);
            return;
        }

        if (!knockback) {
            if (pos.getX() > 0) {
                dir = Direction.RIGHT;
            }
            if (pos.getX() < 0) {
                dir = Direction.LEFT;
            }
            if (pos.getY() > 0) {
                dir = Direction.DOWN;
            }
            if (pos.getY() < 0) {
                dir = Direction.UP;
            }
        }

        // se non c'� collisione con oggetti o mob, ti sposti
        if (!tileCollision(pos) && mobCollision(pos, false) == null && itemCollision(pos) == null) {
            position.setX(position.getX() + pos.getX());
            position.setY(position.getY() + pos.getY());
        }
    }

    public void update() {
        super.update();
        time++;
        timer--;
        hitTimer--;
        damagedTimer--;
        if (damagedTimer == 0) {
            damaged = false;
        }
        if (health <= 0) {
            SoundImpl.dead.play(false);
            setRemove();
        }
        if (level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, 0))) instanceof SandTile) {
            level.addSandStep(tileCoordinate(
                    new Vector2Impl<Integer>(position.getX() + renderXOffset,
                            position.getY() + (int) sprite.getDimension().getHeight() / 2),
                    new Vector2Impl<Integer>(0, 0)));
        }
    }

    public void renderBodies(final boolean editor) {
        Sprite animationSprite = getAnimationSprite();
        sprite = SpriteImpl.spriteFromSprite(
                new Dimension((int) animationSprite.getDimension().getWidth(),
                        (int) animationSprite.getDimension().getHeight() / 2),
                new Vector2Impl<Integer>(0, 1), animationSprite);
        double light = level.getLightIntensity(this);
        if (light != -1) {
            if (damaged) {
                ScreenImpl.getScreen().render(
                        new Vector2Impl<Integer>(position.getX() - renderXOffset, position.getY()), sprite, light, true,
                        false);
            } else {
                ScreenImpl.getScreen().render(
                        new Vector2Impl<Integer>(position.getX() - renderXOffset, position.getY()), sprite, light,
                        false, false);
            }
        } else {
            if (damaged) {
                ScreenImpl.getScreen().render(
                        new Vector2Impl<Integer>(position.getX() - renderXOffset, position.getY()), sprite, 1.0, true,
                        false);
            } else {
                ScreenImpl.getScreen().render(
                        new Vector2Impl<Integer>(position.getX() - renderXOffset, position.getY()), sprite, 1.0, false,
                        false);
            }
        }
    }

    public void renderHeads(final boolean editor) {
        Sprite animationSprite = getAnimationSprite();
        sprite = SpriteImpl.spriteFromSprite(
                new Dimension((int) animationSprite.getDimension().getWidth(),
                        (int) animationSprite.getDimension().getHeight() / 2),
                new Vector2Impl<Integer>(0, 0), animationSprite);
        double light = level.getLightIntensity(this);
        if (light != -1) {
            if (damaged) {
                ScreenImpl.getScreen()
                        .render(new Vector2Impl<Integer>(position.getX() - renderXOffset,
                                position.getY() - ((int) sprite.getDimension().getHeight())), sprite, light, true,
                                false);
            } else {
                ScreenImpl.getScreen()
                        .render(new Vector2Impl<Integer>(position.getX() - renderXOffset,
                                position.getY() - ((int) sprite.getDimension().getHeight())), sprite, light, false,
                                false);
            }
        } else {
            if (damaged) {
                ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX() - renderXOffset,
                        position.getY() - ((int) sprite.getDimension().getHeight())), sprite, 1.0, true, false);
            } else {
                ScreenImpl.getScreen()
                        .render(new Vector2Impl<Integer>(position.getX() - renderXOffset,
                                position.getY() - ((int) sprite.getDimension().getHeight())), sprite, 1.0, false,
                                false);
            }
        }
    }

    protected boolean isSolidTile(final int xa, final int ya, final int x, final int y) {
        Tile newTile = level.getTile(new Vector2Impl<Integer>(Math.floorDiv(x + xa, TileImpl.TILE_SIZE),
                Math.floorDiv(y + ya, TileImpl.TILE_SIZE)));

        if (newTile.isSolid() || (!canSwim && newTile.isSwimmable())) {
            return true;
        }

        return false;
    }

    public Item itemCollision(final Vector2<Integer> movement) {

        List<Item> items = level.getItems(this, 20);

        Rectangle nextHitbox = new Rectangle((int) hitbox.getMinX() + movement.getX(),
                (int) hitbox.getMinY() + movement.getY(), hitbox.width, hitbox.height);

        for (Item e : items) {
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

    public abstract Sprite getAnimationSprite();

    /**
     * funzione che controlla se un mob � nella giusta posizione per colpirne un
     * altro
     * 
     * @return
     */
    protected boolean attack() {
        List<Mob> mobs = level.getMobs(this, 20);
        /*
         * Mob m; if((m=mobCollision(movement, false))!=null){ damage(new
         * Vector2Impl<Integer>(0,0),m); return true; }
         */

        for (Mob e : mobs) {
            if (dir == Direction.UP && e.getPosition().getY() < position.getY()
                    && position.getX() < e.getPosition().getX() + 4 && position.getX() > e.getPosition().getX() - 12) {

                damage(new Vector2Impl<Integer>(0, -3), e);
                return true;
            }
            if (dir == Direction.DOWN && e.getPosition().getY() > position.getY()
                    && position.getX() < e.getPosition().getX() + 12 && position.getX() > e.getPosition().getX() - 4) {
                damage(new Vector2Impl<Integer>(0, 3), e);
                return true;
            }
            if (dir == Direction.LEFT && e.getPosition().getX() < position.getX()
                    && position.getY() < e.getPosition().getY() + 5 && position.getY() > e.getPosition().getY() - 2) {
                damage(new Vector2Impl<Integer>(-3, 0), e);
                return true;
            }
            if (dir == Direction.RIGHT && e.getPosition().getX() > position.getX()
                    && position.getY() < e.getPosition().getY() + 2 && position.getY() > e.getPosition().getY() - 5) {
                damage(new Vector2Impl<Integer>(3, 0), e);
                return true;
            }
        }
        return false;

    }

    public Vector2<Integer> tileCoordinate(final Vector2<Integer> position, final Vector2<Integer> offset) {
        return new Vector2Impl<Integer>((position.getX() / TileImpl.TILE_SIZE) + offset.getX(),
                (position.getY() / TileImpl.TILE_SIZE) + offset.getY());
    }

    protected void shoot(Projectile projectile) {
        Projectile p = projectile;
        level.add(p);
    }

    public int getRenderXOffset() {
        return renderXOffset;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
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

    public void setDamage(final int danno) {
        damage = danno;
    }
    
    public void setSkin(final int skin) {
        this.skin = skin;
    }

}
