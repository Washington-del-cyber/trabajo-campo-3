/* Sobrecarga de Métodos  */
//Se crea clase CALCULADORA
public class Calculadora{
    // Suma de dos enteros
    public static int sumar(int a, int b) {
        return a + b;
    }
    // Suma de tres enteros
    public static int sumar(int a, int b, int c) {
        return a + b + c;
    }
    // Suma de dos decimales
    public static double sumar(double a, double b) {
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println(" ******** CALCULADORA: ******** ");
        int s2 = sumar(20, 5);
        int s3 = sumar(10, 20, 5);
        double sd = sumar(17.3, 2.7);
        //El programa muestra los datos ingresados y sus resultados
        System.out.println("Suma (2 enteros) 3 + 5 = " + s2);
        System.out.println("Suma (3 enteros) 1 + 2 + 3 = " + s3);
        System.out.println("Suma (2 decimales) 2.5 + 4.1 = " + sd);
    }
}
