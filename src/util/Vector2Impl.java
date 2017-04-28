package util;

public class Vector2Impl<X extends Number> implements Vector2<X> {

	private X x, y;

	public static double getDistance(Vector2Impl<?> v, Vector2Impl<?> v1) {
	    double x = v.getX().doubleValue() - v1.getX().doubleValue();
	    double y = v.getY().doubleValue() - v1.getY().doubleValue();
	    return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
	}
	
	 public Vector2Impl(Vector2Impl<X> vector) {
		set(vector.x, vector.y);
	}

	public Vector2Impl(X x, X y) {
		set(x, y);
	}

	public Vector2Impl<X> set(X x, X y) {
		this.x = x;
		this.y = y;
		return this;
	}

	public X getX() {
		return x;
	}

	public X getY() {
		return y;
	}

	public Vector2Impl<X> setX(X x) {
		this.x = x;
		return this;
	}

	public Vector2Impl<X> setY(X y) {
		this.y = y;
		return this;
	}

	public boolean equals(Object object) {
		if (object instanceof Vector2Impl<?>) {
			if (((Vector2Impl<?>) object).getX() == this.getX() && ((Vector2Impl<?>) object).getY() == this.getY()) {
				return true;
			}
		}
		return false;
	}
}