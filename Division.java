/*
 *Manejo de Errores */
import java.util.Scanner;
import java.util.InputMismatchException;
//Se crea la clase DIVISION
public class Division {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try { 
            System.out.println(" ***** DIVISION CON ENTEROS ***** ");
            //Los numeros ingresados (siempre deben ser enteros positivos)
            System.out.print("Ingrese el dividendo (entero): ");
            int a = sc.nextInt();
            System.out.print("Ingrese el divisor (entero): ");
            int b = sc.nextInt();
            if (b == 0) {
                System.out.println("ERROR: división entre cero no permitida");
                //No se permite una division por el numero 0 (se maneja error)
            } else {
                //Se muestra resultado si se cumple condicion
                double resultado = (double) a / b;
                System.out.println("Resultado: " + resultado);
            }
        } catch (InputMismatchException ime) {
            System.out.println("ERROR: debe ingresar números enteros válidos");
            //No se permite un numero decimal
        } finally {
            sc.close();
        }
    }
}