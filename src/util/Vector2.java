package util;

public interface Vector2<X extends Number> {

	Vector2Impl<X> set(X x, X y);

	X getX();

	X getY();

	Vector2Impl<X> setX(X x);

	Vector2Impl<X> setY(X y);

	double getDistanceFrom(Vector2Impl<?> v);

	boolean equals(Object object);

}