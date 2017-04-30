package util;

public interface Vector2<X extends Number> {

	Vector2<X> set(X x, X y);

	X getX();

	X getY();

	Vector2<X> setX(X x);

<<<<<<< HEAD
	Vector2Impl<X> setY(X y);
=======
	Vector2<X> setY(X y);
>>>>>>> 7e5304a83a3a7954342d6d7ce1ec027517b25f4f
	
	boolean equals(Object object);

}