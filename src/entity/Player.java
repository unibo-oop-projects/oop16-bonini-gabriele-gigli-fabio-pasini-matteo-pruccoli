package entity;

import java.awt.Rectangle;

import entity.mob.MobImpl;
import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import graphics.SpriteSheet;
import graphics.SpriteSheetImpl;
import input.keyBoardInput.KeyBoardInput;
import input.keyBoardInput.KeyBoardInputImpl;
import input.mouseInput.MouseInputImpl;
import util.Vector2;
import util.Vector2Impl;

public class Player extends MobImpl {

  private KeyBoardInputImpl input;
  private MouseInputImpl mouse;
  private static final AnimatedSprite DOWN = new AnimatedSprite(SpriteSheetImpl.PLAYER_DOWN, 16, 16, 4, 5);
  private static final AnimatedSprite UP = new AnimatedSprite(SpriteSheetImpl.PLAYER_UP, 16, 16, 4, 5);
  private static final AnimatedSprite LEFT = new AnimatedSprite(SpriteSheetImpl.PLAYER_LEFT, 16, 16, 4, 5);
  private static final AnimatedSprite RIGHT = new AnimatedSprite(SpriteSheetImpl.PLAYER_RIGHT, 16, 16, 4, 5);
  private static final AnimatedSprite SWIMMING_DOWN = new AnimatedSprite(SpriteSheetImpl.PLAYER_SWIMMING_DOWN, 16, 16, 4, 15);
  private static final AnimatedSprite SWIMMING_UP = new AnimatedSprite(SpriteSheetImpl.PLAYER_SWIMMING_UP, 16, 16, 4, 15);
  private static final AnimatedSprite SWIMMING_LEFT = new AnimatedSprite(SpriteSheetImpl.PLAYER_SWIMMING_LEFT, 16, 16, 4, 15);
  private static final AnimatedSprite SWIMMING_RIGHT = new AnimatedSprite(SpriteSheetImpl.PLAYER_SWIMMING_RIGHT, 16, 16, 4, 15);
  /*private static final AnimatedSprite ATTACK_DOWN = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_DOWN, 16, 16, 3, 10);
  private static final AnimatedSprite ATTACK_UP = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_UP, 16, 16, 3, 10);
  private static final AnimatedSprite ATTACK_LEFT = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_LEFT, 16, 16, 3, 10);
  private static final AnimatedSprite ATTACK_RIGHT = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_RIGHT, 16, 16, 3, 10);
  private static final AnimatedSprite ATTACK_MOVING_DOWN = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_MOVING_DOWN, 16, 16, 4, 10);
  private static final AnimatedSprite ATTACK_MOVING_UP = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_MOVING_UP, 16, 16, 4, 10);
  private static final AnimatedSprite ATTACK_MOVING_LEFT = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_MOVING_LEFT, 16, 16, 4, 10);
  private static final AnimatedSprite ATTACK_MOVING_RIGHT = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_MOVING_RIGHT, 16, 16, 4, 10); */

  private AnimatedSprite animSprite = DOWN;
  private int fireRate = 0;
  private int speed = 1;
  private int maxHealth;

  public Player(Vector2<Integer> position, KeyBoardInputImpl input) {
      super(position, true, -1, null);
      this.input = input;
      hitboxXOffset = -4;
      hitboxYOffset = -1;
      hitbox = new Rectangle(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset, 8, 8);
      sprite = animSprite.getSprite();
      renderXOffset = sprite.width / 2;
      renderXOffsetEditor = sprite.width / 4;
      maxHealth = health;
  }

  public Player(int levelColor, String name) {
      super(new Vector2Impl<Integer>(0,0), true, levelColor, name);
      hitboxXOffset = -4;
      hitboxYOffset = -1;
      hitbox = new Rectangle(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset, 8, 8);
      sprite = animSprite.getSprite();
      renderXOffset = sprite.width / 2;
      renderXOffsetEditor = sprite.width / 4;
      maxHealth = health;
  }

  public void update() {

      if (level.getTile(position.tileCoordinate(0, 0)).isSwimmable()) {
          swimming = true;
          animSprite = SWIMMING_DOWN;
      } else {
          swimming = false;
      }

      if (input != null) {

         /* if (input.isPressedSpace() && timer <= 0) {
              attacking = true;
              timer = 60;
              if (dir == Direction.UP && !walking) {
                  animSprite = ATTACK_UP;
              }
              if (dir == Direction.DOWN && !walking) {
                  animSprite = ATTACK_DOWN;
              }
              if (dir == Direction.LEFT && !walking) {
                  animSprite = ATTACK_LEFT;
              }
              if (dir == Direction.RIGHT && !walking) {
                  animSprite = ATTACK_RIGHT;
              }
              attack(); */       // NON ATTACCA PER ORA RAVVICINATO
          }

          if (walking || swimming || attacking) {
              animSprite.update();
              if (attacking && animSprite.getCount() == 1) {
                  animSprite.resetCount();
                  attacking = false;
                  if (dir == Direction.UP) {
                      animSprite = UP;
                  }
                  if (dir == Direction.DOWN) {
                      animSprite = DOWN;
                  }
                  if (dir == Direction.LEFT) {
                      animSprite = LEFT;
                  }
                  if (dir == Direction.RIGHT) {
                      animSprite = RIGHT;
                  }
              }
          } else {
              animSprite.setFrame(0);
          }

          if (fireRate > 0) {
              fireRate--;
          }

          int xa = 0;
          int ya = 0;
          Vector2Impl<Integer> pos = new Vector2Impl<>(0,0);

          if (input.isPressedUp()) {
              animSprite = UP;
              if (swimming) {
                  animSprite = SWIMMING_UP;
              }
              if (attacking) {
                 // animSprite = ATTACK_MOVING_UP;
              }
              pos.setY(pos.getY()-speed);
          } else
              if (input.isPressedDown()) {
                  animSprite = DOWN;
                  if (swimming) {
                      animSprite = SWIMMING_DOWN;
                  }
                  if (attacking) {
                      //animSprite = ATTACK_MOVING_DOWN;
                  }
                  pos.setY(pos.getY()+speed);
              }
          if (input.isPressedLeft()) {
              animSprite = LEFT;
              if (swimming) {
                  animSprite = SWIMMING_LEFT;
              }
              if (attacking) {
                 // animSprite = ATTACK_MOVING_LEFT;
              }
              pos.setX(pos.getX()-speed);
              
          } else
              if (input.isPressedRight()) {
                  animSprite = RIGHT;
                  if (swimming) {
                      animSprite = SWIMMING_RIGHT;
                  }
                  if (attacking) {
                    //  animSprite = ATTACK_MOVING_RIGHT;
                  }
                  pos.setX(pos.getX()+speed);
              }
          super.update();
          hitbox.setLocation(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset);

          if (pos.getX() != 0 || pos.getY() != 0) {
              move(pos, false);
              walking = true;
          } else {
              walking = false;

          }

          //clear();
         // updateShooting();
      }
  
/*
  private void clear() {
      for (int i = 0; i < level.getProjectiles().size(); i++) {
          Projectile p = level.getProjectiles().get(i);
          if (p.isRemoved()) {
              level.getProjectiles().remove(i);
          }
      }
  }

  private void updateShooting() {

      if (mouse.getClickedButton() == 1 && fireRate <= 0) {
          double dx = mouse.getX() - level.getPlayerXOffset();
          double dy = mouse.getY() - level.getPlayerYOffset();
          double dir = Math.atan2(dy, dx);
          shoot(position.getX(), position.getY(), dir);
          fireRate = NormalProjectile.FIRE_RATE;
      }
  }
*/
  public SpriteImpl getAnimationSprite() {
      return animSprite.getSprite();
  }

  public int getMaxHealth() {
      return maxHealth;
  }
  
  public boolean isSwimming() {
    return this.swimming;
  }

  public KeyBoardInput getInput(){
      return input;
  }

  @Override
  public void render() {
    // TODO Auto-generated method stub
    
  }

}
