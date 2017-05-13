package entity.projectile;

import java.util.Random;

import entity.EntityImpl;
import graphics.ScreenImpl;
import util.Vector2;
import util.Vector2Impl;

public abstract class Projectile extends EntityImpl {
    protected Vector2<Integer> origin;
    protected Vector2<Double> position;
    protected Vector2<Double> movement = new Vector2Impl<Double>(0.0, 0.0);
    protected Vector2<Integer> hitboxOffset = new Vector2Impl<Integer>(0, 0);
    protected double angle;
    protected double speed, range, damage;

    protected final Random random = new Random();

    public Projectile(final Vector2<Integer> position, final double dir) {
        this.position = new Vector2Impl<Double>(position.getX().doubleValue(), position.getY().doubleValue());
        origin = new Vector2Impl<Integer>(position.getX(), position.getY());
        angle = dir;
    }

    protected void move() {
        position.setX(position.getX() + movement.getX());
        position.setY(position.getY() + movement.getY());
        if (Vector2Impl.getDistance(new Vector2Impl<Integer>(origin.getX(), origin.getY()),
                new Vector2Impl<Double>(position.getX(), position.getY())) > range) {
            setRemove();
        }
    }

    public Vector2<Integer> getPosition() {
        return new Vector2Impl<Integer>(position.getX().intValue(), position.getY().intValue());
    }

    public void update() {
        hitbox.setLocation(position.getX().intValue() + hitboxOffset.getX(),
                position.getY().intValue() + hitboxOffset.getY());
    }

    public void render() {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX().intValue() - (int) sprite.getDimension().getWidth() / 2,
                        position.getY().intValue() - (int) sprite.getDimension().getHeight() / 2),
                this.sprite, 1.0, false);
    }
}
