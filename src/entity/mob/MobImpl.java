package entity.mob;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import entity.EntityImpl;
import entity.Player;
import entity.items.Item;
import entity.projectile.Projectile;
import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.tile.SandTile;
import level.tile.TileImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public abstract class MobImpl extends EntityImpl implements Mob {

    private boolean walking = false;
    private boolean swimming = false;
    private boolean attacking = false;
    private boolean damaged = false;
    private final String name;
    private final int levelColor;
    private boolean canSwim;
    private int renderXOffset;
    private int time = 0;
    private int health = 100;
    private int damage = 10;
    private Vector2<Integer> movement = new Vector2Impl<>(0, 0);
    private int hitTimer;
    private int timer;
    private int damagedTimer;
    private AnimatedSprite animation;

    private List<List<AnimatedSprite>> animations = new ArrayList<List<AnimatedSprite>>();
    private int skin;

    /**
     * . enum per la direzione
     */
    protected enum Direction {
        /**
         * . direzione su
         */
        UP,
        /**
         * . direzione giu
         */
        DOWN,
        /**
         * . direzione sinistra
         */
        LEFT,
        /**
         * . direzione destra
         */
        RIGHT;
    }

    private Direction dir = Direction.DOWN;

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
        SoundImpl.DAMAGEZOMBI.play(false);
    }

    @Override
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

        // se non c'è collisione con oggetti o mob, ti sposti
        if (!tileCollision(pos) && mobCollision(pos, false) == null && itemCollision(pos) == null) {
            position.setX(position.getX() + pos.getX());
            position.setY(position.getY() + pos.getY());
        }
    }

    /**
     * . update del mob
     */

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
            SoundImpl.DEAD.play(false);
            setRemove();
        }
        if (level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, 0))) instanceof SandTile) {
            level.addSandStep(tileCoordinate(
                    new Vector2Impl<Integer>(position.getX() + renderXOffset,
                            position.getY() + (int) sprite.getDimension().getHeight() / 2),
                    new Vector2Impl<Integer>(0, 0)));
        }
    }

    @Override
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

    @Override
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

    /**
     * . collisione tra il mob e oggetti
     * 
     * @param movement
     *            posizione
     * @return l'oggetto con cui si scontra
     */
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

    @Override

    public abstract Sprite getAnimationSprite();

    private boolean hit(Mob m) {
        if (dir == Direction.UP && m.getPosition().getY() < position.getY()
                && position.getX() < m.getPosition().getX() + 4 && position.getX() > m.getPosition().getX() - 12) {

            damage(new Vector2Impl<Integer>(0, -3), m);
            return true;
        }
        if (dir == Direction.DOWN && m.getPosition().getY() > position.getY()
                && position.getX() < m.getPosition().getX() + 12 && position.getX() > m.getPosition().getX() - 4) {
            damage(new Vector2Impl<Integer>(0, 3), m);
            return true;
        }
        if (dir == Direction.LEFT && m.getPosition().getX() < position.getX()
                && position.getY() < m.getPosition().getY() + 5 && position.getY() > m.getPosition().getY() - 2) {
            damage(new Vector2Impl<Integer>(-3, 0), m);
            return true;
        }
        if (dir == Direction.RIGHT && m.getPosition().getX() > position.getX()
                && position.getY() < m.getPosition().getY() + 2 && position.getY() > m.getPosition().getY() - 5) {
            damage(new Vector2Impl<Integer>(3, 0), m);
            return true;
        }
        return false;
    }

    /**
     * funzione che controlla se un mob � nella giusta posizione per colpirne un
     * altro
     * 
     * @return
     */
    protected boolean attack() {
        List<Mob> mobs = level.getMobs(this, 20);
        if (this instanceof Player) {
            for (Mob e : mobs) {
                if (hit(e)) {
                    return true;
                }
            }
        } else {
            if (hit(level.getPlayer())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 
     * @param position
     *            del mob
     * @param offset
     *            offset
     * @return le coordinate della tile
     */

    public Vector2<Integer> tileCoordinate(final Vector2<Integer> position, final Vector2<Integer> offset) {
        return new Vector2Impl<Integer>((position.getX() / TileImpl.TILE_SIZE) + offset.getX(),
                (position.getY() / TileImpl.TILE_SIZE) + offset.getY());
    }

    /**
     * 
     * @param projectile
     *            proiettile che spara
     */
    protected void shoot(Projectile projectile) {
        Projectile p = projectile;
        level.add(p);
    }

    /**
     * 
     * @param xrender
     *            setter del renderx
     */
    public int getRenderXOffset() {
        return renderXOffset;
    }

    public void setRenderXOffset(int offset) {
        renderXOffset = offset;
    }

    @Override
    public int getHealth() {
        return health;
    }

    /**
     * 
     * @return il danno corpo a corpo del mob
     */

    public int getDamage() {
        return damage;
    }

    @Override
    public void setHealth(final int health) {
        this.health = health;
    }

    @Override
    public void setDamagedTimer(final int timer) {
        damagedTimer = timer;
    }

    @Override
    public void setDamage(final int danno) {
        damage = danno;
    }

    @Override
    public void setSkin(final int skin) {
        this.skin = skin;
    }

    @Override
    public int getSkin() {
        return skin;
    }

    /**
     * 
     * @param iswalking
     *            setta se sta camminando
     */
    public void setWalking(final boolean iswalking) {
        this.walking = iswalking;
    }

    /**
     * 
     * @return ritorna se sta camminando
     */
    protected Boolean getWalking() {
        return this.walking;
    }

    /**
     * 
     * @return ritorna se sta nuotando
     */
    public Boolean getSwimming() {
        return this.swimming;
    }

    /**
     * 
     * @param isswimming
     *            setta se sta nuotando
     */
    public void setSwimming(final boolean isswimming) {
        this.swimming = isswimming;
    }

    /**
     * 
     * @return ritorna se sta attaccando
     */
    protected Boolean getAttacking() {
        return this.attacking;
    }

    /**
     * 
     * @param isattacking
     *            setta se sta attaccando
     */
    public void setAttacking(final boolean isattacking) {
        this.attacking = isattacking;
    }

    /**
     * 
     * @return ritorna se danneggiato
     */
    public Boolean getDamaged() {
        return this.damaged;
    }

    /**
     * @param isdamaged
     *            setta se danneggiato
     */
    public void setDamaged(final boolean isdamaged) {
        this.damaged = isdamaged;
    }

    /**
     * 
     * @return ritorna il nome del mob
     */
    public String getName() {
        return this.name;
    }

    /**
     * 
     * @return ritorna il levelColor
     */
    public int getLevelColor() {
        return this.levelColor;
    }

    /**
     * 
     * @return il time
     */
    public int getTime() {
        return this.time;
    }

    /**
     * 
     * @return hit timer
     */
    public int getHitTimer() {
        return this.hitTimer;
    }

    /**
     * 
     * @return timer
     */
    public int getTimer() {
        return this.timer;
    }

    /**
     * 
     * @param direction
     *            setta la direzione
     */
    public void setDirection(final Direction direction) {
        this.dir = direction;
    }

    /**
     * .
     * 
     * @return direzione
     */
    protected Direction getDirection() {
        return dir;
    }

    /**
     * 
     * @return vector integer di movement
     */
    protected Vector2<Integer> getMovement() {
        return movement;
    }

    /**
     * 
     * @param settertimer
     *            setter del timer
     */
    protected void setTimer(final int settertimer) {
        timer = settertimer;
    }

    /**
     * 
     * @param setterhittimer
     *            setter dell hit timer
     */
    protected void setHitTimer(final int setterhittimer) {
        hitTimer = setterhittimer;
    }

    protected boolean isCanSwim() {
        return canSwim;
    }

    protected void setCanSwim(boolean canSwim) {
        this.canSwim = canSwim;
    }

    protected AnimatedSprite getAnimation() {
        return animation;
    }

    protected void setAnimation(AnimatedSprite animation) {
        this.animation = animation;
    }

    protected List<List<AnimatedSprite>> getAnimations() {
        return animations;
    }

    protected void setAnimations(List<List<AnimatedSprite>> animations) {
        this.animations = animations;
    }

}
