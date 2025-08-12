package proyecto_snacks;

import java.io.Serializable;

public class Snack implements Serializable {//Archivo JavaBean

    private int idSnack;
    private String nombre;
    private double precio;
    private static int contSnack=0; //Variable local de la clase

//CONSTRUCTOR (vacio que proporciona un valor unico al idSnack a traves del contador)
 public Snack(){
     this.idSnack=++contSnack; //JavaBean requiere un constructor vacio
 }


//CONSTRUCTOR (Que recibe como parametros el precio y el nombre)

    public Snack(String nombre,double precio){
        this(); //Esta linea llama al constructor vacio y ejecuta el incremento. Debe ir en primer lugar forzosamente
        this.nombre=nombre;
        this.precio=precio;

    }

//GETTERS & SETTERS

    public int getIdSnack() {
        return idSnack;
    }

    public void setIdSnack(int idSnack) {
        this.idSnack = idSnack;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }


//ToString
    @Override
    public String toString() {
        return "Snack Shop\n" +
                "\nIdSnack:" + idSnack +
                ",\nProducto:'" + nombre + '\'' +
                ",\nPrecio:" + precio;
    }
}
