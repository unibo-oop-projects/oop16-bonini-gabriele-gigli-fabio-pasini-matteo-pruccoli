package entity.projectile;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import util.Vector2;

/** Classe Normal Projectile. */

public class NormalProjectile extends Projectile {

    /** Tempo di frequenza di sparo del Normal Projectile. */
    public static final int FIRE_RATE = 10;
    private static final int costRange = 200;
    private static final int costSpeed = 4;
    private static final int costDamage = 15;
    private static final int costHitbox = 2;
    private static final int cost5 = 5;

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
        speed = costSpeed;
        damage = costDamage;
        setSprite(SpriteImpl.PROJECTILE);
        particleSprite = SpriteImpl.PARTICLE;
        movement.set(speed * Math.cos(angle), speed * Math.sin(angle));
        hitboxOffset.set(-costHitbox, -costHitbox);
        setHitbox(new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), cost5,
                cost5));
    }

    @Override
    public void update() {
        super.update();
    }

}
