package entity.mob;

import entity.Entity;
import util.Vector2;


public interface Mob extends Entity {
  
  void move(int xa, int ya, boolean knockback);
  
  void renderBodies(boolean editor);
  
  void renderHeads(boolean editor);
  
  boolean isSolidTile(Vector2 x, Vector2 y);
  
  boolean attack();
  
  void shoot(Vector2 coord, double dir);
  
  int getRenderXOffset();
  
  int getHealth();
  
  void setHealth(int health);
  
  void setDamaged(boolean isDamaged);
  
  void setDamagedTimer(int timer);
}
