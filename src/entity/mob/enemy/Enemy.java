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

/**
 * Classe Enemy.
 */
public class Enemy extends MobImpl {
    private final int distanceToAttack = 30;
    private final int stuckTimer = 30;
    private final int timerToAttack = 30;
    private final int distanceToFindPath = 100;
    private final int attackRange = 4;
    private final List<Integer> indices = Arrays.asList(1, 5, 7, 3, 2, 8, 6, 0);
    private List<Node> path = null;
    private int stuckTimerCount;
    private boolean stuck;
    private Vector2<Integer> lastPosition;
    private Vector2<Integer> playerPosition;
    private boolean pathNotFound;

    /**
     * Crea un nuovo enemy nel punto position.
     * 
     * @param position
     *            coordinate dove posziona l'enemy alla creazione
     */
    public Enemy(final Vector2<Integer> position) {
        super(position, false);
        super.setHitbox(new Rectangle(position.getX(), position.getY(), 8, 8));
        getAnimations().add(AnimatedSprite.createAnimation(2, new Dimension[] { new Dimension(1, 4), new Dimension(1, 3) },
                        new int[] { 5, 5 }, SpriteSheetImpl.ENEMY));
        getAnimations().add(AnimatedSprite.createAnimation(2, new Dimension[] { new Dimension(1, 4), new Dimension(1, 3) },
                        new int[] { 5, 5 }, SpriteSheetImpl.ENEMY2));
        super.setMyAnimation(Animation.DOWN);

        setSprite((getAnimation().getSprite()));
        setRenderXOffset((int) getSprite().getDimension().getWidth() / 4);
    }

    /**
     * crea un nuovo nemico con delle impostazioni definite per identificarlo
     * all'interno di level.
     * 
     * @param levelColor
     *            indica a quale colore associare la classe enemy durante il
     *            caricamento delle entità.
     * @param name
     *            identifica l'enemy
     */
    public Enemy(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public Sprite getAnimationSprite() {
        return this.getAnimation().getSprite();
    }

    @Override
    public void update() {

        if (!Game.getGame().isEditor()) {
            playerPosition = getLevel().getPlayer().getPosition();
            if (getWalking() || getAttacking()) {
                getAnimation().update();
                if (getAttacking() && getAnimation().getCount() == 1) {
                    getAnimation().resetCount();
                    setAttacking(false);
                    refreshAnimation(getAttacking());
                }
            } else {
                getAnimation().setFrame(0);
            }
            Vector2<Integer> start = tileCoordinate(getPosition(), new Vector2Impl<Integer>(0, 0));
            Vector2<Integer> destination = tileCoordinate(playerPosition, new Vector2Impl<Integer>(0, 0));
            double distance = Vector2Impl.getDistance(getPosition(), playerPosition);

            if (distance <= distanceToFindPath && distance >= distanceToAttack && !getLevel().getPlayer().isSwimming()) {
                if (getTime() % 4 == 0 && !pathNotFound) {
                    path = findPath(start, destination);
                }
            } else {
                path = null;
                pathNotFound=false;
            }

            if (path != null && path.size() > 0) {
                Node step = path.get(path.size() - 1);
                Vector2<Integer> nextStep = new Vector2Impl<>(step.getPosition().getX() * TileImpl.TILE_SIZE,
                        step.getPosition().getY() * TileImpl.TILE_SIZE);
                nextStep(nextStep, stuck);
            } else if (getLevel().getPlayer().isSwimming() || distance > 100 || pathNotFound) {
                super.randomMove();
            } else if (!stuck) {
                if (getTimerAttack() <= 0 && mobCollision(getLastMovement(), false) == getLevel().getPlayer()) {
                    if (!hitPlayer() && getTimerAttack() <= 0) {
                        nextStep(playerPosition, stuck);
                        if (getPosition().equals(lastPosition)) {
                            stuckTimerCount++;
                        }
                        if (stuckTimerCount >= stuckTimer) {
                            stuck = true;
                        }
                    }
                } else if (getTimerAttack() <= 0) {
                    nextStep(playerPosition, stuck);
                }
            } else {
                nextStep(playerPosition, stuck);
            }
            super.update();
            this.updatStuckTimer();
            this.setWalking();
        }

    }

    private void setWalking() {
        if (getMovement().getX() != 0 || getMovement().getY() != 0) {
            setLastMovement(getMovement());
            move(getMovement(), false);
            lastPosition = new Vector2Impl<Integer>(getPosition());
            getMovement().set(0, 0);
            setWalking(true);
        } else if ((getTime() % 2) == 0) {
            setWalking(false);
        }
    }

    private void updatStuckTimer() {
        if (stuck) {
            stuckTimerCount--;
        }
        if (stuckTimerCount <= 0) {
            stuck = false;
        }
    }

    /*
     * controlla tramite posizione in pixel la locazione del mob rispetto al
     * player
     */
    private void nextStep(final Vector2<Integer> nextStep, final boolean stuck) {
        Vector2Impl<Integer> move = new Vector2Impl<>(0, 0);
        int posY = getPosition().getY();
        int posX = getPosition().getX();
        int nextY = nextStep.getY();
        int nextX = nextStep.getX();
        if (posY < nextY) {
            super.setMyAnimation(Animation.DOWN);
            move.setY(+((getTime() % 2)));
        }
        if (posY > nextY) {
            super.setMyAnimation(Animation.UP);
            move.setY(-((getTime() % 2)));
        }
        if (posX < nextX) {
            super.setMyAnimation(Animation.RIGHT);
            move.setX(+((getTime() % 2)));
        }
        if (posX > nextX) {
            super.setMyAnimation(Animation.LEFT);
            move.setX(-((getTime() % 2)));
        }
        int stuckXMove = stuck ? -1 : 1;
        move.setX(move.getX() * stuckXMove);
        setEnemyMovement(move);
    }

    private void setEnemyMovement(final Vector2<Integer> move) {
        getMovement().set(move);
    }

    private boolean hitPlayer() {
        final int lastX = getLastMovement().getX();
        final int lastY = getLastMovement().getY();
        if (lastY < 0 && playerPosition.getY() < getPosition().getY()
                && getPosition().getX() < playerPosition.getX() + attackRange
                && getPosition().getX() > playerPosition.getX() - attackRange) {
            return attackPlayer();
        }
        if (lastY > 0 && playerPosition.getY() > getPosition().getY()
                && getPosition().getX() < playerPosition.getX() + attackRange
                && getPosition().getX() > playerPosition.getX() - attackRange) {
            return attackPlayer();
        }
        if (lastX < 0 && playerPosition.getX() < getPosition().getX()
                && getPosition().getY() < playerPosition.getY() + attackRange
                && getPosition().getY() > playerPosition.getY() - attackRange) {
            return attackPlayer();
        }
        if (lastX > 0 && playerPosition.getX() > getPosition().getX()
                && getPosition().getY() < playerPosition.getY() + attackRange
                && getPosition().getY() > playerPosition.getY() - attackRange) {
            return attackPlayer();
        }
        return false;
    }

    private boolean attackPlayer() {
        boolean myAttack = attack();
        setAttacking(true);
        setTimer(timerToAttack);
        refreshAnimation(getAttacking());
        return myAttack;
    }

    private void refreshAnimation(final boolean attacking) {
        switch (getDirection()) {
        case LEFT:
            super.setMyAnimation(attacking ? Animation.ATTACK_LEFT : Animation.LEFT);
            break;
        case RIGHT:
            super.setMyAnimation(attacking ? Animation.ATTACK_RIGHT : Animation.RIGHT);
            break;
        case UP:
            super.setMyAnimation(attacking ? Animation.ATTACK_UP : Animation.UP);
            break;
        case DOWN:
            super.setMyAnimation(attacking ? Animation.ATTACK_DOWN : Animation.DOWN);
            break;
        default:
            super.setMyAnimation(attacking ? Animation.ATTACK_UP : Animation.UP);
            break;
        }
    }

    /************************************************************************************************************************/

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
            if (closedList.size() > 500) {
                pathNotFound=true;
                System.out.println("s");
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
                Tile at = Game.getGame().getLevel().getTile(vect);

                if (at == null) {
                    continue;
                }
                if (at.isSolid() || at.isSwimmable() || controllImpact(vect)) {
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

    private boolean controllImpact(final Vector2<Integer> vect) {
        return Game.getGame().getLevel().getCoordinateMobs().contains(vect)
                || Game.getGame().getLevel().getSolidTiles()[vect.getX() + vect.getY() * 
                   (int) Game.getGame().getLevel().getDimension().getWidth()];
    }
}
