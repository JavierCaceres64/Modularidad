package modularidad_2;
/**
 * @author Javier
 */
public class CalculoVenta { 
    public double calcularPromedio(double[] precios){
        double suma = 0;

        if (precios.length == 0) {
            return 0;
        }
        for (int i = 0; i < precios.length; i++){
            suma += precios[i];
        }
        return suma / precios.length;
    }
    public boolean esCaro(double promedio){
        return promedio > 50;
    }
}