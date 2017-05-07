package entity.projectile;

import java.awt.Rectangle;

import entity.mob.Mob;
import entity.particle.Particle;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import util.Vector2;
import util.Vector2Impl;

public class NormalProjectile extends Projectile {

	public static final int FIRE_RATE = 10;

	public NormalProjectile(final Vector2<Integer> position, final double dir) {
		super(new Vector2Impl<Integer>(position.getX()-8,position.getY()-6), dir);  // DA SISTEMARE  !!!!!!!!!
		range = 200;
		speed = 4;
		damage = 20;
		sprite = SpriteImpl.PROJECTILE;
		movement.set(speed * Math.cos(angle),speed * Math.sin(angle));
		hitboxOffset.set(0,-4);
		hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 4, 8);
	}

	public void update() {
		if (tileCollision(new Vector2Impl<Integer>(movement.getX().intValue(), movement.getY().intValue()))) {
			for (int i = 0; i < 50; i++) {
				level.add(new Particle(new Vector2Impl<Integer>(position.getX().intValue(), position.getY().intValue()), 44, SpriteImpl.PARTICLE));
			}
			setRemove();
		}
		Mob mob = mobCollision(new Vector2Impl<Integer>(movement.getX().intValue(), movement.getY().intValue()), true);
		if (mob != null) {
			mob.setHealth(mob.getHealth() - 1);
			mob.setDamaged(true);
			mob.setDamagedTimer(10);
			mob.move(new Vector2Impl<Integer>(movement.getX() > 0 ? 3 : -3, movement.getY() > 0 ? 3 : -3), true);
			setRemove();
		}
		move();
		hitbox.setLocation(position.getX().intValue() + hitboxOffset.getX(), position.getY().intValue() + hitboxOffset.getY());
	}


}
