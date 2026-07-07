package modularidad_2;
/**
 * @author Javier
 */
public class Producto {
    private String nombre;
    private double[] precios;

    public Producto(String nombre, double[] precios){
        this.nombre = nombre;
        this.precios = precios;
    }

    public String getNombre(){
        return nombre;
    }

    public double[] getPrecios(){
        return precios;
    }
}