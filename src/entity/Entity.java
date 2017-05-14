package entity;

import java.awt.Rectangle;

import entity.mob.Mob;
import graphics.Sprite;
import level.Level;
import util.Vector2;

public interface Entity {

    void update();

    /* mette a true se deve essere rimosso */
    void setRemove();

    Vector2<Integer> getPosition();

    /* l'immagine da renderizzare */
    Sprite getSprite();

    /* true se l' entità è da cancellare */
    boolean isRemoved();

    /* per inizializzare l' entità dentro quel livello */
    void init(Level level);

    /* serve a vedere se sono sopra ad una certa tile con un offset */
    boolean tileCollision(Vector2<Integer> movement);

    /* guarda se collido con un mob */
    Mob mobCollision(Vector2<Integer> position, final boolean projectile);
    
    Rectangle getHitbox();
}
