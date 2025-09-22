/*
 *Colecciones (ArrayList)
 */
import java.util.ArrayList;
//Se publica la clase Lsta de Estudiantes
public class ListaEstudiantes {
    public static void main(String[] args) {
        ArrayList<String> alumnos = new ArrayList<>();
        //LISTA DE CINCO ESTUDIANTES
        alumnos.add("JUAN");
        alumnos.add("DIEGO");
        alumnos.add("MARTIN");
        alumnos.add("EDUARDO");
        alumnos.add("MARCOS");
        System.out.println("LISTA DE ESTUDIANTES: ******* ");
        for (String nombre : alumnos) {
            System.out.println("- " + nombre);
        }
        // Eliminar el tercer nombre
        if (alumnos.size() >= 3) {
            String eliminado = alumnos.remove(2);
            System.out.println("\n* SE ELIMINO DE LA LISTA A: " + eliminado);
        }
        //Se muestra la lista de nombres restantes
        System.out.println("\n ***** LISTA FINAL *****");
        for (String nombre : alumnos) {
            System.out.println("- " + nombre);
        }
    }
}
