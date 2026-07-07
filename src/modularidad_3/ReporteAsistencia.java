package modularidad_3;
/**
 * @author Javier
 */
public class ReporteAsistencia {
    
    public void mostrarReporte(Estudiante estudiante, Asistencia asistencia) {
        double porcentaje = asistencia.calcularAsistencia();

        System.out.println("==== REPORTE DE ASISTENCIA ====");
        System.out.println("Estudiante: " + estudiante.getNombre());
        System.out.println("Porcentaje de asistencia: " + porcentaje + "%");

        if (asistencia.cumpleRequisito()) {
            System.out.println("Asistencia > 70% - Aprobado.");
        } else {
            System.out.println("Asistencia < 70% - Reprobado");
        }
    }
}
