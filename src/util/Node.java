package util;

public class Node {

    public Vector2<Integer> tile;
    public Node parent;
    public double fCost, gCost, hCost;

    public Node(final Vector2<Integer> tile, final Node parent, final double gCost, final double hCost) {
        this.tile = tile;
        this.parent = parent;
        this.gCost = gCost;
        this.hCost = hCost;
        this.fCost = this.gCost + this.hCost;
    }

}
