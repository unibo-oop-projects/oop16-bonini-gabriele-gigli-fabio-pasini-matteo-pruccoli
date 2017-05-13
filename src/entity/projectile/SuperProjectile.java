package entity.projectile;

import java.awt.Rectangle;

import entity.mob.Mob;
import entity.particle.Particle;
import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import util.Vector2;
import util.Vector2Impl;

public class SuperProjectile extends Projectile {

    public static final int FIRE_RATE = 40;
    private AnimatedSprite animProj = SpriteImpl.SUPERPROJECTILE;
    private Sprite spriteparticle = SpriteImpl.SUPERPARTICLE;
    // SE SKIN 2 private Sprite spriteparticle = SpriteImpl.SUPERPARTICLE2;
    // private AnimatedSprite animProj = SpriteImpl.SUPERPROJECTILE2;
    // AUMENTARE DAMAGE + 10

    public SuperProjectile(final Vector2<Integer> position, final double dir) {
        super(position, dir);
        range = 200;
        speed = 3;
        damage = 60;
        sprite = animProj;
        movement.set(speed * Math.cos(angle), speed * Math.sin(angle));
        hitboxOffset.set(-6, -6);
        hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 12, 12);
    }

    public void update() {
        animProj.update();

        if (tileCollision(new Vector2Impl<Integer>(movement.getX().intValue(), movement.getY().intValue()))) {
            for (int i = 0; i < 50; i++) {
                level.add(new Particle(new Vector2Impl<Integer>(position.getX().intValue(), position.getY().intValue()),
                        100, spriteparticle));
            }
            setRemove();
        }
        Mob mob = mobCollision(new Vector2Impl<Integer>(movement.getX().intValue(), movement.getY().intValue()), true);
        if (mob != null) {
            mob.setHealth(mob.getHealth() - 3);
            mob.setDamaged(true);
            mob.setDamagedTimer(10);
            mob.move(new Vector2Impl<Integer>(movement.getX() > 0 ? 3 : -3, movement.getY() > 0 ? 3 : -3), true);
            setRemove();
        }
        move();
        super.update();
    }

}
