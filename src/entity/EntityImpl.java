package entity;

import java.awt.Rectangle;

import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import level.tile.Tile;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;


public abstract class EntityImpl implements Entity{
  
  protected SpriteImpl sprite;
  protected Vector2Impl<Integer> position;
  private boolean removed;
  protected Level level;
  protected Rectangle hitbox;
  /*quanto è spostato il vertice alto del rettangolo di hitbox*/
  protected int hitboxXOffset;
  protected int hitboxYOffset;
  
  public EntityImpl() {
  }
  
  public EntityImpl(final Vector2Impl<Integer> position) {
    this.position = new Vector2Impl<Integer>(position);
  }
  
  @Override
  public void setRemove() {
    removed = true;
  }
  
  @Override
  public Vector2Impl<Integer> getPosition() {
    return new Vector2Impl<Integer>(this.position);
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
  public boolean tileCollision(Vector2Impl<Integer> movement) {
    /* se x < 0 direzione ovest */
    if (movement.getX() < 0) {
      for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
        if (isSolidTile((int) movement.getX() + (int) hitbox.getMinX(),
            (int) movement.getY() + y)) {
          return true;
        }
      }
    } else if (movement.getX() > 0) {
      for (int y = (int) hitbox.getMinY(); y < (int) hitbox.getMaxY(); y++) {
        if (isSolidTile((int) movement.getX() + (int) hitbox.getMaxX(),
            (int) movement.getY() + y)) {
          return true;
        }
      }
    }
    /* se y > 0 direzione nord */
    if (movement.getY() > 0) {
      for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
        if (isSolidTile((int) movement.getX() + x,
            (int) movement.getY() + (int) hitbox.getMaxY())) {
          return true;
        }
      }
    } else if (movement.getY() < 0) {
      for (int x = (int) hitbox.getMinX(); x < (int) hitbox.getMaxX(); x++) {
        if (isSolidTile((int) movement.getX() + x,
            (int) movement.getY() + (int) hitbox.getMinY())) {
          return true;
        }
      }
    }
    return false;
  }
  
  /*position è la posizione in cui si sposterà l'entità, la posizione va divisa per la grandezza della tile per capire
    in quale tile si troverà*/
  protected boolean isSolidTile(int positionX, int positionY) {
    Tile newTile = level.getTile(new Vector2Impl<Integer>(Math.floorDiv(positionX, TileImpl.TILE_SIZE), Math.floorDiv(positionY, TileImpl.TILE_SIZE)));
    return newTile.isSolid();
  }
}
