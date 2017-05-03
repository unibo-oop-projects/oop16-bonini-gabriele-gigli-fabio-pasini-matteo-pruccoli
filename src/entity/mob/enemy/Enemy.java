package entity.mob.enemy;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import entity.mob.Mob;
import entity.mob.MobImpl;
import game.Game;
import graphics.AnimatedSprite;
import graphics.SpriteImpl;
import graphics.SpriteSheetImpl;
import level.tile.Tile;
import level.tile.TileImpl;
import util.Node;
import util.Vector2;
import util.Vector2Impl;

public class Enemy extends MobImpl{
  //sprite provvisorie
  public static final AnimatedSprite DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_DOWN);
  private static final AnimatedSprite UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_UP);
  private static final AnimatedSprite LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_LEFT);
  private static final AnimatedSprite RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 5, SpriteSheetImpl.PLAYER_RIGHT);
  private static final AnimatedSprite ATTACK_DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_DOWN);
  private static final AnimatedSprite ATTACK_UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_UP);
  private static final AnimatedSprite ATTACK_LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_LEFT);
  private static final AnimatedSprite ATTACK_RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 3, 10, SpriteSheetImpl.PLAYER_ATTACK_RIGHT);
  private static final AnimatedSprite ATTACK_MOVING_DOWN = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_DOWN);
  private static final AnimatedSprite ATTACK_MOVING_UP = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_UP);
  private static final AnimatedSprite ATTACK_MOVING_LEFT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_LEFT);
  private static final AnimatedSprite ATTACK_MOVING_RIGHT = new AnimatedSprite(new Vector2Impl<Integer>(16, 16), 4, 10, SpriteSheetImpl.PLAYER_ATTACK_MOVING_RIGHT);
  
  private AnimatedSprite enemySprite = null;
  private int speed = 1;
  private static final int HEIGHT_HITBOX = 6;
  private List<Node> path = null;
  private List<Integer> indices = Arrays.asList(1, 5, 7, 3, 2, 8, 6, 0);
  //per creare enemy
  public Enemy (final Vector2<Integer> position) {
    super(position, false, -1, null);
    super.hitboxXOffset = 0;
    super.hitboxYOffset = 0;
    super.hitbox = new Rectangle(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset, 
                                this.HEIGHT_HITBOX, this.HEIGHT_HITBOX);
    super.sprite = enemySprite.getSprite();
    //per spostare dal centro altrimenti si incastrerebbe nelle tile
    super.renderXOffset = sprite.getDimension().getX() / 4;
    super.renderXOffsetEditor = sprite.getDimension().getX() / 4;
  }

  //serve per creare una lista di enemy possibili
  public Enemy(final int levelColor, final String name) {
    super(new Vector2Impl<Integer>(0,0), false, levelColor, name);
    hitboxXOffset = 0;
    hitboxYOffset = 0;
    hitbox = new Rectangle(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset, 6, 6);
    sprite = enemySprite.getSprite();
    renderXOffset = sprite.getDimension().getX() / 4;
    renderXOffsetEditor = sprite.getDimension().getX() / 4;
  }
  
  @Override
  public SpriteImpl getAnimationSprite() {
    return this.enemySprite;
  }
  
  @Override
  public void update() {
    // indica di quanto mi muovo
    int xa = 0;
    int ya = 0;
    
    if (walking || attacking) {
      this.setWalkingSprite();
    } else {
      enemySprite.setFrame(0);
    }
    // parametri tilecoordinate sono l'offset
    Vector2<Integer> start = tileCoordinate(position, new Vector2Impl<Integer>(0, 0));
    Vector2<Integer> destination = tileCoordinate(level.getPlayer().getPosition(), new Vector2Impl<Integer>(0, 0));

    double distance = Vector2Impl.getDistance(position, level.getPlayer().getPosition());

    // calcolo cammino ogni 3 update per limitarne la velocità
    if (time % 3 == 0) {
      if (distance <= 200 && distance >= 15 && !level.getPlayer().isSwimming()) {
        path = findPath(start, destination);
      } else {
        path = null;
      }
    }

    if (path != null && path.size() > 0) {
      // prendo il primo passo da fare
      Node step = path.get(path.size() - 1);
   // controllo tramite pixel la localizzazione del mob rispetto al player, in questo caso se
      // sono sopra
      if (position.getY() < step.tile.getY() * TileImpl.TILE_SIZE) {
        enemySprite = DOWN;
        if (attacking) {
          //enemySprite = ATTACK_MOVING_DOWN;
        }
        // rallenta nemico
        ya += speed * (time % 2);
      }
      if (position.getY() > step.tile.getY() * TileImpl.TILE_SIZE) {
        enemySprite = UP;
        if (attacking) {
          //enemySprite = ATTACK_MOVING_UP;
        }
        ya -= speed * (time & 1);
      }
      if (position.getX() < step.tile.getX() * TileImpl.TILE_SIZE) {
        enemySprite = RIGHT;
        if (attacking) {
          //enemySprite = ATTACK_MOVING_RIGHT;
        }
        xa += speed * (time & 1);
      }
      if (position.getX() > step.tile.getX() * TileImpl.TILE_SIZE) {
        enemySprite = LEFT;
        if (attacking) {
          //enemySprite = ATTACK_MOVING_LEFT;
        }
        xa -= speed * (time & 1);
      }
    } else
      // se il player non è a raggio o se sta nuotando muovo il mob casualmente
      if (distance >= 15) {

        if (time % 60 == 0) {
          int n;
          Random random = new Random();
          n = random.nextInt(6);
          if (n <= 3) {
            // in base a n controlla se si può muovere
            if (n == 0 && !level.getTile(tileCoordinate(position ,new Vector2Impl<Integer>(0,1))).isSolid()
                && !level.getTile(tileCoordinate(position ,new Vector2Impl<Integer>(0,1))).isSwimmable()) {
              enemySprite = DOWN;
              ya += speed * (time % 2);
            }
            if (n == 1 && !level.getTile(tileCoordinate(position ,new Vector2Impl<Integer>(0,-1))).isSolid()
                && !level.getTile(tileCoordinate(position ,new Vector2Impl<Integer>(0,-1))).isSwimmable()) {
              enemySprite = UP;
              ya -= speed * (time % 2);
            }
            if (n == 2 && !level.getTile(tileCoordinate(position ,new Vector2Impl<Integer>(1,0))).isSolid()
                && !level.getTile(tileCoordinate(position ,new Vector2Impl<Integer>(1,0))).isSwimmable()) {
              enemySprite = RIGHT;
              xa += speed * (time % 2);
            }
            if (n == 3 && !level.getTile(tileCoordinate(position ,new Vector2Impl<Integer>(-1,0))).isSolid()
                && !level.getTile(tileCoordinate(position ,new Vector2Impl<Integer>(-1,0))).isSwimmable()) {
              enemySprite = LEFT;
              xa -= speed * (time % 2);
            }
          }
        }
      } else {
        if (timer % 30 == 0) { // eseguo solo una volta al secondo
          this.attacking = true;
          timer = 60;
          setSpriteAttack();
          // se non lo becco mi muovo verso di lui guardando la posizione del player
          if (!attack()) {
            if (level.getPlayer().getPosition().getY() < position.getY()) {
              dir = Direction.UP;
              ya -= speed;
            } else if (level.getPlayer().getPosition().getY() > position.getY()) {
              dir = Direction.DOWN;
              ya += speed;
            }
            if (level.getPlayer().getPosition().getX() < position.getX()) {
              dir = Direction.LEFT;
              xa -= speed;
            } else if (level.getPlayer().getPosition().getX() > position.getX()) {
              dir = Direction.RIGHT;
              xa += speed;
            }
          }
        }
      }
    // incrementa timer
    super.update();
    hitbox.setLocation(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset);
    if (xa != 0 || ya != 0) {
      move(new Vector2Impl<>(position.getX() + xa, position.getY() + ya), false);
      walking = true;
    }
}
  

  private List<Node> findPath(final Vector2<Integer> start, final Vector2<Integer> goal) {
    // fonte https://en.wikipedia.org/wiki/A*_search_algorithm
    List<Node> openList = new ArrayList<>(); // contiene i nodi che sto valutando
    List<Node> closedList = new ArrayList<>(); // contiene i nodi gia valutati
    // nodo attuale che sto valutando, start:tile partenza, poi nodo da quale arrivo, costo
    // dall'inizio del percorso in tile, costo da adesso a fine(distanza euclidea)
    Node current = new Node(start, null, 0, Vector2Impl.getDistance(start, goal));
    openList.add(current);
    while (openList.size() > 0) {
      // ordino nodi in base alla distanza, fcost distanza tot
      // lamba comparator
      Collections.sort(openList,
          (Node n0, Node n1) -> n0.fCost < n1.fCost ? -1 : n0.fCost > n1.fCost ? 1 : 0);
      current = openList.get(0);
      // se sono arrivato alla fine, ricreo il cammino all'inverso
      if (current.tile.equals(goal)) {
        List<Node> path = new ArrayList<>();
        while (current.parent != null) {
          path.add(current);
          current = current.parent;
        }
        openList.clear();
        closedList.clear();
        return path;
      }
      // se la current non è == a gola la metto tra i nodi valutati
      openList.remove(current);
      closedList.add(current);
      // 1000 tile limit
      if (closedList.size() > 1000) {
        break;
      }

      boolean[] solid = { false, false, false, false };
      Iterator<Integer> it = indices.iterator();
      while (it.hasNext()) {
        // verfico prima le tile adiaceti non oblique, perchè in caso fossero solide, le oblique
        // adiacenti alla tile solida non le prenderei neanche in considerazione
        int i = it.next();
        int xi = (i % 3) - 1;
        int yi = (i / 3) - 1;
        
        Vector2<Integer> vect = new Vector2Impl<>(current.tile.getX() + xi,
            current.tile.getY() + yi);
        // prendo la tile adiacente
        Tile at = Game.getLevel().getTile(vect);

        if (at == null) {
          continue;
        }

        if (at.isSolid() || at.isSwimmable()) {
          if (i == 1) {
            solid[0] = true;
          }
          if (i == 5) {
            solid[1] = true;
          }
          if (i == 7) {
            solid[2] = true;
          }
          if (i == 3) {
            solid[3] = true;
          }
          continue;
        }

        // guardo se la tile obliqua è adiacente a una tile solida, in tal caso non la considero
        if ((i == 2 && (solid[0] || solid[1])) || (i == 8 && (solid[1] || solid[2]))
            || (i == 6 && (solid[2] || solid[3])) || (i == 0 && (solid[3] || solid[0]))) {
          continue;
        }

        // costo passo che devo fare
        double gCost;
        if (xi != 0 && yi != 0) {
          gCost = current.gCost + 1.414;
        } else {
          gCost = current.gCost + 1;
        }

        // costa da tile adiacente a current(quella che sto considerando) alla fine
        double hCost = Vector2Impl.getDistance(vect, goal);
        // hcost costo da vect a fine, mentre gcost csto da current a vect, creo il nodo vect
        Node neighbour = new Node(vect, current, gCost, hCost);
        // guardo se nella lista dei nodi valutati è gia presente un nodo con le stesse coordinate
        // di neighbour ma costi differenti
        Node n = vecInList(closedList, vect);
        Node n1 = vecInList(openList, vect);
        // se l'ho gia considerato continuo a controllare gli altri
        if (n != null) {
          continue;
        }
        // se non l'ho considerato allora lo aggiungo alla openlist
        if (n1 == null) {
          openList.add(neighbour);
        } else
          // se c'è gia controllo se fcost delle tile adiacenti a quella che sto considerando è
          // maggiore di fcost del nodo uguale a neighbour che c'è gia
          if (gCost + hCost >= n1.fCost) {
            continue;
          } else {
            openList.remove(n1);
            openList.add(neighbour);
          }
      }

    }
    closedList.clear();
    return null;
  }

  private Node vecInList(List<Node> list, Vector2<Integer> vector) {
    for (Node n : list) {
      if (n.tile.equals(vector)) {
        return n;
      }
    }
    return null;
  }
  
  private void setWalkingSprite() {
    enemySprite.update();
    // get count non fa ripartire animazione finche non è finita
    if (attacking && enemySprite.getCount() == 1) {
      enemySprite.resetCount();
      this.attacking = false;
      if (dir == Direction.UP) {
        enemySprite = UP;
      }
      if (dir == Direction.DOWN) {
        enemySprite = DOWN;
      }
      if (dir == Direction.LEFT) {
        enemySprite = LEFT;
      }
      if (dir == Direction.RIGHT) {
        enemySprite = RIGHT;
      }
    }
  }
  
  private void setSpriteAttack() {
    if (dir == Direction.UP && attacking && !walking) {
      //enemySprite = ATTACK_UP;
    }
    if (dir == Direction.DOWN && attacking && !walking) {
      //enemySprite = ATTACK_DOWN;
    }
    if (dir == Direction.LEFT && attacking && !walking) {
      //enemySprite = ATTACK_LEFT;
    }
    if (dir == Direction.RIGHT && attacking && !walking) {
      //enemySprite = ATTACK_RIGHT;
    }
  }

}
