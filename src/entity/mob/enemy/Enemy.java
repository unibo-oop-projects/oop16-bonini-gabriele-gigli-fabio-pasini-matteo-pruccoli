package entity.mob.enemy;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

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
    private static final int DISTANCE_TO_ATTACK = 15;
    private List<Node> path = null;
    private final List<Integer> indices = Arrays.asList(1, 5, 7, 3, 2, 8, 6, 0);
    private final int attackingTimer = 30;

    public Enemy(final Vector2<Integer> position) {
        super(position, false);
        super.setHitbox ( new Rectangle(position.getX(), position.getY(), 8, 8));
        getAnimations()
                .add(AnimatedSprite.createAnimation(2, new Dimension[] { new Dimension(1, 4), new Dimension(1, 3) },
                        new int[] { 5, 5 }, SpriteSheetImpl.ENEMY));
        getAnimations()
                .add(AnimatedSprite.createAnimation(2, new Dimension[] { new Dimension(1, 4), new Dimension(1, 3) },
                        new int[] { 5, 5 }, SpriteSheetImpl.ENEMY2));
        setAnimation(getAnimations().get(getSkin()).get(Animation.DOWN.ordinal()));
        
        setSprite ( (getAnimation().getSprite()));
        // per spostare dal centro altrimenti si incastrerebbe nelle tile
        setRenderXOffset((int) getSprite().getDimension().getWidth() / 4);
    }

    // serve per creare una lista di enemy possibili
    public Enemy(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public Sprite getAnimationSprite() {
        return this.getAnimation().getSprite();
    }

    @Override
    public void update() {
        if (getLevel().getPlayer() != null && getLevel().getPlayer().getInput() != null) {
            if (getWalking() || getAttacking()) {
                getAnimation().update();
                if (getAttacking() && getAnimation().getCount() == 1) {
                    getAnimation().resetCount();
                    setAttacking(false);
                    if (getDirection() == Direction.UP) {
                        super.setMyAnimation(Animation.UP);
                    }
                    if (getDirection() == Direction.DOWN) {
                        super.setMyAnimation(Animation.DOWN);
                    }
                    if (getDirection() == Direction.LEFT) {
                        super.setMyAnimation(Animation.LEFT);
                    }
                    if (getDirection() == Direction.RIGHT) {
                        super.setMyAnimation(Animation.RIGHT);
                    }
                }
            } else {
                getAnimation().setFrame(0);
            }

            Vector2<Integer> start = tileCoordinate(getPosition(), new Vector2Impl<Integer>(0, 0));
            Vector2<Integer> destination = tileCoordinate(getLevel().getPlayer().getPosition(),
                                           new Vector2Impl<Integer>(0, 0));
            double distance = Vector2Impl.getDistance(getPosition(), getLevel().getPlayer().getPosition());
            if (getTime() % 4 == 0) {
                if (distance <= 200 && distance >= Enemy.DISTANCE_TO_ATTACK && getHitTimer() <= 0
                        && !getLevel().getPlayer().isSwimming()) {
                    path = findPath(start, destination);
                } else {
                    path = null;
                }
            }
            if (path != null && path.size() > 0) {
                // primo passo da fare
                Node step = path.get(path.size() - 1);
                this.lookAtPlayer(step);
            } else if (distance >= Enemy.DISTANCE_TO_ATTACK) {
                super.randomMove();
            } else {
                if (getTimer() <= 0) {
                    setAttacking(true);
                    setTimer(attackingTimer);
                    this.setAttackAnim(getDirection());
                    int diff;
                    if (getHitTimer() <= 0) {
                        if (!attack()) {
                            this.repeatAttack();
                        }
                        else {
                            setHitTimer(60);
                        }
                    } else {
                        /*if (getLevel().getPlayer().getPosition().getY() < getPosition().getY()) {
                            diff = Math.abs(getLevel().getPlayer().getPosition().getY() - getPosition().getY());
                            setDirection(Direction.UP);
                            if (diff == 1) {
                                getMovement().setY(getMovement().getY() - 1);
                            } else {
                                getMovement().setY(getMovement().getY() - 2);
                            }
                        } else if (getLevel().getPlayer().getPosition().getY() > getPosition().getY()) {
                            diff = Math.abs(getLevel().getPlayer().getPosition().getY() - getPosition().getY());
                            setDirection(Direction.DOWN);
                            if (diff == 1) {
                                getMovement().setY(getMovement().getY() + 1);
                            } else {
                                getMovement().setY(getMovement().getY() + 2);
                            }
                        }
                        if (getLevel().getPlayer().getPosition().getX() < getPosition().getX()) {
                            diff = Math.abs(getLevel().getPlayer().getPosition().getX() - getPosition().getX());
                            setDirection(Direction.LEFT);
                            if (diff == 1) {
                                getMovement().setX(getMovement().getX() - 1);
                            } else {
                                getMovement().setX(getMovement().getX() - 2);
                            }
                        } else if (getLevel().getPlayer().getPosition().getX() > getPosition().getX()) {
                            diff = Math.abs(getLevel().getPlayer().getPosition().getX() - getPosition().getX());
                            setDirection(Direction.RIGHT);
                            if (diff == 1) {
                                getMovement().setX(getMovement().getX() + 1);
                            } else {
                                getMovement().setX(getMovement().getX() + 2);
                            }
                        }*/
                        //this.repeatAttack();
                    }

                }
            }
            // INCREMENTA TIMER
            super.update();
            if (getMovement().getX() != 0 || getMovement().getY() != 0) {
                move(getMovement(), false);
                getMovement().set(0, 0);
                setWalking(true);
            } else if ((getTime() & 1) == 0)
                setWalking(false);
        }

    }

    private List<Node> findPath(final Vector2<Integer> start, final Vector2<Integer> goal) {
        // fonte https://en.wikipedia.org/wiki/A*_search_algorithm
        List<Node> openList = new ArrayList<>(); // contiene i nodi che sto valutando
        List<Node> closedList = new ArrayList<>(); // contiene i nodi gia valutati
        
        // nodo attuale che sto valutando, start:tile partenza, poi nodo da quale arrivo, costo
        // dall'inizio del percorso in tile, costo da adesso a fine(distanza
        // euclidea)
        Node current = new Node(start, null, 0, Vector2Impl.getDistance(start, goal));
        openList.add(current);
        while (openList.size() > 0) {
            // ordino nodi in base alla distanza, fcost distanza tot
            // lamba comparator
            Collections.sort(openList);
            current = openList.get(0);
            // se sono arrivato alla fine, ricreo il cammino all'inverso
            if (current.getPosition().equals(goal)) {
                List<Node> path = new ArrayList<>();
                while (current.getParent() != null) {
                    path.add(current);
                    current = current.getParent();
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

                Vector2<Integer> vect = new Vector2Impl<>(current.getPosition().getX() + xi,
                        current.getPosition().getY() + yi);
                // prendo la tile adiacente
                Tile at = Game.GAME.getLevel().getTile(vect);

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
                    gCost = current.getGCost() + 1;
                } else {
                    gCost = current.getGCost() + 1.01;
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
                if (gCost + hCost >= n1.getFCost()) {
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

    private Node vecInList(final List<Node> list, final Vector2<Integer> vector) {
        for (Node n : list) {
            if (n.getPosition().equals(vector)) {
                return n;
            }
        }
        return null;
    }
    
    /**
     * guarda tramite i pixel la posizione del player rispetto al mob
     */
    private void lookAtPlayer (final Node nextStep) {
        final int y = nextStep.getPosition().getY() * TileImpl.TILE_SIZE;
        final int x = nextStep.getPosition().getX() * TileImpl.TILE_SIZE;
        int movementX = 0;
        int movementY = 0;
        if (getPosition().getY() < y) {
            super.setMyAnimation(getAttacking() ? Animation.ATTACK_DOWN : Animation.DOWN);
            movementY = +(getTime() % 2);
        }
        if (getPosition().getY() > y) {
            super.setMyAnimation(getAttacking() ? Animation.ATTACK_UP : Animation.UP);
            movementY = -(getTime() % 2);
        }
        if (getPosition().getX() < x) {
            super.setMyAnimation(getAttacking() ? Animation.ATTACK_RIGHT : Animation.RIGHT);
            movementX = +(getTime() % 2);
        }
        if (getPosition().getX() > x) {
            super.setMyAnimation(getAttacking() ? Animation.ATTACK_LEFT : Animation.LEFT);
            movementX = -(getTime() % 2);
        }
        getMovement().setX(getMovement().getX() + movementX);
        getMovement().setY(getMovement().getY() + movementY);
    }

    private void setAttackAnim(final MobImpl.Direction dir) {
        if (getAttacking() && getWalking()) {
            switch (dir) {
            case UP:
                setMyAnimation(Animation.ATTACK_UP);
                break;
            case DOWN:
                setMyAnimation(Animation.ATTACK_DOWN);
                break;
            case LEFT:
                setMyAnimation(Animation.ATTACK_LEFT);
                break;
            case RIGHT:
                setMyAnimation(Animation.ATTACK_RIGHT);
                break;
            default:
                setMyAnimation(Animation.ATTACK_UP);
                break;
            }
        }
    }
    
    /**
     * calcola dove muoversi in base alla posizione del player in pixel,
     * viene chiamata nel caso in cui l'enemy attacca e manca il player
     */
    private void repeatAttack() {
        final Vector2Impl<Integer> playerPosition = new Vector2Impl<Integer>(getLevel().getPlayer().getPosition());
        final int myX = getPosition().getX();
        final int myY = getPosition().getY();
        int movementX = 0;
        int movementY = 0;
        Direction dir = Direction.DOWN;
        double diff = 0;

        if (playerPosition.getY() < myY) {
            diff = Math.abs(playerPosition.getY() - myY);
            dir = Direction.UP;
            movementY = (diff == 1) ? -1 : -2;
        }
        if (playerPosition.getY() > myY) {
            diff = Math.abs(playerPosition.getY() - myY);
            dir = Direction.DOWN;
            movementY = (diff == 1) ? +1 : +2;
        }
        if (playerPosition.getX() < myX) {
            diff = Math.abs(playerPosition.getX() - myX);
            dir = Direction.LEFT;
            movementX = (diff == 1) ? -1 : -2;
        }
        if (playerPosition.getX() > myX) {
            diff = Math.abs(playerPosition.getX() - myX);
            dir = Direction.RIGHT;
            movementX = (diff == 1) ? +1 : +2;
        }
        setDirection(dir);
        getMovement().setX(getMovement().getX() + movementX);
        getMovement().setY(getMovement().getY() + movementY);
    }
}