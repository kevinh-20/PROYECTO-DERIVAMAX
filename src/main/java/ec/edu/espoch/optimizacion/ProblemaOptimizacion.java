
package ec.edu.espoch.optimizacion;

public class ProblemaOptimizacion {

    private String nombreProblema;

    public ProblemaOptimizacion(String nombreProblema) {
        this.nombreProblema = nombreProblema;
    }

    public String getNombreProblema() {
        return nombreProblema;
    }

    public void setNombreProblema(String nombreProblema) {
        this.nombreProblema = nombreProblema;
    }

    public void resolver() {
        System.out.println("Resolviendo problema...");
    }
}