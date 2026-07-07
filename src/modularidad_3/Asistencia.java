package modularidad_3;
/**
 * @author Javier
 */
public class Asistencia {
    private int[] asistencias;

    public Asistencia(int[] asistencias){
        this.asistencias = asistencias;
    }

    public double calcularAsistencia(){
        int suma = 0;
        for (int a : asistencias) {
            suma += a;
        }
        return (suma * 100.0) / asistencias.length;
    }

    public boolean cumpleRequisito(){
        return calcularAsistencia() >= 70;
    }
}
