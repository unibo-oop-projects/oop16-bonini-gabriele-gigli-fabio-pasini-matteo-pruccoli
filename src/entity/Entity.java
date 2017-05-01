package entity;

import graphics.Sprite;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public interface Entity {
  
  void update();
  
  void render();

  /*mette a true se deve essere rimosso*/
  void setTemove();

  Vector2<Integer> getPosition();

  /*l'immagine da renderizzare*/
  Sprite getSprite();

  /*true se l' entità è da cancellare*/
  boolean isRemoved();

  /*per inizializzare l' entità dentro quel livello*/
  void init(Level level);

  boolean tileCollision(Vector2<Integer> movement);
  
  //Mob mobCollision(int xa, int ya);
}
