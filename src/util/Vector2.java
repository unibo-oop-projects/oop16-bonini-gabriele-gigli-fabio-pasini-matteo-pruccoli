package util;

public interface Vector2 {

    Vector2Impl set(double x, double y);

    double getX();

    double getY();

    Vector2Impl add(Vector2Impl vector);

    Vector2Impl subtract(Vector2Impl vector);

    Vector2Impl setX(double x);

    Vector2Impl setY(double y);
    
    int getXInt();
    
    int getYInt();
    
    //Calcola la distanza euclidea dal vettore passato come parametro
    double getDistanceFrom(Vector2Impl v);

    boolean equals(Object object);


}