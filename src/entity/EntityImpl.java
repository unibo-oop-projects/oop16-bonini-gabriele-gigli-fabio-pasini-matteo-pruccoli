package entity;

import java.awt.Rectangle;

import graphics.Sprite;
import level.Level;
import util.Vector2;
import util.Vector2Impl;


public class EntityImpl implements Entity{
  
  protected Sprite sprite;
  protected Vector2Impl position;
  private boolean removed;
  protected Level level;
  protected Rectangle hitbox;
  /*quanto è spostato il vertce passo del rettangolo di hitbox*/
  protected int hitboxXOffset;
  protected int hitboxYOffset;
  
  public EntityImpl() {
  }
  
  public EntityImpl(final Vector2Impl position) {
    this.position = new Vector2Impl(position);
  }
  
  @Override
  public void update() {
    // TODO Auto-generated method stub
    
  }
  
  @Override
  public void renderBodies() {
    // TODO Auto-generated method stub
    
  }
  
  @Override
  public void renderHeads() {
    // TODO Auto-generated method stub
    
  }
  
  @Override
  public void render() {
    // TODO Auto-generated method stub
    
  }
  
  @Override
  public void setTemove() {
    removed = true;
  }
  
  @Override
  public Vector2 getPosition() {
    return new Vector2Impl(this.position);
  }
 
  @Override
  public Sprite getSprite() {
    return this.sprite;
  }
  
  @Override
  public boolean isRemoved() {
    return this.removed;
  }
  
  @Override
  public void init(level.Level level) {
    this.level = level;
    
  }
  
  @Override
  public boolean tileCollision(Vector2Impl position) {
    /*se x < 0 direzione ovest*/
    if (xa < 0) {
      for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
          if (isSolidTile(position.getX() + (int) hitbox.getMinX(), position.getY() + y)) {
              return true;
          }
      }
  } else
      if (xa > 0) {
          for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
              if (isSolidTile(position.getX() + (int) hitbox.getMaxX(), position.getY() + y)) {
                  return true;
              }
          }
      }
    /*se y > 0 direzione nord*/
  if (ya > 0) {
      for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
          if (isSolidTile(position.getX() + x, position.getY() + (int) hitbox.getMaxY())) {
              return true;
          }
      }
  } else
      if (ya < 0) {
          for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
              if (isSolidTile(position.getX() + x, position.getY() + (int) hitbox.getMinY())) {
                  return true;
              }
          }
      }
  return false;
  }
  
}
