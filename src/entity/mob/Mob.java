package entity.mob;

import entity.Entity;


public interface Mob extends Entity {
  
  void move(int xa, int ya, boolean knockback);
  
  void renderBodies(boolean editor);
  
  void renderHeads(boolean editor);
 
  int getRenderXOffset();
  
  int getHealth();
  
  void setHealth(int health);
  
  void setDamaged(boolean isDamaged);
  
  void setDamagedTimer(int timer);

  boolean attack();
}
