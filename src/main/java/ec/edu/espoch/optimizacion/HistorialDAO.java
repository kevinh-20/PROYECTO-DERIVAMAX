
package ec.edu.espoch.optimizacion;


public class HistorialDAO {

    private String historial = "";

    public void guardar(String texto) {
        historial += texto + "\n";
    }

    public void mostrar() {
        System.out.println("\n===== HISTORIAL =====");
        System.out.println(historial);
    }
}