package entity.mob.enemy;

import java.awt.Rectangle;
import java.util.Arrays;
import java.util.List;
import entity.mob.MobImpl;
import graphics.AnimatedSprite;
import graphics.SpriteImpl;
import graphics.SpriteSheetImpl;
import level.tile.Tile;
import util.Vector2Impl;

public class Enemy extends MobImpl{
  public static final AnimatedSprite DOWN = new AnimatedSprite(SpriteSheetImpl.PLAYER_DOWN, 16, 16, 4, 5);
  private static final AnimatedSprite UP = new AnimatedSprite(SpriteSheetImpl.PLAYER_UP, 16, 16, 4, 5);
  private static final AnimatedSprite LEFT = new AnimatedSprite(SpriteSheetImpl.PLAYER_LEFT, 16, 16, 4, 5);
  private static final AnimatedSprite RIGHT = new AnimatedSprite(SpriteSheetImpl.PLAYER_RIGHT, 16, 16, 4, 5);
  private static final AnimatedSprite ATTACK_DOWN = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_DOWN, 16, 16, 3, 10);
  private static final AnimatedSprite ATTACK_UP = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_UP, 16, 16, 3, 10);
  private static final AnimatedSprite ATTACK_LEFT = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_LEFT, 16, 16, 3, 10);
  private static final AnimatedSprite ATTACK_RIGHT = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_RIGHT, 16, 16, 3, 10);
  private static final AnimatedSprite ATTACK_MOVING_DOWN = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_MOVING_DOWN, 16, 16, 4, 10);
  private static final AnimatedSprite ATTACK_MOVING_UP = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_MOVING_UP, 16, 16, 4, 10);
  private static final AnimatedSprite ATTACK_MOVING_LEFT = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_MOVING_LEFT, 16, 16, 4, 10);
  private static final AnimatedSprite ATTACK_MOVING_RIGHT = new AnimatedSprite(SpriteSheetImpl.PLAYER_ATTACK_MOVING_RIGHT, 16, 16, 4, 10);
  
  private AnimatedSprite enemySprite = null;
  private int speed = 1;
  private static final int HEIGHT_HITBOX = 6;
  private List<Node> path = null;
  private List<Integer> indices = Arrays.asList(1, 5, 7, 3, 2, 8, 6, 0);
  //per creare enemy
  public Enemy (final Vector2Impl<Integer> position) {
    super(position, false, -1, null);
    super.hitboxXOffset = 0;
    super.hitboxYOffset = 0;
    super.hitbox = new Rectangle(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset, this.HEIGHT_HITBOX, this.HEIGHT_HITBOX);
    super.sprite = enemySprite.getSprite();
    //per spostare dal centro altrimenti si incastrerebbe nelle tile
    super.renderXOffset = sprite.width / 4;
    super.renderXOffsetEditor = sprite.width / 4;
  }

  //serve per creare una lista di enemy possibili
  public Enemy(final int levelColor, final String name) {
    super(new Vector2Impl<Integer>(0,0), false, levelColor, name);
    this.damage = 0;
    hitboxXOffset = 0;
    hitboxYOffset = 0;
    hitbox = new Rectangle(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset, 6, 6);
    sprite = enemySprite.getSprite();
    renderXOffset = sprite.width / 4;
    renderXOffsetEditor = sprite.width / 4;
  }
  
  @Override
  public SpriteImpl getAnimationSprite() {
    return this.enemySprite;
  }
  
  @Override
  public void update() {
      if (walking || attacking) {
          enemySprite.update();
          //get count non fa ripartire animazione finche non è finita
          if (attacking && enemySprite.getCount() == 1) {
              enemySprite.resetCount();
              attacking = false;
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
      } else {
          enemySprite.setFrame(0);
      }

      //indicazo di quanto mi muovo
      int xa = 0;
      int ya = 0;
      //parametri tilecoordinate sono l'offset
      Vector2Impl<Integer> start = position.tileCoordinate(0, 0);
      Vector2Impl<Integer> destination = level.getPlayer().getPosition().tileCoordinate(0, 0);
      double distance = Vector2Impl.getDistance(position, level.getPlayer().getPosition());
      
      //calcolo cammino ogni 3 update
      if (time % 3 == 0) {
          if (distance <= 200 && distance >= 15 && !level.getPlayer().isSwimming()) {
              path = findPath(start, destination);
          } else {
              path = null;
          }
      }

      if (path != null && path.size() > 0) {
        //prendo il primo passo da fare
          Node step = path.get(path.size() - 1);
          //controllo tramite pixel la localizzazione del mob rispetto al player, in questo caso se sono sopra
          if (position.getY() < step.tile.getY() * Tile.TILE_SIZE) {
              enemySprite = DOWN;
              if (attacking) {
                  enemySprite = ATTACK_MOVING_DOWN;
              }
              //rallenta nemico
              ya += speed * (time & 1);
          }
          if (position.getY() > step.tile.getY() * Tile.TILE_SIZE) {
              enemySprite = UP;
              if (attacking) {
                  enemySprite = ATTACK_MOVING_UP;
              }
              ya -= speed * (time & 1);
          }
          if (position.getX() < step.tile.getX() * Tile.TILE_SIZE) {
              enemySprite = RIGHT;
              if (attacking) {
                  enemySprite = ATTACK_MOVING_RIGHT;
              }
              xa += speed * (time & 1);
          }
          if (position.getX() > step.tile.getX() * Tile.TILE_SIZE) {
              enemySprite = LEFT;
              if (attacking) {
                  enemySprite = ATTACK_MOVING_LEFT;
              }
              xa -= speed * (time & 1);
          }
      } else
        //se il player non è a raggio o se sta nuotando
          if (distance >= 15) {
              if (time % 60 == 0) {
                  n = random.nextInt(6);
              }

              if (n <= 3) {
                //in base a n controlla se si può muovere
                  if (n == 0 && !level.getTile(position.tileCoordinate(0, 1)).isSolid() && !level.getTile(position.tileCoordinate(0, 1)).isSwimmable()) {
                      enemySprite = DOWN;
                      ya += speed * (time & 1);
                  }
                  if (n == 1 && !level.getTile(position.tileCoordinate(0, -1)).isSolid() && !level.getTile(position.tileCoordinate(0, -1)).isSwimmable()) {
                      enemySprite = UP;
                      ya -= speed * (time & 1);
                  }
                  if (n == 2 && !level.getTile(position.tileCoordinate(1, 0)).isSolid() && !level.getTile(position.tileCoordinate(1, 0)).isSwimmable()) {
                      enemySprite = RIGHT;
                      xa += speed * (time & 1);
                  }
                  if (n == 3 && !level.getTile(position.tileCoordinate(-1, 0)).isSolid() && !level.getTile(position.tileCoordinate(-1, 0)).isSwimmable()) {
                      enemySprite = LEFT;
                      xa -= speed * (time & 1);
                  }
              }
          } else {
              if (timer <= 0) {
                  attacking = true;
                  timer = 60;
                  if (dir == Direction.UP && attacking && !walking) {
                      enemySprite = ATTACK_UP;
                  }
                  if (dir == Direction.DOWN && attacking && !walking) {
                      enemySprite = ATTACK_DOWN;
                  }
                  if (dir == Direction.LEFT && attacking && !walking) {
                      enemySprite = ATTACK_LEFT;
                  }
                  if (dir == Direction.RIGHT && attacking && !walking) {
                      enemySprite = ATTACK_RIGHT;
                  }
                  //se non lo becco mi muovo verso di lui guardando la posizione del player
                  if (!attack()) {
                      if (level.getPlayer().getPosition().getY() < position.getY()) {
                          dir = Direction.UP;
                          ya -= speed;
                      } else
                          if (level.getPlayer().getPosition().getY() > position.getY()) {
                              dir = Direction.DOWN;
                              ya += speed;
                          }
                      if (level.getPlayer().getPosition().getX() < position.getX()) {
                          dir = Direction.LEFT;
                          xa -= speed;
                      } else
                          if (level.getPlayer().getPosition().getX() > position.getX()) {
                              dir = Direction.RIGHT;
                              xa += speed;
                          }
                  }
              }
          }
      //incrementa timer
      super.update();
      
      hitbox.setLocation(position.getX() + hitboxXOffset, position.getY() + hitboxYOffset);

      if (xa != 0 || ya != 0) {
          move(xa, ya, false);
          walking = true;
      } else
          if ((time & 1) == 0)
              walking = false;

  
}
  

  private List<Node> findPath(final Vector2Impl<Integer> start, final Vector2Impl<Integer> goal) {
    // fonte https://en.wikipedia.org/wiki/A*_search_algorithm
    List<Node> openList = new ArrayList<>(); //contiene i nodi che sto valutando
    List<Node> closedList = new ArrayList<>(); //contiene i nodi gia valutati
    //nodo attuale che sto valutando, start:tile partenza, poi nodo da quale arrivo, costo dall'inizio del percorso in tile, costo da adesso a fine(distanza euclidea)
    Node current = new Node(start, null, 0, Vector2Impl.getDistance(start, goal));
    openList.add(current);
    while (openList.size() > 0) {
      //ordino  nodi in base alla distanza, fcost distanza tot
      //lamba comparator
        Collections.sort(openList, (Node n0, Node n1) -> n0.fCost < n1.fCost ? -1 : n0.fCost > n1.fCost ? 1 : 0);
        current = openList.get(0);
        //se sono arrivato alla fine, ricreo il cammino all'inverso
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
        //se la current non è == a gola la metto tra i nodi valutati
        openList.remove(current);
        closedList.add(current);
        //1000 tile limit
        if (closedList.size() > 1000) {
            break;
        }
        
        boolean[] solid = { false, false, false, false };
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
          //verfico prima le tile adiaceti non oblique, perchè in caso fossero solide, le oblique adiacenti alla tile solida non le prenderei neanche in considerazione
            int i = it.next();
            int xi = (i % 3) - 1;
            int yi = (i / 3) - 1;
            Vector2Impl<Integer> vect = new Vector2Impl<>(current.tile.getX() + xi, current.tile.getY() + yi);
            //Level deve essere oggetto statico, prendo la tile adiacente
            //Tile at = Level.getTile(vect);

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

            //guardo se la tile obliqua è adiacente a una tile solida, in tal caso non la considero
            if ((i == 2 && (solid[0] || solid[1])) || (i == 8 && (solid[1] || solid[2])) || (i == 6 && (solid[2] || solid[3])) || (i == 0 && (solid[3] || solid[0]))) {
                continue;
            }

            //costo passo che devo fare
            double gCost;
            if (xi != 0 && yi != 0) {
                gCost = current.gCost + 1.414;
            } else {
                gCost = current.gCost + 1;
            }

            //costa da  tile adiacente a current(quella che sto considerando) alla fine
            double hCost = Vector2Impl.getDistance(vect, goal);
            //hcost costo da vect a fine, mentre gcost csto da current a vect, creo il nodo vect
            Node neighbour = new Node(vect, current, gCost, hCost);
            //guardo se nella lista dei nodi valutati è gia presente un nodo con le stesse coordinate di neighbour ma costi differenti
            Node n = vecInList(closedList, vect);
            Node n1 = vecInList(openList, vect);
            //se l'ho gia considerato continuo a controllare gli altri
            if (n != null) {
                continue;
            }
            //se non l'ho considerato allora lo aggiungo alla openlist 
            if (n1 == null) {
                openList.add(neighbour);
            } else
              //se c'è gia controllo se fcost delle tile adiacenti a quella che sto considerando è maggiore di fcost del nodo uguale a neighbour che c'è gia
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

private Node vecInList(List<Node> list, Vector2Impl<Integer> vector) {
    for (Node n : list) {
        if (n.tile.equals(vector)) {
            return n;
        }
    }
    return null;
}
}
