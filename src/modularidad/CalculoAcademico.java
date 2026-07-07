package modularidad;
/**
 * @author Javier
 */
public class CalculoAcademico {
    public double calcularPromedio(double [] notas){
        double suma=0;
        for(int i=0; i<notas.length;i++){
            suma+=notas[i];// suma = sumas + notas[i];
        }
        return suma / notas.length;
    }
}
