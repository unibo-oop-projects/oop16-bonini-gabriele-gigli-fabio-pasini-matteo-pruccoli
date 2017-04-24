package util;

public class Vector2Impl implements Vector2 {

    private double x, y;

    public Vector2Impl() {
        set(0, 0);
    }

    public Vector2Impl(Vector2Impl vector) {
        set(vector.x, vector.y);
    }

    public Vector2Impl(double x, double y) {
        set(x, y);
    }

    public Vector2Impl set(double x, double y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
    
    public int getXInt() {
        return (int)x;
    }

    public int getYInt() {
        return (int)y;
    }

    public Vector2Impl add(Vector2Impl vector) {
        this.x += vector.x;
        this.y += vector.y;
        return this;
    }

    public Vector2Impl subtract(Vector2Impl vector) {
        this.x -= vector.x;
        this.y -= vector.y;
        return this;
    }

    public Vector2Impl setX(double x) {
        this.x = x;
        return this;
    }

    public Vector2Impl setY(double y) {
        this.y = y;
        return this;
    }

    public double getDistanceFrom(Vector2Impl v) {
        double x = this.getX() - v.getX();
        double y = this.getY() - v.getY();
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    public boolean equals(Object object) {
        if (!(object instanceof Vector2Impl)) {
            return false;
        }

        Vector2Impl vec = (Vector2Impl) object;

        if (vec.getX() == this.getX() && vec.getY() == this.getY()) {
            return true;
        }

        return false;
    }
}