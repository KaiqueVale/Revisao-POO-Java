package Questão3;

public class Quadrilateral {
    private Point v1, v2, v3, v4;

    public Quadrilateral(Point p1, Point p2, Point p3, Point p4) {
        this.v1 = p1;
        this.v2 = p2;
        this.v3 = p3;
        this.v4 = p4;
    }

    public Point getV1() {
        return v1;
    }

    public Point getV2() {
        return v2;
    }

    public Point getV3() {
        return v3;
    }

    public Point getV4() {
        return v4;
    }
}
