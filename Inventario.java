import java.util.ArrayList;
import java.util.Scanner;
//Se crea calse Inventario
public class Inventario {
    private ArrayList<String> productos = new ArrayList<>();
    public void agregar(String nombre) {
        productos.add(nombre + " - Precio: 0.0 - Cantidad: 1");
    }
    public void agregar(String nombre, double precio) {
        if (precio < 0) {
            //Si se ingresa precio negativo
            System.out.println(" ERROR (precio incorrecto)");
            return;
        }
        productos.add(nombre + " - Precio: " + precio + " - Cantidad: 1");
    }
    public void agregar(String nombre, double precio, int cantidad) {
        if (precio < 0 || cantidad < 0) {
            //No se permite cantidades negativas
            System.out.println(" ERROR DE REGISTRO (no ingrese cantidades negativas)");
            return;
        }
        productos.add(nombre + " - Precio: " + precio + " - Cantidad: " + cantidad);
    }
    public void mostrar() {
        if (productos.isEmpty()) {
            //Si selecciona opcion 4 sin ingresar datos, se muestra m,ensaje
            System.out.println(" ****** SIN REGISTROS EN EL INVENTARIO ******");
            return;
        }
        System.out.println("\n ****** INVENTARIO ******");
        for (String p : productos) {
            System.out.println("- " + p);
        }
    }
    public static void main(String[] args) {
        Inventario inv = new Inventario();
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            //A continuacion se despliega el menu de opciones
            System.out.println("\n ********** MENU DEL INVENTARIO ********** ");
            System.out.println("\n ***** AGREGUE PRODUCTO SEGUN OPCION ***** ");
            System.out.println("1. NOMBRE PRODUCTO");
            System.out.println("2. NOMBRE Y PRECIO");
            System.out.println("3. NOMBRE, PRECIO Y CANTIDAD");
            System.out.println("4. MOSTRAR INVENTARIO");
            //Segun opcion, ingresan los datos
            System.out.print(" * Selecciona una opción: ");
            while (!sc.hasNextInt()) {
                //En caso se elija una opcion diferente de (1-4), mostrar mensaje
                System.out.print(" *****INGRESE OPCION VALIDA DE MENU ****** ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();
            //Segun opcion, realizar accion
            switch (opcion) {
                case 1:
                    System.out.print(" * Ingresar el nombre: ");
                    String nombre1 = sc.nextLine();
                    inv.agregar(nombre1);
                    break;
                case 2:
                    System.out.print(" * Ingresar el nombre: ");
                    String nombre2 = sc.nextLine();
                    System.out.print(" * Ingresar el precio: ");
                    double precio2 = sc.nextDouble();
                    sc.nextLine();
                    inv.agregar(nombre2, precio2);
                    break;
                case 3:
                    System.out.print(" * Ingresar el nombre: ");
                    String nombre3 = sc.nextLine();
                    System.out.print(" * Ingresar el precio: ");
                    double precio3 = sc.nextDouble();
                    System.out.print(" * Ingresar la cantidad: ");
                    int cantidad3 = sc.nextInt();
                    sc.nextLine();
                    inv.agregar(nombre3, precio3, cantidad3);
                    break;
                case 4:
                    inv.mostrar();
                    break;
                
                default:
                    System.out.println(" **** ERROR, INGRESE OPCION VALIDA ****");
                    //Mensaje, si se ingresa opcion no comprendida entre 1-4
            }
        } while (opcion != 0);
        sc.close();
        //Sale de bucle y finaliza
    }
}
