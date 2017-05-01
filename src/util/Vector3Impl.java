package util;

public class Vector3Impl<X extends Number> implements Vector3<X> {

	private X x, y, z;

	public Vector3Impl(final Vector3<X> vector) {
		set(vector.getX(), vector.getY(), vector.getZ());
	}

	public Vector3Impl(final X x, final X y, final X z) {
		set(x, y, z);
	}

	public void set(final X x, final X y, final X z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public void set(final Vector3<X> v) {
		this.x = v.getX();
		this.y = v.getY();
		this.y = v.getZ();
	}

	public X getX() {
		return x;
	}

	public X getY() {
		return y;
	}

	public X getZ() {
		return z;
	}

	public void setX(final X x) {
		this.x = x;
	}

	public void setY(final X y) {
		this.y = y;
	}

	public void setZ(final X z) {
		this.z = z;
	}
}