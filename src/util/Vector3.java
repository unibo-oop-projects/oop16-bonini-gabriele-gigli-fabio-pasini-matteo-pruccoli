package util;

public interface Vector3<X extends Number> {

	void set(X x,X y,X z);
	
	void set(Vector3<X> v);

	X getX();

	X getY();
	
	X getZ();

	void setX(X x);

	void setY(X y);
	
	void setZ(X z);

}