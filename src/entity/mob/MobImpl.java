package entity.mob;

import java.util.List;
import java.util.Random;

import entity.Player;
import graphics.Sprite;
import level.Level;
import level.tile.Tile;
import util.Vector2;
import util.Vector2Impl;

public abstract class MobImpl implements Mob {

  protected boolean walking = false;
  protected boolean swimming = false;
  protected boolean attacking = false;
  protected boolean damaged = false;
  public final String name;
  public final int levelColor;
  protected boolean canSwim;
  protected int renderXOffset;
  protected int renderXOffsetEditor;
  Random random = new Random();
  protected int time = 0;
  protected int health = 100;
  public static final Mob[] ENEMIES = new Mob[] { new Player(0xFF00FF7B, "Player"), new Enemy(0xFFFF0000, "Enemy") };

  protected int timer;
  private int damagedTimer;

  protected enum Direction {
      UP, DOWN, LEFT, RIGHT;
  }

  protected Direction dir = Direction.DOWN;
  
  
  public MobImpl(Vector2 position, boolean canSwim, int levelColor, String name) {
    super();
    this.name = name;
    this.levelColor = levelColor;
    this.canSwim = canSwim;
}
  
  public void move(Vector2Impl pos, boolean knockback) {
   
    if (pos.getX() != 0 && pos.getY() != 0) {
        Vector2Impl pospass =new Vector2Impl (pos.getX(),pos.getY());
        pospass.setY(0);
        move(pos, false);
        pospass.set(0, pos.getY());
        move(pospass, false);
        return;
    }

    if (!knockback) {
        if (pos.getX() > 0) {
            dir = Direction.RIGHT;
        }
        if (pos.getX() < 0) {
            dir = Direction.LEFT;
        }
        if (pos.getY() > 0) {
            dir = Direction.DOWN;
        }
        if (pos.getY() < 0) {
            dir = Direction.UP;
        }
    }
   
    //se non c'è collisione con oggetti o mob, ti sposti
    if (!tileCollision(pos) && mobCollision(pos, false) == null) {
        position.setX(position.getX() + pos.getX());
        position.setY(position.getY() + pos.getY());
    }
}

public void update() {
    time++;
    timer--;
    damagedTimer--;
    if (damagedTimer == 0) {
        damaged = false;
    }
    if (health <= 0) {
        remove();
    }
}

public void renderBodies(boolean editor) {
    Sprite animationSprite = getAnimationSprite();
    sprite = new Sprite(animationSprite, animationSprite.width, animationSprite.height / 2, 0, 1);
    double light = level.getLightIntensity(position, this);
    if (light != -1) {
        if (damaged) {
            Screen.getScreen().render(position.getX() - (editor?renderXOffsetEditor:renderXOffset), position.getY(), sprite, light, true);
        } else {
            Screen.getScreen().render(position.getX() - (editor?renderXOffsetEditor:renderXOffset), position.getY(), sprite, light, false);
        }
    } else {
        if (damaged) {
            Screen.getScreen().render(position.getX() - (editor?renderXOffsetEditor:renderXOffset), position.getY(), sprite, 1.0, true);
        } else {
            Screen.getScreen().render(position.getX() - (editor?renderXOffsetEditor:renderXOffset), position.getY(), sprite, 1.0, false);
        }
    }
}

public void renderHeads(boolean editor) {
    Sprite animationSprite = getAnimationSprite();
    sprite = new Sprite(animationSprite, animationSprite.width, animationSprite.height / 2, 0, 0);
    double light = level.getLightIntensity(position, this);
    if (light != -1) {
        if (damaged) {
            Screen.getScreen().render(position.getX() - (editor?renderXOffsetEditor:renderXOffset), position.getY() - (sprite.height), sprite, light, true);
        } else {
            Screen.getScreen().render(position.getX() - (editor?renderXOffsetEditor:renderXOffset), position.getY() - (sprite.height), sprite, light, false);
        }
    } else {
        if (damaged) {
            Screen.getScreen().render(position.getX() - (editor?renderXOffsetEditor:renderXOffset), position.getY() - (sprite.height), sprite, 1.0, true);
        } else {
            Screen.getScreen().render(position.getX() - (editor?renderXOffsetEditor:renderXOffset), position.getY() - (sprite.height), sprite, 1.0, false);
        }
    }
}

protected boolean isSolidTile(int xa, int ya, int x, int y) {
    Tile newTile = level.getTile(new Vector2(Math.floorDiv(x + xa, Tile.TILE_SIZE), Math.floorDiv(y + ya, Tile.TILE_SIZE)));

    if (newTile.isSolid() || (!canSwim && newTile.isSwimmable())) {
        return true;
    }

    return false;
}

public abstract Sprite getAnimationSprite();

protected boolean attack() {
    List<Mob> mobs = level.getMobs(this, 20);

    for (Mob e : mobs) {
        if (dir == Direction.UP && e.position.getY() < position.getY() && position.getX() < e.getPosition().getX() + 4 && position.getX() > e.getPosition().getX() - 12) {
            e.move(0, -3, true);
            e.health -= random.nextInt(3) + 1;
            e.damaged = true;
            e.damagedTimer = 10;
            return true;
        }
        if (dir == Direction.DOWN && e.position.getY() > position.getY() && position.getX() < e.getPosition().getX() + 12 && position.getX() > e.getPosition().getX() - 4) {
            e.move(0, 3, true);
            e.health -= random.nextInt(3) + 1;
            e.damaged = true;
            e.damagedTimer = 10;
            return true;
        }
        if (dir == Direction.LEFT && e.position.getX() < position.getX() && position.getY() < e.getPosition().getY() + 5 && position.getY() > e.getPosition().getY() - 2) {
            e.move(-3, 0, true);
            e.health -= random.nextInt(3) + 1;
            e.damaged = true;
            e.damagedTimer = 10;
            return true;
        }
        if (dir == Direction.RIGHT && e.position.getX() > position.getX() && position.getY() < e.getPosition().getY() + 2 && position.getY() > e.getPosition().getY() - 5) {
            e.move(3, 0, true);
            e.health -= random.nextInt(3) + 1;
            e.damaged = true;
            e.damagedTimer = 10;
            return true;
        }
    }
    return false;

}

/*protected void shoot(double x, double y, double dir) {
    Projectile p = new NormalProjectile(x, y, dir);
    level.add(p);
}*/

public int getRenderXOffset() {
    return renderXOffset;
}

public int getHealth() {
    return health;
}

public void setHealth(int health) {
    this.health = health;
}

public void setDamaged(boolean isDamaged) {
    damaged = isDamaged;
}

public void setDamagedTimer(int timer) {
    damagedTimer = timer;
}

}
