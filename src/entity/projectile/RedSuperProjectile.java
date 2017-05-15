package entity.projectile;

import java.awt.Rectangle;

import graphics.AnimatedSprite;
import graphics.SpriteImpl;
import util.Vector2;

public class RedSuperProjectile extends Projectile {

    public static final int FIRE_RATE = 35;
    private AnimatedSprite animProj = SpriteImpl.REDSUPERPROJECTILE;

    public RedSuperProjectile(final Vector2<Integer> position, final double dir) {
        super(position, dir);
        range = 200;
        speed = 3;
        damage = 60;
        particle = SpriteImpl.REDSUPERPARTICLE;
        sprite = animProj;
        movement.set(speed * Math.cos(angle), speed * Math.sin(angle));
        hitboxOffset.set(-6, -6);
        hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 12, 12);
    }

    public void update() {
        animProj.update();
        super.update();
    }

}