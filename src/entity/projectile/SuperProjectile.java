package entity.projectile;

import java.awt.Rectangle;

import graphics.AnimatedSprite;
import graphics.SpriteImpl;
import util.Vector2;

/** Classe Super Projectile. */

public class SuperProjectile extends Projectile {

	/** Tempo di frequenza di sparo del Super Projectile. */
	public static final int FIRE_RATE = 40;
	private AnimatedSprite animProj = SpriteImpl.SUPERPROJECTILE;

	/**
	 * Costruttore di super projectile.
	 * 
	 * @param position
	 *            posizione.
	 * @param dir
	 *            direzione.
	 */
	public SuperProjectile(final Vector2<Integer> position, final double dir) {
		super(position, dir);
		range = 300;
		speed = 3;
		damage = 45;
		particle = SpriteImpl.SUPERPARTICLE;
		sprite = animProj;
		movement.set(speed * Math.cos(angle), speed * Math.sin(angle));
		hitboxOffset.set(-6, -6);
		hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 12, 12);
	}
@Override
	public void update() {
		animProj.update();
		super.update();
	}
}
