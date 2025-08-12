package proyecto_snacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnacks {
    public static void main(String[] args) {

        maquinaSnacks();//Al ser un metodo estatico, no se instancia como objeto


    }
    public static void maquinaSnacks(){
        Scanner teclado=new Scanner(System.in);
        var salir=false;
        List<Snack> productos=new ArrayList(); //Creando la lista de Productos tipo Snack
        Snacks.addSnack(new Snack("Barra de Chocolate",30));
        System.out.println("*** MAQUINA DE SNACKS ***\n");
        Snacks.inventario();

        while (!salir){ //Mientras no se declare como Verdadero (salir), se ejecutara el bucle
            try {
                var opcion=menu(teclado);
                salir=ejecucion(opcion,teclado,productos);
            }catch(Exception e){
                System.out.println("Ocurrio un error de tipo: " + e.getMessage());
            } finally{
                System.out.println(); //Imprime un salto de linea a pesar de, haber o no un error
            }
        }
    }

//*************** METODO DESPLEGAR MENU Y SELECCIONAR

    private static int menu(Scanner teclado){

        System.out.println(""" 
                
                MENU:
                
                1. Comprar Snack
                2. Mostrar Ticket
                3. Agregar producto al inventario
                4. Salir\s"""); //(\s) espacio en blanco

         return Integer.parseInt(teclado.nextLine()); //Se recibira y mostrara el numero ingresado
    }

//*************** METODO PARA EJECUTAR EL MENU

    private static boolean ejecucion(int opcion,Scanner teclado,List<Snack>productos){
        var salir=false;
        switch (opcion){
            case 1-> comprarSnack(teclado,productos);
            case 2-> mostrarTicket(productos);
            case 3->agregarProducto(teclado);
            case 4 -> {
                System.out.println("Regresa Pronto!");
                salir=true;
            }
            default -> System.out.println("Opcion invalida" + opcion);
         }
        return salir;
    }

// ***************   METODO PARA AGREGAR  PRODUCTOS AL CARRITO

    private static void comprarSnack(Scanner teclado,List<Snack>productos){
        System.out.print("Que producto deseas adquirir (id)?");
        var disponible=Integer.parseInt(teclado.nextLine());
        var localizado=false;
        for (var llave:Snacks.getSnacks()){ //Se define la variable que almacenara cada referencia recorrida: var llave
            if (disponible== llave.getIdSnack()){//Se manda llamar la lista de la Clase Snacks.
                productos.add(llave);
                //Si coinicide la referencia, se agrega a la lista.
                //Llave tiene el Id del Snack de la lista, si coincide con el numero del usuario, se agrega el valor de Llave.
                System.out.println("Snack agregado!");
                localizado=true;
                break;
            }
        }

        if (!localizado){
            System.out.println("Snack no encontrado!");
        }
    }

// ***************   METODO QUE SUMA Y MUESTRA LOS PRODUCTOS DEL CARRITO

    private static void mostrarTicket(List<Snack>productos){
        var ticket= " *** Ticket de Venta ***";
        var total=0.0;
        for (var mostrando: productos){ //Se itera la lista del carrito a traves de la variable mostrando
            ticket+= "\n\t" + mostrando.getNombre() + "- $" + mostrando.getPrecio();
            total+= mostrando.getPrecio();
        }
        ticket+="\n\t Total -> $" + total;
        System.out.println(ticket);
    }

// ***************   METODO PARA AGREGAR  PRODUCTOS INVENTARIO

    private static void agregarProducto(Scanner teclado){
        System.out.println("Agrega un nuevo Snack al inventario");
        var nuevo=teclado.nextLine();
        System.out.println("Precio del Snack:");
        var precio=Double.parseDouble(teclado.nextLine());
        Snacks.addSnack(new Snack(nuevo,precio));
        System.out.println("Tu Snack se ha agregado correctamente");
        Snacks.inventario();


    }
}
