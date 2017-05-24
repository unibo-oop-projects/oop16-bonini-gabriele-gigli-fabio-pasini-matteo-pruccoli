package entity.projectile;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import util.Vector2;

/** Classe estesa Normal Projectile. */

public class NormalProjectile extends Projectile {

    /** Tempo di frequenza di sparo del Normal Projectile. */
    public static final int FIRE_RATE = 10;
    private final int costRange = 200;
    private final int speed = 4;
    private final int costDamage = 30;
    private final int costHitbox = 2;
    private final int cost5 = 5;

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

        setRange(costRange);
        setDamage(costDamage);
        setParticleSprite(SpriteImpl.PARTICLE);
        setSprite(SpriteImpl.PROJECTILE);
        getMovement().set(speed * Math.cos(dir), speed * Math.sin(dir));
        getHitboxOffset().set(-costHitbox, -costHitbox);
        setHitbox(new Rectangle(position.getX() + getHitboxOffset().getX(), position.getY() + getHitboxOffset().getY(),
                cost5, cost5));
    }

    @Override
    public void update() {
        super.update();
    }

}
