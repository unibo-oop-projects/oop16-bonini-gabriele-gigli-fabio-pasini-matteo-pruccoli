package entity.projectile;

import java.awt.Rectangle;

import entity.mob.MobImpl;
import entity.particle.Particle;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import util.Vector2;

public class NormalProjectile extends Projectile{

    public static final int FIRE_RATE = 10;
    
    
 // DA CORREGGERE:  Vector2 generico, tile collision, mob collision
    
    
    
    
    public NormalProjectile(double x, double y, double dir) {
        super(x, y, dir);
        range = 200;
        speed = 4;
        damage = 20;
        sprite = SpriteImpl.PROJECTILE;
        nx = speed * Math.cos(angle);
        ny = speed * Math.sin(angle);
        hitboxXOffset = 0;
        hitboxYOffset = -4;
        hitbox = new Rectangle((int) x + hitboxXOffset, (int) y + hitboxYOffset, 4, 8);
    }

    public void update() {
        if (tileCollision((int) (nx), (int) (ny))) {
            for (int i = 0; i < 50; i++) {
                level.add(new Particle(new Vector2((int) x, (int) y), 44));
            }
            remove();
        }
        MobImpl mob = mobCollision((int) nx, (int) ny, true);
        if (mob != null) {
            mob.setHealth(mob.getHealth() - 1);
            mob.setDamaged(true);
            mob.setDamagedTimer(10);
            mob.move(nx > 0 ? 3 : -3, ny > 0 ? 3 : -3, true);
            remove();
        }
        move();
        hitbox.setLocation((int) x + hitboxXOffset, (int) y + hitboxYOffset);
    }

    protected void move() {
        x += nx;
        y += ny;
        if (Vector2.getDistance(new Vector2((int) xOrigin, (int) yOrigin), new Vector2((int) x, (int) y)) > range) {
            remove();
        }
    }

    public void render() {
        ScreenImpl.getScreen().render((int) x, (int) y, (SpriteImpl) this.sprite, 1.0, false);
    }

}
