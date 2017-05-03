package entity.particle;

import java.awt.Rectangle;
import java.util.Random;

import entity.EntityImpl;
import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import util.Vector2;
import util.Vector2Impl;
import util.Vector3;
import util.Vector3Impl;

public class Particle extends EntityImpl {

	private Sprite sprite;

	private int life;
	private int time = 0;

<<<<<<< HEAD
	private Vector3<Double> position;
	private Vector3<Double> movement;
	private Random random = new Random();
=======
	private Vector3<Double> position;
	private Vector3<Double> movement;
	private Random random = new Random();
>>>>>>> featurebonini

	public Particle(final Vector2<Integer> position, final int life) {
		this.position = new Vector3Impl<Double>(position.getX().doubleValue(), position.getY().doubleValue(), random.nextFloat() + 2.0);
		this.life = life + (random.nextInt(20) - 10);
		sprite = SpriteImpl.PARTICLE;
		hitbox = new Rectangle(position.getX().intValue() + hitboxOffset.getX(), position.getY().intValue() + hitboxOffset.getY(), 2, 2);
		movement = new Vector3Impl<Double>(random.nextGaussian() * 0.8, random.nextGaussian() * 0.8, 0.0);
	}

	public void update() {
		if (time++ == Integer.MAX_VALUE - 1) {
			time = 0;
		}
		if (time > life) {
			remove();
		}

		movement.setZ(movement.getZ() - 0.1);

		if (position.getZ() < 0) {
			position.setZ(0.0);
			movement.set(movement.getX() * -0.2, movement.getY() * -0.2, movement.getZ() * -0.6);
		}
		hitbox.setLocation(position.getX().intValue() + hitboxOffset.getX(), (int) (position.getY() - position.getZ()) + hitboxOffset.getY());

		if (movement.getX() > 0 || (movement.getY() + movement.getZ()) > 0) {
			if (tileCollision(new Vector2Impl<Integer>((int) Math.ceil(movement.getX()), (int) Math.ceil(movement.getY() + movement.getZ())))) {
				movement.set(movement.getX() * -0.5, movement.getY() * -0.5, movement.getZ() * -0.5);
			}
		}
		if (movement.getX() < 0 || (movement.getY() + movement.getZ()) < 0) {
			if (tileCollision(new Vector2Impl<Integer>((int) Math.floor(movement.getX()), (int) Math.floor(movement.getY() + movement.getZ())))) {
				movement.set(movement.getX() * -0.5, movement.getY() * -0.5, movement.getZ() * -0.5);
			}
		}

		position.set(position.getX() + movement.getX(), position.getY() + movement.getY(), position.getZ() + movement.getZ());
	}

	public void render() {
		ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX().intValue(), position.getY().intValue() + position.getZ().intValue()), sprite, 1.0, false);
	}
}