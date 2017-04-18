package entity.mob;

import entity.Entity;
import util.Vector2Impl;


public interface Mob extends Entity {
  
  void move(Vector2Impl pos, boolean knockback);
  
  void renderBodies(boolean editor);
  
  void renderHeads(boolean editor);
 
  int getRenderXOffset();
  
  int getHealth();
  
  void setHealth(int health);
  
  void setDamaged(boolean isDamaged);
  
  void setDamagedTimer(int timer);

  boolean attack();
}
