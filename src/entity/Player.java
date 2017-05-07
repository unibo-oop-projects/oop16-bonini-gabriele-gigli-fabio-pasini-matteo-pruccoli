package entity;

import java.awt.Rectangle;

import entity.mob.MobImpl;
import entity.projectile.NormalProjectile;
import entity.projectile.Projectile;
import entity.projectile.SuperProjectile;
import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteImpl;
import graphics.SpriteSheet;
import graphics.SpriteSheetImpl;
import input.keyBoardInput.KeyBoardInput;
import input.keyBoardInput.KeyBoardInputImpl;
import input.mouseInput.MouseInputImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Player extends MobImpl {

  private KeyBoardInputImpl input;
  private MouseInputImpl mouse;
  public static final AnimatedSprite DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_DOWN);
  private static final AnimatedSprite UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_UP);
  private static final AnimatedSprite LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_LEFT);
  private static final AnimatedSprite RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_RIGHT);
  private static final AnimatedSprite SWIMMING_DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 15, SpriteSheetImpl.PLAYER_SWIMMING_DOWN);
  private static final AnimatedSprite SWIMMING_UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 15, SpriteSheetImpl.PLAYER_SWIMMING_UP);
  private static final AnimatedSprite SWIMMING_LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 15, SpriteSheetImpl.PLAYER_SWIMMING_LEFT);
  private static final AnimatedSprite SWIMMING_RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 15, SpriteSheetImpl.PLAYER_SWIMMING_RIGHT);
  private static final AnimatedSprite ATTACK_DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_DOWN);
  private static final AnimatedSprite ATTACK_UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_UP);
  private static final AnimatedSprite ATTACK_LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_LEFT);
  private static final AnimatedSprite ATTACK_RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_RIGHT);
  private static final AnimatedSprite ATTACK_MOVING_DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_DOWN);
  private static final AnimatedSprite ATTACK_MOVING_UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_UP);
  private static final AnimatedSprite ATTACK_MOVING_LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_LEFT);
  private static final AnimatedSprite ATTACK_MOVING_RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_RIGHT);

  private AnimatedSprite animSprite = DOWN;
  private int fireRate = 0;
  private int speed = 1;
  private int maxHealth;

  public Player(final Vector2<Integer> position,final KeyBoardInputImpl input) {
    super(position, true, -1, null);
    this.input = input;
    hitboxOffset.set(-4,-1);
    hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 8, 8);
    sprite = animSprite.getSprite();
    renderXOffset = sprite.getDimension().getX() / 2;
    renderXOffsetEditor = sprite.getDimension().getX() / 4;
    maxHealth = health;
    setDamage(20);
}

public Player(final int levelColor,final String name) {
    super(new Vector2Impl<Integer>(0,0), true, levelColor, name);
    hitboxOffset.set(-4,-1);
    hitbox = new Rectangle(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY(), 8, 8);
    sprite = animSprite.getSprite();
    renderXOffset = sprite.getDimension().getX() / 2;
    renderXOffsetEditor = sprite.getDimension().getX() / 4;
    maxHealth = health;
}

  public void update() {
    
    if (level.getTile(tileCoordinate(position,new Vector2Impl<Integer>(0, 0))).isSwimmable()) {
          swimming = true;
      } else {
          swimming = false;
      }

      if (input != null) {

         if (input.isPressedSpace() && timer <= 0 && !swimming /*CORRETTO*/) {
              attacking = true;
              timer = 60;
              SoundImpl.sword.play(false);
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
              attack(); 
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

          Vector2Impl<Integer> pos = new Vector2Impl<>(0,0);

          if (input.isPressedUp()) {
              animSprite = UP;
              if (swimming) {
                  animSprite = SWIMMING_UP;
              }
              if (attacking) {
                 animSprite = ATTACK_MOVING_UP;
              }
              pos.setY(pos.getY()-speed);
          } else
              if (input.isPressedDown()) {
                  animSprite = DOWN;
                  if (swimming) {
                      animSprite = SWIMMING_DOWN;
                  }
                  if (attacking) {
                      animSprite = ATTACK_MOVING_DOWN;
                  }
                  pos.setY(pos.getY()+speed);
              }
          if (input.isPressedLeft()) {
              animSprite = LEFT;
              if (swimming) {
                  animSprite = SWIMMING_LEFT;
              }
              if (attacking) {
                  animSprite = ATTACK_MOVING_LEFT;
              }
              pos.setX(pos.getX()-speed);
              
          } else
              if (input.isPressedRight()) {
                  animSprite = RIGHT;
                  if (swimming) {
                      animSprite = SWIMMING_RIGHT;
                  }
                  if (attacking) {
                      animSprite = ATTACK_MOVING_RIGHT;
                  }
                  pos.setX(pos.getX()+speed);
              }
          super.update();
          hitbox.setLocation(position.getX() + hitboxOffset.getX(), position.getY() + hitboxOffset.getY());

          if (pos.getX() != 0 || pos.getY() != 0) {
              move(pos, false);
              walking = true;
          } else {
              walking = false;

          }
          
         clear();
         updateShooting();
      }
  }
  

  private void clear() {
      for (int i = 0; i < level.getProjectiles().size(); i++) {
          Projectile p = level.getProjectiles().get(i);
          if (p.isRemoved()) {
              level.getProjectiles().remove(i);
          }
      }
  }
  
  
  private void updateShooting() {
    if ((mouse.getButton() == 1 || mouse.getButton() == 3) && fireRate <= 0 && !swimming) {
      double dx = mouse.getX() - level.getPlayerXOffset();
      double dy = mouse.getY() - level.getPlayerYOffset();
      double dir = Math.atan2(dy, dx);
      //SE PREMO MOUSE SX NORMALPROJECTILE
      if (mouse.getButton() == 1) {
        SoundImpl.shot.play(false);
        shoot(new NormalProjectile(position,dir));
        fireRate = NormalProjectile.FIRE_RATE;
      }
      //SE PREMO MOUSE DX SUPERPROJECTILE
      if (mouse.getButton() == 3) {
        SoundImpl.Kamehameha.play(false);
        shoot(new SuperProjectile(position,dir));
        fireRate = SuperProjectile.FIRE_RATE;
      }
    }
}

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


}
