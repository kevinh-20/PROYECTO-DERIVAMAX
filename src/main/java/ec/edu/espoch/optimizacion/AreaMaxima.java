
package ec.edu.espoch.optimizacion;

public class AreaMaxima extends ProblemaOptimizacion {

    private double perimetro;

    public AreaMaxima(double perimetro) {
        super("Area maxima de rectangulo");
        this.perimetro = perimetro;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    @Override
    public void resolver() {

        double mitad = perimetro / 2;
        double x = perimetro / 4;
        double y = perimetro / 4;
        double area = x * y;

        System.out.println("\n===== PROCESO DE DERIVACION =====");

        System.out.println("1) Perimetro:");
        System.out.println("   2x + 2y = " + perimetro);

        System.out.println("\n2) Despejamos y:");
        System.out.println("   y = " + mitad + " - x");

        System.out.println("\n3) Funcion area:");
        System.out.println("   A(x) = x(" + mitad + " - x)");

        System.out.println("\n4) Multiplicamos:");
        System.out.println("   A(x) = " + mitad + "x - x^2");

        System.out.println("\n5) Derivamos:");
        System.out.println("   A'(x) = " + mitad + " - 2x");

        System.out.println("\n6) Igualamos a cero:");
        System.out.println("   " + mitad + " - 2x = 0");

        System.out.println("\n7) Despejamos x:");
        System.out.println("   x = " + x);

        System.out.println("\n8) Hallamos y:");
        System.out.println("   y = " + y);

        System.out.println("\n===== RESULTADO FINAL =====");
        System.out.println("Base = " + x);
        System.out.println("Altura = " + y);
        System.out.println("Area maxima = " + area);
    }
}
