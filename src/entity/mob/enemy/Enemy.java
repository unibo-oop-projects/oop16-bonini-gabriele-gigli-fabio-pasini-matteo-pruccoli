package entity.mob.enemy;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import entity.mob.MobImpl;
import game.Game;
import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteSheetImpl;
import level.tile.Tile;
import level.tile.TileImpl;
import util.Node;
import util.Vector2;
import util.Vector2Impl;

public class Enemy extends MobImpl {
    // sprite provvisorie
    public static final AnimatedSprite DOWN = new AnimatedSprite(new Dimension(16, 16), 4, 5,
            SpriteSheetImpl.ENEMY_DOWN);
    private static final AnimatedSprite UP = new AnimatedSprite(new Dimension(16, 16), 4, 5, SpriteSheetImpl.ENEMY_UP);
    private static final AnimatedSprite LEFT = new AnimatedSprite(new Dimension(16, 16), 4, 5,
            SpriteSheetImpl.ENEMY_LEFT);
    private static final AnimatedSprite RIGHT = new AnimatedSprite(new Dimension(16, 16), 4, 5,
            SpriteSheetImpl.ENEMY_RIGHT);

    // aggiunte:::
    public static final AnimatedSprite ATTACK_DOWN = new AnimatedSprite(new Dimension(16, 16), 3, 5,
            SpriteSheetImpl.ENEMY_ATTACK_DOWN);
    public static final AnimatedSprite ATTACK_UP = new AnimatedSprite(new Dimension(16, 16), 3, 5,
            SpriteSheetImpl.ENEMY_ATTACK_UP);
    public static final AnimatedSprite ATTACK_LEFT = new AnimatedSprite(new Dimension(16, 16), 3, 5,
            SpriteSheetImpl.ENEMY_ATTACK_LEFT);
    public static final AnimatedSprite ATTACK_RIGHT = new AnimatedSprite(new Dimension(16, 16), 3, 5,
            SpriteSheetImpl.ENEMY_ATTACK_RIGHT);

    private static final int DISTANCE_TO_ATTACK = 15;
    private AnimatedSprite enemySprite = DOWN;
    private List<Node> path = null;
    private List<Integer> indices = Arrays.asList(1, 5, 7, 3, 2, 8, 6, 0);
    private int n;

    // per creare enemy
    public Enemy(final Vector2<Integer> position) {
        super(position, false, -1, null);
        super.hitbox = new Rectangle(position.getX(), position.getY(), 8, 8);
        super.sprite = enemySprite.getSprite();
        // per spostare dal centro altrimenti si incastrerebbe nelle tile
        super.renderXOffset = (int) sprite.getDimension().getWidth() / 4;
    }

    // serve per creare una lista di enemy possibili
    public Enemy(final int levelColor, final String name) {
        super(new Vector2Impl<Integer>(0, 0), false, levelColor, name);
        hitbox = new Rectangle(position.getX(), position.getY(), 8, 8);
        sprite = enemySprite.getSprite();
        renderXOffset = (int) sprite.getDimension().getWidth() / 4;
    }

    @Override
    public Sprite getAnimationSprite() {
        return this.enemySprite.getSprite();
    }

    @Override
    public void update() {

        if (level.getPlayer() != null && level.getPlayer().getInput() != null) {
            if (walking || attacking) {
                enemySprite.update();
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

            Vector2<Integer> start = tileCoordinate(position, new Vector2Impl<Integer>(0, 0));
            Vector2<Integer> destination = tileCoordinate(level.getPlayer().getPosition(),
                    new Vector2Impl<Integer>(0, 0));
            double distance = Vector2Impl.getDistance(position, level.getPlayer().getPosition());
            if (time % 4 == 0) {
                if (distance <= 200 && distance >= Enemy.DISTANCE_TO_ATTACK && hitTimer <= 0
                        && !level.getPlayer().isSwimming()) {
                    path = findPath(start, destination);
                } else {
                    path = null;
                }
            }

            if (path != null && path.size() > 0) {
                // primo passo da fare
                Node step = path.get(path.size() - 1);
                // controllo traite la posizione in pixel la locazione del mob
                // rispetto al player, in questo caso guardo se sono sopra
                if (position.getY() < step.tile.getY() * TileImpl.TILE_SIZE) {
                    enemySprite = DOWN;
                    if (attacking) {
                        // attacca verso il baso, ATTACK_MOVING_DOWN
                        enemySprite = DOWN;
                    }
                    // rallento l'enemy
                    movement.setY(movement.getX() + (time % 2));
                }
                if (position.getY() > step.tile.getY() * TileImpl.TILE_SIZE) {
                    enemySprite = UP;
                    if (attacking) {
                        enemySprite = UP;
                    }
                    movement.setY(movement.getY() - (time % 2));
                }
                if (position.getX() < step.tile.getX() * TileImpl.TILE_SIZE) {
                    enemySprite = RIGHT;
                    if (attacking) {
                        enemySprite = RIGHT;
                    }
                    movement.setX(movement.getX() + (time % 2));
                }
                if (position.getX() > step.tile.getX() * TileImpl.TILE_SIZE) {
                    enemySprite = LEFT;
                    if (attacking) {
                        enemySprite = LEFT;
                    }
                    movement.setX(movement.getX() - (time % 2));
                }
            } else if (distance >= Enemy.DISTANCE_TO_ATTACK) {
                // se il player non è a raggio o se sta nuotando, muovo l'enemy
                // casualmete
                if (time % 30 == 0) {
                    n = random.nextInt(6);
                }

                if (n <= 3) {
                    if (n == 0 && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, 1))).isSolid()
                            && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, 1))).isSwimmable()) {
                        enemySprite = DOWN;
                        movement.setY(movement.getX() + (time & 1));
                    }
                    if (n == 1 && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, -1))).isSolid()
                            && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(0, -1)))
                                    .isSwimmable()) {
                        enemySprite = UP;
                        movement.setY(movement.getX() - (time & 1));
                    }
                    if (n == 2 && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(1, 0))).isSolid()
                            && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(1, 0))).isSwimmable()) {
                        enemySprite = RIGHT;
                        movement.setX(movement.getX() + (time & 1));
                    }
                    if (n == 3 && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(-1, 0))).isSolid()
                            && !level.getTile(tileCoordinate(position, new Vector2Impl<Integer>(-1, 0)))
                                    .isSwimmable()) {
                        enemySprite = LEFT;
                        movement.setX(movement.getX() - (time & 1));
                    }
                }
            } else {
                if (timer <= 0) {
                    attacking = true;
                    timer = 30;
                    if (dir == Direction.UP && attacking && !walking) {
                        // ATTACCA VERSO ALTO ATTACK_UP
                        enemySprite = ATTACK_UP; // AGGIUNTE ATTACK_wd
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
                    int diff;
                    if (hitTimer <= 0) {
                        if (!attack()) {
                            if (level.getPlayer().getPosition().getY() < position.getY()) {
                                diff = Math.abs(level.getPlayer().getPosition().getY() - position.getY());
                                dir = Direction.UP;
                                if (diff == 1) {
                                    movement.setY(movement.getY() - 1);
                                } else {
                                    movement.setY(movement.getY() - 2);
                                }
                            } else if (level.getPlayer().getPosition().getY() > position.getY()) {
                                diff = Math.abs(level.getPlayer().getPosition().getY() - position.getY());
                                dir = Direction.DOWN;
                                if (diff == 1) {
                                    movement.setY(movement.getY() + 1);
                                } else {
                                    movement.setY(movement.getY() + 2);
                                }
                            }
                            if (level.getPlayer().getPosition().getX() < position.getX()) {
                                diff = Math.abs(level.getPlayer().getPosition().getX() - position.getX());
                                dir = Direction.LEFT;
                                if (diff == 1) {
                                    movement.setX(movement.getX() - 1);
                                } else {
                                    movement.setX(movement.getX() - 2);
                                }
                            } else if (level.getPlayer().getPosition().getX() > position.getX()) {
                                diff = Math.abs(level.getPlayer().getPosition().getX() - position.getX());
                                dir = Direction.RIGHT;
                                if (diff == 1) {
                                    movement.setX(movement.getX() + 1);
                                } else {
                                    movement.setX(movement.getX() + 2);
                                }
                            }
                        } else {
                            hitTimer = 60;
                        }
                    } else {
                        if (level.getPlayer().getPosition().getY() < position.getY()) {
                            diff = Math.abs(level.getPlayer().getPosition().getY() - position.getY());
                            dir = Direction.UP;
                            if (diff == 1) {
                                movement.setY(movement.getY() - 1);
                            } else {
                                movement.setY(movement.getY() - 2);
                            }
                        } else if (level.getPlayer().getPosition().getY() > position.getY()) {
                            diff = Math.abs(level.getPlayer().getPosition().getY() - position.getY());
                            dir = Direction.DOWN;
                            if (diff == 1) {
                                movement.setY(movement.getY() + 1);
                            } else {
                                movement.setY(movement.getY() + 2);
                            }
                        }
                        if (level.getPlayer().getPosition().getX() < position.getX()) {
                            diff = Math.abs(level.getPlayer().getPosition().getX() - position.getX());
                            dir = Direction.LEFT;
                            if (diff == 1) {
                                movement.setX(movement.getX() - 1);
                            } else {
                                movement.setX(movement.getX() - 2);
                            }
                        } else if (level.getPlayer().getPosition().getX() > position.getX()) {
                            diff = Math.abs(level.getPlayer().getPosition().getX() - position.getX());
                            dir = Direction.RIGHT;
                            if (diff == 1) {
                                movement.setX(movement.getX() + 1);
                            } else {
                                movement.setX(movement.getX() + 2);
                            }
                        }
                    }

                }
            }
            // INCREMENTA TIMER
            super.update();
            if (movement.getX() != 0 || movement.getY() != 0) {
                move(movement, false);
                movement.set(0, 0);
                walking = true;
            } else if ((time & 1) == 0)
                walking = false;
        }

    }

    private List<Node> findPath(final Vector2<Integer> start, final Vector2<Integer> goal) {
        // fonte https://en.wikipedia.org/wiki/A*_search_algorithm
        List<Node> openList = new ArrayList<>(); // contiene i nodi che sto
                                                 // valutando
        List<Node> closedList = new ArrayList<>(); // contiene i nodi gia
                                                   // valutati
        // nodo attuale che sto valutando, start:tile partenza, poi nodo da
        // quale arrivo, costo
        // dall'inizio del percorso in tile, costo da adesso a fine(distanza
        // euclidea)
        Node current = new Node(start, null, 0, Vector2Impl.getDistance(start, goal));
        openList.add(current);
        while (openList.size() > 0) {
            // ordino nodi in base alla distanza, fcost distanza tot
            // lamba comparator
            Collections.sort(openList, (Node n0, Node n1) -> n0.fCost < n1.fCost ? -1 : n0.fCost > n1.fCost ? 1 : 0);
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
                // verfico prima le tile adiaceti non oblique, perchè in caso
                // fossero solide, le oblique
                // adiacenti alla tile solida non le prenderei neanche in
                // considerazione
                int i = it.next();
                int xi = (i % 3) - 1;
                int yi = (i / 3) - 1;

                Vector2<Integer> vect = new Vector2Impl<>(current.tile.getX() + xi, current.tile.getY() + yi);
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

                // guardo se la tile obliqua è adiacente a una tile solida, in
                // tal caso non la considero
                if ((i == 2 && (solid[0] || solid[1])) || (i == 8 && (solid[1] || solid[2]))
                        || (i == 6 && (solid[2] || solid[3])) || (i == 0 && (solid[3] || solid[0]))) {
                    continue;
                }

                // costo passo che devo fare
                double gCost;
                if (xi != 0 && yi != 0) {
                    gCost = current.gCost + 1;
                } else {
                    gCost = current.gCost + 1.01;
                }

                // costa da tile adiacente a current(quella che sto
                // considerando) alla fine
                double hCost = Vector2Impl.getDistance(vect, goal);
                // hcost costo da vect a fine, mentre gcost csto da current a
                // vect, creo il nodo vect
                Node neighbour = new Node(vect, current, gCost, hCost);
                // guardo se nella lista dei nodi valutati è gia presente un
                // nodo con le stesse coordinate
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
                // se c'è gia controllo se fcost delle tile adiacenti a quella
                // che sto considerando è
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

}
