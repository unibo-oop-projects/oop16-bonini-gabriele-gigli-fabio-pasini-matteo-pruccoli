package util;

public interface Vector2<X extends Number> {

    void set(X x, X y);

    void set(Vector2<X> v);

    X getX();

    X getY();

    void setX(X x);

    void setY(X y);

    boolean equals(Object object);

}