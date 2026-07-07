package modularidad_3;
import java.util.Scanner;
/**
 * @author Javier
 */
public class modularidad_3 {
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int op;
        Estudiante estudiante = null;
        Asistencia asistencia = null;

        do {
            System.out.println("=== MENU ===");
            System.out.println("1. Ingresar asistencia");
            System.out.println("2. Mostrar reporte de asistencia");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            op=sc.nextInt();
            sc.nextLine();

            switch (op){

                case 1:
                    System.out.print("Ingrese nombre del estudiante: ");
                    String nombre = sc.nextLine();
                    estudiante = new Estudiante(nombre);
                    int[] asistencias = new int[5];
                    System.out.println("Ingrese asistencias (1 = asistio, 0 = falto):");

                    for (int i = 0; i < asistencias.length; i++) {
                        System.out.print("Dia " + (i + 1) + ": ");
                        asistencias[i] = sc.nextInt();
                    }

                    asistencia = new Asistencia(asistencias);
                    System.out.println("Asistencia registrada correctamente.");break;

                case 2:
                    if (estudiante == null || asistencia == null) {
                        System.out.println("Primero se debe registrar la asistencia.");
                    } else {
                        ReporteAsistencia reporte = new ReporteAsistencia();
                        reporte.mostrarReporte(estudiante, asistencia);
                    }break;

                case 3:
                    System.out.println("Saliendo del sistema.");break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (op!=3);
        sc.close();
    }
}