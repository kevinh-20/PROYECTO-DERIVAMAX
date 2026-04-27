
package ec.edu.espoch.optimizacion;
import java.util.Scanner;

public class DerivaMax {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HistorialDAO dao = new HistorialDAO();

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE OPTIMIZACION CON DERIVADAS =====");
            System.out.println("1. Area maxima de rectangulo");
            System.out.println("2. Ver historial");
            System.out.println("3. Salir");
            System.out.print("Seleccione opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese perimetro: ");
                    double p = sc.nextDouble();

                    AreaMaxima ar = new AreaMaxima(p);
                    ar.resolver();

                    dao.guardar("Rectangulo con perimetro: " + p);
                    break;

                case 2:
                    dao.mostrar();
                    break;

                case 3:
                    System.out.println("Gracias por usar el sistema.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 3);
    }
}