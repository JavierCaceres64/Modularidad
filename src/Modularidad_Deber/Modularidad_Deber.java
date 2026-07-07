package modularidad_2;
import java.util.Scanner;
/**
 * @author Javier
 */
public class Modularidad_Deber {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        String nombre;
        double[] precios;
        int op, n;

        do {
            System.out.println("=== MENU ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");
            op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1:
                    System.out.print("Ingrese nombre del producto: ");
                    nombre = sc.nextLine();
                    System.out.print("Cuantos precios desea registrar: ");
                    n = sc.nextInt();
                    precios = new double[n];

                    for (int i = 0; i < n; i++) {
                        System.out.print("Ingrese precio " + (i + 1) + ": ");
                        precios[i] = sc.nextDouble();
                    }

                    Producto prod = new Producto(nombre, precios);
                    CalculoVenta cal = new CalculoVenta();
                    double promedio = cal.calcularPromedio(prod.getPrecios());
                    boolean caro = cal.esCaro(promedio);
                    ReporteVenta rep = new ReporteVenta();
                    rep.mostrarDatos(prod, promedio, caro);break;

                case 2:
                    System.out.println("Saliendo del sistema.");
                    break;

                default:
                    System.out.println("Opción invalida");
            }
        } while (op!=2);
        sc.close();
    }
}