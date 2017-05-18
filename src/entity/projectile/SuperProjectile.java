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
	private static final int costRange = 300;
	private static final int costSpeed = 3;
	private static final int costDamage = 45;
	private static final int costHitbox = 6;
	private static final int cost12 = 12;
	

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
		range = costRange;
		speed = costSpeed;
		damage = costDamage;
		particleSprite = SpriteImpl.SUPERPARTICLE;
		setSprite ( animProj);
		movement.set(speed * Math.cos(angle), speed * Math.sin(angle));
		hitboxOffset.set(-costHitbox, -costHitbox);
		setHitbox ( new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), cost12,
				cost12));
	}
@Override
	public void update() {
		animProj.update();
		super.update();
	}
}
