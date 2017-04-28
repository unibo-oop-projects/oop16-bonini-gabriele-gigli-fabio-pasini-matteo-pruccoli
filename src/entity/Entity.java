package entity;

import graphics.Sprite;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public interface Entity {
  
  void update();

  /*mette a true se deve essere rimosso*/
  void setRemove();

  Vector2Impl<Integer> getPosition();

  /*l'immagine da renderizzare*/
  Sprite getSprite();

  /*true se l' entità è da cancellare*/
  boolean isRemoved();

  /*per inizializzare l' entità dentro quel livello*/
  void init(Level level);

  boolean tileCollision(Vector2Impl<Integer> movement);
  
  //Mob mobCollision(int xa, int ya);
}
