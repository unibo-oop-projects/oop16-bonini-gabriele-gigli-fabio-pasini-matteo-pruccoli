package entity.mob;

import java.awt.Rectangle;

import entity.Entity;
import graphics.Sprite;
import util.Vector2;

public interface Mob extends Entity {

    void move(Vector2<Integer> pos, boolean knockback);

    void renderBodies(boolean editor);

    void renderHeads(boolean editor);

    Sprite getAnimationSprite();

    int getRenderXOffset();

    int getHealth();

    void setHealth(int health);

    void setDamaged(boolean isDamaged);

    void setDamagedTimer(int timer);

    void setDamage(int danno);

    Rectangle getHitbox();

}
