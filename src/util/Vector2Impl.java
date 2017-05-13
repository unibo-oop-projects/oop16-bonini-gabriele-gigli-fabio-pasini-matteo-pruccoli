package util;

public class Vector2Impl<X extends Number> implements Vector2<X> {

    private X x, y;

    public Vector2Impl(final Vector2<X> vector) {
        set(vector.getX(), vector.getY());
    }

    public Vector2Impl(final X x, final X y) {
        set(x, y);
    }

    public void set(final X x, final X y) {
        this.x = x;
        this.y = y;
    }

    public void set(final Vector2<X> v) {
        this.x = v.getX();
        this.y = v.getY();
    }

    public X getX() {
        return x;
    }

    public X getY() {
        return y;
    }

    public void setX(final X x) {
        this.x = x;
    }

    public void setY(final X y) {
        this.y = y;
    }

    public static double getDistance(final Vector2<?> v, final Vector2<?> v1) {
        double x = v.getX().doubleValue() - v1.getX().doubleValue();
        double y = v.getY().doubleValue() - v1.getY().doubleValue();
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    public boolean equals(final Object object) {
        if (object instanceof Vector2<?>) {
            if (((Vector2<?>) object).getX() == this.getX() && ((Vector2<?>) object).getY() == this.getY()) {
                return true;
            }
        }
        return false;
    }

}