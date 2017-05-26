package util;

/** Classe Node. */
public final class Node implements Comparable<Node> {

    private Vector2<Integer> position;
    private Node parent;
    private double fCost, gCost, hCost;

    /**
     * Creazione di nodo a partire dalle Coordinate, dalle Coordinate della tile
     * padre, da un gcost e un hcost.
     * 
     * @param position
     *            Coordinate della tile.
     * @param parent
     *            Coordinate della tile padre.
     * @param gCost
     *            Costo dalla tile di partenza
     * @param hCost
     *            Costo per arrivare alla tile obiettivo.
     */
    public Node(final Vector2<Integer> position, final Node parent, final double gCost, final double hCost) {
        this.position = position;
        this.parent = parent;
        this.gCost = gCost;
        this.hCost = hCost;
        this.fCost = this.gCost + this.hCost;
    }

    /**
     * Ritorna la posizione della tile associata al nodo.
     * 
     * @return Posizione della tile.
     */

    public Vector2<Integer> getPosition() {
        return position;
    }

    /**
     * Ritorna il Nodo padre.
     * 
     * @return Nodo da cui proveniamo.
     */

    public Node getParent() {
        return parent;
    }

    /**
     * Ritorna il costo a partire dalla tile di partenza alla tile corrente.
     * 
     * @return Costo a partire dall'inizio del percorso.
     */

    public double getGCost() {
        return gCost;
    }

    /**
     * Ritorna il costo per arrivare alla tile obiettivo.
     * 
     * @return Costo per arrivare alla fine del percorso.
     */

    public double getHCost() {
        return hCost;
    }

    /**
     * Ritorna la somma di gCost e hCost.
     * 
     * @return Costo totale del percorso.
     */

    public double getFCost() {
        return fCost;
    }

    @Override
    public int compareTo(final Node o) {
        return fCost < o.fCost ? -1 : o.fCost < fCost ? 1 : 0;
    }

}
