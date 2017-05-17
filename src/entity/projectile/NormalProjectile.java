package entity.projectile;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import util.Vector2;

/** Classe Normal Projectile. */

public class NormalProjectile extends Projectile {
	private final int costRange= 200;
	
	
	
	/** Tempo di frequenza di sparo del Normal Projectile. */
	public static final int FIRE_RATE = 10;

	/**
	 * Costruttore di normal projectile.
	 * 
	 * @param position
	 *            posizione.
	 * @param dir
	 *            direzione del proiettile.
	 */
	public NormalProjectile(final Vector2<Integer> position, final double dir) {
		super(position, dir);
		range = costRange;
		speed = 4;
		damage = 15;
		sprite = SpriteImpl.PROJECTILE;
		particle = SpriteImpl.PARTICLE;
		movement.set(speed * Math.cos(angle), speed * Math.sin(angle));
		hitboxOffset.set(-2, -2);
		hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 5, 5);
	}

	@Override
	public void update() {
		super.update();
	}

}
