package entity.projectile;

import java.awt.Rectangle;

import graphics.AnimatedSprite;
import graphics.SpriteImpl;
import util.Vector2;

/** Classe estesa Super Projectile. */

public class SuperProjectile extends Projectile {

    /** Tempo di frequenza di sparo del Super Projectile. */
    public static final int FIRE_RATE = 40;
    private AnimatedSprite animProj = SpriteImpl.SUPERPROJECTILE;
    private final int costRange = 300;
    private final int speed = 3;
    private final int costDamage = 55;
    private final int costHitbox = 6;
    private final int cost12 = 12;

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
        setRange(costRange);
        setDamage(costDamage);
        setParticleSprite(SpriteImpl.SUPERPARTICLE);
        setSprite(animProj);
        getMovement().set(speed * Math.cos(dir), speed * Math.sin(dir));
        getHitboxOffset().set(-costHitbox, -costHitbox);
        setHitbox(new Rectangle(position.getX() + getHitboxOffset().getX(), position.getY() + getHitboxOffset().getY(),
                cost12, cost12));
    }

    @Override
    public void update() {
        animProj.update();
        super.update();
    }
}
