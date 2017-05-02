package entity.particle;

import java.awt.Rectangle;
import java.util.Random;

import entity.Entity;
import entity.EntityImpl;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import util.Vector2;
import util.Vector2Impl;

public class Particle extends EntityImpl implements Entity {

    private SpriteImpl sprite;

    private int life;
    private int time = 0;

    protected double x, y, z;
    protected double xa, ya, za;
    private Random random = new Random();
    
    /* DA CORREGGERE: Vector2 è generico
     *                tilecollision
     *                remove()
     */

    public Particle(Vector2Impl position, int life) {
        this.position = position;
        x = position.getX();
        y = position.getY();
        this.life = life + (random.nextInt(20) - 10);
        sprite = SpriteImpl.PARTICLE;
        hitboxXOffset = 0;
        hitboxYOffset = 0;
        hitbox = new Rectangle((int) x + hitboxXOffset, (int) y + hitboxYOffset, 2, 2);

        this.xa = random.nextGaussian() * 0.8;
        this.ya = random.nextGaussian() * 0.8;
        this.z = random.nextFloat() + 2.0;
    }

    public void update() {
        if (time++ == Integer.MAX_VALUE - 1) {
            time = 0;
        }
        if (time > life) {
            setRemove();
        }

        za -= 0.1;

        if (z < 0) {
            z = 0;
            za *= -0.4;
            xa *= 0.2;
            ya *= 0.2;
        }
        hitbox.setLocation((int) (x) + hitboxXOffset, (int) (y - z) + hitboxYOffset);

        if (xa > 0 || (ya + za) > 0) {
            if (tileCollision((int) Math.ceil(xa), (int) Math.ceil(ya + za))) {
                this.xa *= -0.5;
                this.ya *= -0.5;
                this.za *= -0.5;
            }
        }
        if (xa < 0 || (ya + za) < 0) {
            if (tileCollision((int) Math.floor(xa), (int) Math.floor(ya + za))) {
                this.xa *= -0.5;
                this.ya *= -0.5;
                this.za *= -0.5;
            }
        }

        this.x += xa;
        this.y += ya;
        this.z += za;
    }

    public void render() {
        ScreenImpl.getScreen().render((int) x, (int) y - (int) z, sprite, 1.0,false);
    }
}