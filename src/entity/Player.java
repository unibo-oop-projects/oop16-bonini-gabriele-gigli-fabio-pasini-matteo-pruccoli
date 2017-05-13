package entity;

import java.awt.Rectangle;
import java.util.List;

import entity.mob.MobImpl;
import entity.projectile.NormalProjectile;
import entity.projectile.Projectile;
import entity.projectile.SuperProjectile;
import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import input.keyBoardInput.KeyBoardInput;
import input.keyBoardInput.KeyBoardInputImpl;
import input.mouseInput.MouseInputImpl;
import level.tile.SandTile;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Player extends MobImpl {

    private KeyBoardInputImpl input;
    private List<AnimatedSprite> animations = SpriteImpl.PLAYER_ANIMATIONS;
    private AnimatedSprite animation = animations.get(Animation.DOWN.ordinal());
    private int fireRate = 0;
    private int maxHealth;

    private enum Animation {
        DOWN, UP, LEFT, RIGHT, SWIMMING_DOWN, SWIMMING_UP, SWIMMING_LEFT, SWIMMING_RIGHT, ATTACK_DOWN, ATTACK_UP, ATTACK_LEFT, ATTACK_RIGHT, ATTACK_MOVING_DOWN, ATTACK_MOVING_UP, ATTACK_MOVING_LEFT, ATTACK_MOVING_RIGHT;
    }

    public Player(final Vector2<Integer> position, final KeyBoardInputImpl input) {
        super(position, true, -1, null);
        this.input = input;
        hitbox = new Rectangle(position.getX(), position.getY(), 8, 8);
        sprite = animation.getSprite();
        renderXOffset = (int) sprite.getDimension().getWidth() / 4;
        maxHealth = health;
        setDamage(20);
    }

    public Player(final int levelColor, final String name) {
        super(new Vector2Impl<Integer>(0, 0), true, levelColor, name);
        hitbox = new Rectangle(position.getX(), position.getY(), 8, 8);
        sprite = animation.getSprite();
        renderXOffset = (int) sprite.getDimension().getWidth() / 4;
        maxHealth = health;
    }

    public void update() {

        if (level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, 0))).isSwimmable()) {
            swimming = true;
        } else {
            swimming = false;
        }

        if (input != null) {

            if (input.isPressedSpace() && timer <= 0 && !swimming /* CORRETTO */) {
                attacking = true;
                timer = 60;
                SoundImpl.sword.play(false);
                if (dir == Direction.UP && !walking) {
                    animation = animations.get(Animation.ATTACK_UP.ordinal());
                }
                if (dir == Direction.DOWN && !walking) {
                    animation = animations.get(Animation.ATTACK_DOWN.ordinal());
                }
                if (dir == Direction.LEFT && !walking) {
                    animation = animations.get(Animation.ATTACK_LEFT.ordinal());
                }
                if (dir == Direction.RIGHT && !walking) {
                    animation = animations.get(Animation.ATTACK_RIGHT.ordinal());
                }
                attack();
            }

            if (walking || swimming || attacking) {
                animation.update();
                if (attacking && animation.getCount() == 1) {
                    animation.resetCount();
                    attacking = false;
                    if (dir == Direction.UP) {
                        animation = animations.get(Animation.UP.ordinal());
                    }
                    if (dir == Direction.DOWN) {
                        animation = animations.get(Animation.DOWN.ordinal());
                    }
                    if (dir == Direction.LEFT) {
                        animation = animations.get(Animation.LEFT.ordinal());
                    }
                    if (dir == Direction.RIGHT) {
                        animation = animations.get(Animation.RIGHT.ordinal());
                    }
                }
            } else {
                animation.setFrame(0);
            }

            if (fireRate > 0) {
                fireRate--;
            }

            if (input.isPressedUp()) {
                animation = animations.get(Animation.UP.ordinal());
                if (swimming) {
                    animation = animations.get(Animation.SWIMMING_UP.ordinal());
                }
                if (attacking) {
                    animation = animations.get(Animation.ATTACK_MOVING_UP.ordinal());
                }
                movement.setY(movement.getY() - 1);
            } else if (input.isPressedDown()) {
                animation = animations.get(Animation.DOWN.ordinal());
                if (swimming) {
                    animation = animations.get(Animation.SWIMMING_DOWN.ordinal());
                }
                if (attacking) {
                    animation = animations.get(Animation.ATTACK_MOVING_DOWN.ordinal());
                }
                movement.setY(movement.getY() + 1);
            }
            if (input.isPressedLeft()) {
                animation = animations.get(Animation.LEFT.ordinal());
                if (swimming) {
                    animation = animations.get(Animation.SWIMMING_LEFT.ordinal());
                }
                if (attacking) {
                    animation = animations.get(Animation.ATTACK_MOVING_LEFT.ordinal());
                }
                movement.setX(movement.getX() - 1);

            } else if (input.isPressedRight()) {
                animation = animations.get(Animation.RIGHT.ordinal());
                if (swimming) {
                    animation = animations.get(Animation.SWIMMING_RIGHT.ordinal());
                }
                if (attacking) {
                    animation = animations.get(Animation.ATTACK_MOVING_RIGHT.ordinal());
                }
                movement.setX(movement.getX() + 1);
            }
            super.update();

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

    private void updateShooting() {
        if ((MouseInputImpl.getButton() == 1 || MouseInputImpl.getButton() == 3) && fireRate <= 0 && !swimming) {
            double dx = MouseInputImpl.getX() - level.getPlayerXOffset();
            double dy = MouseInputImpl.getY() - level.getPlayerYOffset();
            double dir = Math.atan2(dy, dx);
            // SE PREMO MOUSE SX NORMALPROJECTILE
            if (MouseInputImpl.getButton() == 1) {
                SoundImpl.shot.play(false);
                shoot(new NormalProjectile(new Vector2Impl<Integer>(position.getX() + renderXOffset, position.getY()),
                        dir));
                fireRate = NormalProjectile.FIRE_RATE;
            }
            // SE PREMO MOUSE DX SUPERPROJECTILE
            if (MouseInputImpl.getButton() == 3) {
                SoundImpl.Kamehameha.play(false);
                shoot(new SuperProjectile(new Vector2Impl<Integer>(position.getX() + renderXOffset, position.getY()),
                        dir));
                fireRate = SuperProjectile.FIRE_RATE;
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

}
