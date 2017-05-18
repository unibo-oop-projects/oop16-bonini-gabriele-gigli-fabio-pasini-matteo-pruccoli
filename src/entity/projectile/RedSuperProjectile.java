package entity.projectile;

import java.awt.Rectangle;

import graphics.AnimatedSprite;
import graphics.SpriteImpl;
import util.Vector2;

public class RedSuperProjectile extends Projectile {
	/** Tempo di frequenza di sparo del Normal Projectile. */
	public static final int FIRE_RATE = 35;
	private AnimatedSprite animProj = SpriteImpl.REDSUPERPROJECTILE;
	private static final int costRange = 400;
	private static final int costSpeed = 3;
	private static final int costDamage = 60;
	private static final int costHitbox = 6;
	private static final int cost12 = 12;

	/**
	 * Costruttore del super proiettile rosso (per la skin 2).
	 * 
	 * @param position
	 *            posizione.
	 * @param dir
	 *            direzione.
	 */
	public RedSuperProjectile(final Vector2<Integer> position, final double dir) {
		super(position, dir);
		range = costRange;
		speed = costSpeed;
		damage = costDamage;
		particleSprite = SpriteImpl.REDSUPERPARTICLE;
		setSprite ( animProj);
		movement.set(speed * Math.cos(angle), speed * Math.sin(angle));
		hitboxOffset.set(-costHitbox, -costHitbox);
		setHitbox( new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), cost12,
				cost12));
	}

	@Override
	public void update() {
		animProj.update();
		super.update();
	}

}