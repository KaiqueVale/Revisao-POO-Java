package Questão3;

public class QuadrilateralTest {
    public static void main(String[] args) {

        Trapezoid trap = new Trapezoid(
                new Point(0, 0), new Point(10, 0), // Base inferior
                new Point(8, 5), new Point(2, 5) // Base superior
        );

        Parallelogram par = new Parallelogram(
                new Point(0, 0), new Point(10, 0),
                new Point(12, 5), new Point(2, 5));

        Rectangle ret = new Rectangle(
                new Point(0, 0), new Point(10, 0),
                new Point(10, 5), new Point(0, 5));

        Square qua = new Square(
                new Point(0, 0), new Point(5, 0),
                new Point(5, 5), new Point(0, 5));

        System.out.println("- CÁLCULO DE ÁREAS (HIERARQUIA DE QUADRILÁTEROS) -");

        System.out.printf("Área do Trapézio:      %.2f%n", trap.calcularArea());
        System.out.printf("Área do Paralelogramo: %.2f%n", par.calcularArea());
        System.out.printf("Área do Retângulo:     %.2f%n", ret.calcularArea());
        System.out.printf("Área do Quadrado:      %.2f%n", qua.calcularArea());

    }
}