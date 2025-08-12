package proyecto_snacks;

import java.util.ArrayList;
import java.util.List;

public class Snacks {
    private static final List<Snack> snacks; //Lista sin inicializar. Se debe inicializar cuando se usa final.

    //Al tratarse de List una interfaz, no se puede instanciar como objeto, asi que se crea el Bloque Static para simular la instanciacion.
    static{
        snacks=new ArrayList<>(); //Se ha inicializado la lista. Inventario inicial.
        snacks.add(new Snack("Papas",30));
        snacks.add(new Snack("Cerveza de Mantequilla",60));
    }

    //Agregar Snack
    static void addSnack(Snack snackPlus){
        snacks.add(snackPlus);
    }

    //Mostrar la lista de inventario

    static void inventario(){
        var concatenar=""; //Solo se procede a recorrer la lista estatica, pero no lo imprime
        for (var llave:snacks){
//            System.out.println(llave); //De este modo solo va a imprimir un solo objeto, hay que concatenarlo.
            concatenar+=llave.toString() + "\n";
        }
        System.out.println("--- INVENTARIO DISPONIBLE ---\n");
        System.out.println(concatenar);
    }
    public static List<Snack> getSnacks(){
        return snacks; //Devuelve la lista Inventario. Posteriormente se llamara para comparar su existencia en comprar Snack.
    }
}
