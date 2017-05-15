package entity;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.List;

import entity.mob.MobImpl;
import entity.projectile.NormalProjectile;
import entity.projectile.Projectile;
import entity.projectile.RedSuperProjectile;
import entity.projectile.SuperProjectile;
import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import graphics.SpriteSheetImpl;
import input.keyBoardInput.KeyBoardInput;
import input.keyBoardInput.KeyBoardInputImpl;
import input.mouseInput.MouseInputImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Classe del Player
 */
public class Player extends MobImpl {
    private KeyBoardInputImpl input;
    private int fireRate = 0;
    private int maxHealth;
    private boolean gotKey = false;
    private boolean injured = false; // HA 1 CUORE
    private boolean blooded = false; // HA 2 CUORI
    private int[] ammo = new int[2];
    private int exp = 0;
    private int nextLevel;
    private int levelPlayer = 0;

    private int dannolevelup = 5;

    private enum Animation {
        DOWN, UP, LEFT, RIGHT, SWIMMING_DOWN, SWIMMING_UP, SWIMMING_LEFT, SWIMMING_RIGHT, ATTACK_DOWN, ATTACK_UP, ATTACK_LEFT, ATTACK_RIGHT, ATTACK_MOVING_DOWN, ATTACK_MOVING_UP, ATTACK_MOVING_LEFT, ATTACK_MOVING_RIGHT;
    }

    /**
     * costruttore del player per il gioco
     * 
     * @param position
     * @param input
     */
    public Player(final Vector2<Integer> position, final KeyBoardInputImpl input) {
        super(position, true);
        this.input = input;
        nextLevel = 100;
        animations.add(AnimatedSprite.createAnimation(4,
                new Dimension[] { new Dimension(1, 4), new Dimension(1, 4), new Dimension(1, 3), new Dimension(1, 3) },
                new int[] { 5, 15, 6, 6 }, SpriteSheetImpl.PLAYER));
        animations.add(AnimatedSprite.createAnimation(4,
                new Dimension[] { new Dimension(1, 4), new Dimension(1, 4), new Dimension(1, 3), new Dimension(1, 3) },
                new int[] { 5, 15, 6, 6 }, SpriteSheetImpl.PLAYER2));
        animations.add(AnimatedSprite.createAnimation(4,
                new Dimension[] { new Dimension(1, 4), new Dimension(1, 4), new Dimension(1, 3), new Dimension(1, 3) },
                new int[] { 5, 15, 6, 6 }, SpriteSheetImpl.PLAYER3));
        animation = animations.get(skin).get(Animation.DOWN.ordinal());
        hitbox = new Rectangle(position.getX(), position.getY(), 8, 8);
        sprite = animation.getSprite();
        renderXOffset = (int) sprite.getDimension().getWidth() / 4;
        maxHealth = health;
        setDamage(20);
        setAmmo(40, 15);
    }

    /**
     * costruttore del player per l' editor
     * 
     * @param levelColor
     * @param name
     */
    public Player(final int levelColor, final String name) {
        super(levelColor, name);
    }

    /**
     * controlla cosa deve fare il player in base all'input dato e alla tile in
     * cui si trova
     */
    public void update() {

        if (injured)
            SpriteImpl.HEART.update();
        SpriteImpl.BLOOD.update();

        if (skin == 1) {
            if (!blooded && this.getHealth() <= 29) { // 2 CUORI
                blooded = true;
                this.setSkin(2);
            } else if (blooded && this.getHealth() > 29) {
                this.setSkin(0);
            }
        }

        if (!injured && this.getHealth() <= 19) { // 1 CUORE
            injured = true;
            SoundImpl.background.stop();
            SoundImpl.heart.play(true);
        } else if (injured && this.getHealth() > 19) {

            SoundImpl.heart.stop();
            SoundImpl.background.play(true);
            if (injured) {
                SpriteImpl.HEART.setFrame(0);
                injured = false;
            }
        }

        if (level
                .getTile(tileCoordinate(
                        new Vector2Impl<Integer>(position.getX() + renderXOffset,
                                position.getY() + (int) sprite.getDimension().getHeight() / 2),
                        new Vector2Impl<Integer>(0, 0)))
                .isSwimmable()) {
            swimming = true;
            if (dir == Direction.UP) {
                animation = animations.get(skin).get(Animation.SWIMMING_UP.ordinal());
            }
            if (dir == Direction.DOWN) {
                animation = animations.get(skin).get(Animation.SWIMMING_DOWN.ordinal());
            }
            if (dir == Direction.LEFT) {
                animation = animations.get(skin).get(Animation.SWIMMING_LEFT.ordinal());
            }
            if (dir == Direction.RIGHT) {
                animation = animations.get(skin).get(Animation.SWIMMING_RIGHT.ordinal());
            }
        } else {
            swimming = false;
        }

        if (input != null) {

            if (input.isPressedSpace() && timer <= 0 && !swimming) {
                attacking = true;
                timer = 30;
                SoundImpl.punch.play(false);
                if (dir == Direction.UP && !walking) {
                    animation = animations.get(skin).get(Animation.ATTACK_UP.ordinal());
                }
                if (dir == Direction.DOWN && !walking) {
                    animation = animations.get(skin).get(Animation.ATTACK_DOWN.ordinal());
                }
                if (dir == Direction.LEFT && !walking) {
                    animation = animations.get(skin).get(Animation.ATTACK_LEFT.ordinal());
                }
                if (dir == Direction.RIGHT && !walking) {
                    animation = animations.get(skin).get(Animation.ATTACK_RIGHT.ordinal());
                }
                attack();
            }

            if (walking || swimming || attacking) {
                animation.update();
                if (attacking && animation.getCount() == 1) {
                    animation.resetCount();
                    attacking = false;
                    if (dir == Direction.UP) {
                        animation = animations.get(skin).get(Animation.UP.ordinal());
                    }
                    if (dir == Direction.DOWN) {
                        animation = animations.get(skin).get(Animation.DOWN.ordinal());
                    }
                    if (dir == Direction.LEFT) {
                        animation = animations.get(skin).get(Animation.LEFT.ordinal());
                    }
                    if (dir == Direction.RIGHT) {
                        animation = animations.get(skin).get(Animation.RIGHT.ordinal());
                    }
                }
            } else {
                animation.setFrame(0);
            }

            if (fireRate > 0) {
                fireRate--;
            }

            if (input.isPressedUp()) {
                animation = animations.get(skin).get(Animation.UP.ordinal());
                if (swimming) {
                    animation = animations.get(skin).get(Animation.SWIMMING_UP.ordinal());
                }
                if (attacking) {
                    animation = animations.get(skin).get(Animation.ATTACK_MOVING_UP.ordinal());
                }
                movement.setY(movement.getY() - 1);
            } else if (input.isPressedDown()) {
                animation = animations.get(skin).get(Animation.DOWN.ordinal());
                if (swimming) {
                    animation = animations.get(skin).get(Animation.SWIMMING_DOWN.ordinal());
                }
                if (attacking) {
                    animation = animations.get(skin).get(Animation.ATTACK_MOVING_DOWN.ordinal());
                }
                movement.setY(movement.getY() + 1);
            }
            if (input.isPressedLeft()) {
                animation = animations.get(skin).get(Animation.LEFT.ordinal());
                if (swimming) {
                    animation = animations.get(skin).get(Animation.SWIMMING_LEFT.ordinal());
                }
                if (attacking) {
                    animation = animations.get(skin).get(Animation.ATTACK_MOVING_LEFT.ordinal());
                }
                movement.setX(movement.getX() - 1);

            } else if (input.isPressedRight()) {
                animation = animations.get(skin).get(Animation.RIGHT.ordinal());
                if (swimming) {
                    animation = animations.get(skin).get(Animation.SWIMMING_RIGHT.ordinal());
                }
                if (attacking) {
                    animation = animations.get(skin).get(Animation.ATTACK_MOVING_RIGHT.ordinal());
                }
                movement.setX(movement.getX() + 1);
            }
            super.update();
            hitbox.setLocation(position.getX(), position.getY());

            if (movement.getX() != 0 || movement.getY() != 0) {
                move(movement, false);
                movement.set(0, 0);
                walking = true;
            } else {
                walking = false;

            }

            clear();
            updateShooting();
        }
    }

    private void clear() {
        for (int i = 0; i < level.getProjectiles().size(); i++) {
            Projectile p = level.getProjectiles().get(i);
            if (p.isRemoved()) {
                level.getProjectiles().remove(i);
            }
        }
    }

    /**
     * funzione per sparare premendo i tasti del mouse
     */
    private void updateShooting() {
        if ((MouseInputImpl.getButton() == 1 || MouseInputImpl.getButton() == 3) && fireRate <= 0 && !swimming) {
            double dx = MouseInputImpl.getX() - level.getPlayerOffset().getX();
            double dy = MouseInputImpl.getY() - level.getPlayerOffset().getY();
            double dir = Math.atan2(dy, dx);
            // SE PREMO MOUSE SX NORMALPROJECTILE
            if (MouseInputImpl.getButton() == 1 && ammo[0] > 0) {
                SoundImpl.shot.play(false);

                shoot(new NormalProjectile(new Vector2Impl<Integer>(position.getX() + renderXOffset, position.getY()),
                        dir));
                ammo[0]--;
                fireRate = NormalProjectile.FIRE_RATE;
            }
            // SE PREMO MOUSE DX SUPERPROJECTILE
            if (MouseInputImpl.getButton() == 3 && ammo[1] > 0) {
                SoundImpl.Kamehameha.play(false);
                ammo[1]--;
                if (skin == 2) {
                    shoot(new RedSuperProjectile(
                            new Vector2Impl<Integer>(position.getX() + renderXOffset, position.getY()), dir));
                    fireRate = RedSuperProjectile.FIRE_RATE;
                } else {
                    shoot(new SuperProjectile(
                            new Vector2Impl<Integer>(position.getX() + renderXOffset, position.getY()), dir));
                    fireRate = SuperProjectile.FIRE_RATE;
                }
            }

        }
    }

    public Sprite getAnimationSprite() {
        return animation.getSprite();
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public boolean isSwimming() {
        return this.swimming;
    }

    public KeyBoardInput getInput() {
        return input;
    }

    public void setExp(int expnem) {
        exp = exp + expnem;
        levelup();
    }

    /**
     * funzione che controlla se il player � superato di livello Se il livello
     * >1, aumenta il danno corpo a corpo
     */
    private void levelup() {
        if (exp >= nextLevel) {
            levelPlayer = levelPlayer + 1;
            nextLevel = nextLevel + 200;
            SoundImpl.levelup.play(false);
            level.getPlayer().setHealth(level.getPlayer().getMaxHealth());

            if (levelPlayer > 1) {
                level.getPlayer().setDamage(level.getPlayer().damage + dannolevelup);
            }
        }
    }

    public boolean getGotKey() {
        return gotKey;
    }

    public void setGotKey(boolean gotKey) {
        this.gotKey = gotKey;
    }

    public boolean isInjured() {
        return injured;
    }

    public int[] getAmmo() {
        return ammo;
    }

    public void setAmmo(int norm, int sup) {
        this.ammo[0] = norm;
        this.ammo[1] = sup;
    }

    public void setInjured(boolean injured) {
        this.injured = injured;
    }

}
