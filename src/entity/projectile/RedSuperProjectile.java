package entity.projectile;

import java.awt.Rectangle;

import graphics.AnimatedSprite;
import graphics.SpriteImpl;
import util.Vector2;

/** Classe estesa Super-Proiettile Rosso. */
public class RedSuperProjectile extends Projectile {
    /** Tempo di frequenza di sparo del Normal Projectile. */
    public static final int FIRE_RATE = 35;
    private AnimatedSprite animProj = SpriteImpl.REDSUPERPROJECTILE;
    private final int costRange = 400;
    private final int speed = 3;
    private final int costDamage = 60;
    private final int costHitbox = 6;
    private final int cost12 = 12;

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
        setRange(costRange);
        setDamage(costDamage);
        setParticleSprite(SpriteImpl.REDSUPERPARTICLE);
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