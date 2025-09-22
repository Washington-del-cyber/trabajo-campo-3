import java.util.Scanner;
//Se crea clase Manejo Multiple de Errores
public class ManejoMultiplesExcepciones {
    static class NumeroNegativoException extends Exception {
        public NumeroNegativoException(String message) {
            super(message);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Se aplica el while hasta que cumpla condicion
        while (true) {
            System.out.print(" * INGRESE NUMERO (evite numero negativo): ");
            String entrada = sc.nextLine();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor < 0) {
                    throw new NumeroNegativoException(" Ingrese un numero positivo " + valor);
                }
                System.out.println(" * USTED INGRESO EL NUMERO: " + valor);
                break; 
            } catch (NumberFormatException nfe) {
                System.out.println(" Error: ingresar un numero entero");
                //El error se muestra si no se ingresa numero entero
            } catch (NumeroNegativoException nne) {
                System.out.println(" ***** INCORRECTO ***** " + nne.getMessage());
                //Si en caso es negativo, mensaje 
            }
        }
        sc.close(); //sale de bucle
    }
}
