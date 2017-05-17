package entity.particle;

import java.awt.Rectangle;
import java.util.Random;

import entity.EntityImpl;
import graphics.ScreenImpl;
import graphics.Sprite;
import util.Vector2;
import util.Vector2Impl;

/** Classe Particle. */
public class Particle extends EntityImpl {

	private Sprite sprite;
	private int life;
	private int time = 0;
	private Vector2<Double> position;
	private double zPosition;
	private Vector2<Double> movement;
	private double zMovement;
	private Random random = new Random();

	/**
	 * Costruttore di particle.
	 * 
	 * @param position
	 *            posizione.
	 * @param life
	 *            tempo che rimarrà nel gioco prima di svanire.
	 * @param spriteparticle
	 *            sprite associato.
	 */
	public Particle(final Vector2<Integer> position, final int life, final Sprite spriteparticle) {
		this.position = new Vector2Impl<Double>(position.getX().doubleValue(), position.getY().doubleValue());
		zPosition = random.nextFloat() + 3.0;
		this.life = life + (random.nextInt(20) - 10);
		sprite = spriteparticle;
		hitbox = new Rectangle(position.getX().intValue(), position.getY().intValue(), 2, 2);
		movement = new Vector2Impl<Double>(random.nextGaussian() * 0.8, random.nextGaussian() * 0.8);
		zMovement = 0;
	}

	@Override
	public void update() {
		if (time++ == Integer.MAX_VALUE - 1) {
			time = 0;
		}
		if (time > life) {
			setRemove();
		}

		zMovement -= 0.1;

		if (zPosition < 0) {
			zPosition = 0;
			movement.set(movement.getX() * -0.2, movement.getY() * -0.2);
			zMovement *= -0.3;
		}

		if (tileCollision(new Vector2Impl<Integer>((int) Math.floor(movement.getX()),
				(int) Math.floor(movement.getY() - zMovement)))) {
			movement.set(movement.getX() * -0.5, movement.getY() * -0.5);
			zMovement *= -0.5;
		}

		position.set(position.getX() + movement.getX(), position.getY() + movement.getY());
		zPosition += zMovement;
		hitbox.setLocation(position.getX().intValue(), (int) (position.getY() - zPosition));
	}

	/**
	 * Render del particellare.
	 * 
	 */
	public void render() {
		ScreenImpl.getScreen().render(
				new Vector2Impl<Integer>(position.getX().intValue(), (int) (position.getY() - zPosition)), sprite, 1.0,
				false, false);
	}
}