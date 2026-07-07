package modularidad;
/**
 * @author Javier
 */
public class Reporte {
    public void mostrarDatos(Estudiante est, double pro){
        System.out.println("=== REPORTE DEL ESTUDIANTE ===");
        System.out.println("Nombre: "+est.getNombre());
        System.out.println("Promedio: "+pro);
        
        if (pro>=14) {
            System.out.println("Estudiante Aprobo POO");
        }else{
            System.out.println("Siga participando :c ");
        }      
    }
}
