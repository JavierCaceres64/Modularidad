package modularidad_2;
/**
 * @author Javier
 */
public class ReporteVenta {
    
    public void mostrarDatos(Producto prod, double promedio, boolean caro) {
        System.out.println("=== REPORTE DEL PRODUCTO ===");
        System.out.println("Nombre: " + prod.getNombre());
        System.out.println("Precio promedio: " + promedio);

        if (caro) {
            System.out.println("Producto costoso");
        } else {
            System.out.println("Producto accesible");
        }
    }
}

