package modularidad;
import java.util.Scanner;
/**
 * @author Javier
 */
public class Modularidad {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        
        int  n, op;
        String nombre;
        double notas[], promedio;
        Estudiante est= null;
        CalculoAcademico cal = new CalculoAcademico();
        
        System.out.print("Ingrese nombre de estudiante: ");
        nombre=sc.nextLine();
        System.out.print("Cuantas notas desea registrar: ");
        n=sc.nextInt();
        sc.nextLine();
        
        notas = new double[n];
        
        for (int i = 0; i < n; i++) {
         System.out.println("Ingrese nota: " + (i + 1) + ":");
         notas[i] = sc.nextDouble();
           
        }
        est = new Estudiante(nombre, notas);
             promedio = cal.calcularPromedio(est.getNotas()); 
             Reporte r = new Reporte();
             r.mostrarDatos(est, promedio);
    }
    
}
