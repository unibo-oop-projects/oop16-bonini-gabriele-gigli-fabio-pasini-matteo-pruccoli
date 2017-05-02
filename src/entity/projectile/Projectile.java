package entity.projectile;

import java.util.Random;

import entity.Entity;
import entity.EntityImpl;

public abstract class Projectile extends EntityImpl implements Entity {
    protected final double xOrigin, yOrigin;
    protected double angle;
    protected double x, y;
    protected double nx, ny;
    protected double distance;
    protected double speed, range, damage;

    protected final Random random = new Random();

    public Projectile(double x, double y, double dir) {
        this.x = x;
        this.y = y;
        xOrigin = x;
        yOrigin = y;
        angle = dir;
    }

    protected void move() {

    }

    public void render() {

    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

}
