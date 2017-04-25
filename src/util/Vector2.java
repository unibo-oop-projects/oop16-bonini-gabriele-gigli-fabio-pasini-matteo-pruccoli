package util;

public interface Vector2<X extends Number> {

	Vector2Impl<X> set(X x, X y);

	X getX();

	X getY();

	Vector2Impl<X> setX(X x);

	Vector2Impl<X> setY(X y);

	static double getDistance(Vector2Impl<?> v, Vector2Impl<?> v1) {
		double x = v.getX().doubleValue() - v1.getX().doubleValue();
		double y = v.getY().doubleValue() - v1.getY().doubleValue();
		return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
	}
	
	boolean equals(Object object);

}