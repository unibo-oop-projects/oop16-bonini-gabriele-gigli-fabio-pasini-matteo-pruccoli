package entity.particle;

import java.awt.Rectangle;
import java.util.Random;

import entity.EntityImpl;
import graphics.ScreenImpl;
import graphics.Sprite;
import util.Vector2;
import util.Vector2Impl;

/** Classe Particle. */
public class Particle extends EntityImpl {

    private Sprite sprite;
    private int life;
    private int time = 0;
    private Vector2<Double> position;
    private double zPosition;
    private Vector2<Double> movement;
    private double zMovement;
    private Random random = new Random();
    private static final int cost20 = 20;
    private static final int cost10 = 10;
    private static final int partsize = 2;
    private static final double cost3 = 3.0;
    private static final double cost08 = 0.8;
    private static final double cost05 = 0.5;
    private static final double cost02 = 0.2;
    private static final double cost01 = 0.1;

    /**
     * Costruttore di particle.
     * 
     * @param position
     *            posizione.
     * @param life
     *            tempo che rimarrà nel gioco prima di svanire.
     * @param spriteparticle
     *            sprite associato.
     */
    public Particle(final Vector2<Integer> position, final int life, final Sprite spriteparticle) {
        this.position = new Vector2Impl<Double>(position.getX().doubleValue(), position.getY().doubleValue());
        zPosition = random.nextFloat() + cost3;
        this.life = life + (random.nextInt(cost20) - cost10);
        sprite = spriteparticle;
        setHitbox(new Rectangle(position.getX().intValue(), position.getY().intValue(), partsize, partsize));
        movement = new Vector2Impl<Double>(random.nextGaussian() * cost08, random.nextGaussian() * cost08);
        zMovement = 0;
    }

    @Override
    public void update() {
        if (time++ == Integer.MAX_VALUE - 1) {
            time = 0;
        }
        if (time > life) {
            setRemove();
        }

        zMovement -= cost01;

        if (zPosition < 0) {
            zPosition = 0;
            movement.set(movement.getX() * -cost02, movement.getY() * -cost02);
            zMovement *= -cost01;
        }

        if (tileCollision(new Vector2Impl<Integer>((int) Math.floor(movement.getX()),
                (int) Math.floor(movement.getY() - zMovement)))) {
            movement.set(movement.getX() * -cost05, movement.getY() * -cost05);
            zMovement *= -cost05;
        }

        position.set(position.getX() + movement.getX(), position.getY() + movement.getY());
        zPosition += zMovement;
        getHitbox().setLocation(position.getX().intValue(), (int) (position.getY() - zPosition));
    }

    /**
     * Render del particellare.
     * 
     */
    public void render() {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX().intValue(), (int) (position.getY() - zPosition)), sprite, 1.0,
                false, false);
    }
}