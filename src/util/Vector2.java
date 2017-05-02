package util;

public interface Vector2<X extends Number> {

	Vector2<X> set(X x, X y);

	X getX();

	X getY();

	Vector2<X> setX(X x);

	Vector2<X> setY(X y);
	
	boolean equals(Object object);

}