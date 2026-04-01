package Questão3;

public class Trapezoid extends Quadrilateral {
    public Trapezoid(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    public double calcularArea() {
        double b1 = Math.abs(getV1().getCoordX() - getV2().getCoordX());
        double b2 = Math.abs(getV3().getCoordX() - getV4().getCoordX());
        double h = Math.abs(getV1().getCoordY() - getV3().getCoordY());
        return ((b1 + b2) * h) / 2.0;
    }
}