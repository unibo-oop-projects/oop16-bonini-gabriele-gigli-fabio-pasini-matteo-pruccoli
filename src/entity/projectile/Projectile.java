package entity.projectile;

import java.util.Random;

import entity.EntityImpl;
import util.Vector2;
import util.Vector2Impl;

public abstract class Projectile extends EntityImpl {
	protected Vector2<Integer> origin;
	protected Vector2<Double> position;
	protected Vector2<Double> movement = new Vector2Impl<Double>(0.0, 0.0);
	protected double angle;
	protected double speed, range, damage;

	protected final Random random = new Random();

	public Projectile(final Vector2<Integer> position, final double dir) {
		this.position = new Vector2Impl<Double>(position.getX().doubleValue(), position.getY().doubleValue());
		origin = new Vector2Impl<Integer>(position.getX(), position.getY());
		angle = dir;
	}

	protected void move() {

	}

	public void render() {

	}

	public Vector2<Integer> getPosition() {
		return new Vector2Impl<Integer>(position.getX().intValue(), position.getY().intValue());
	}

}
