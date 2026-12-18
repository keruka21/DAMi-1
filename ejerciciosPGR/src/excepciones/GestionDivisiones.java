package excepciones;

import java.util.Scanner;

/*
Gestión de divisiones

El programa principal pedirá dos números al usuario, intentará hacer la división (en un método) y
gestionará la excepción si ocurre un error (división entre cero).
ArithmeticException 
*/

public class GestionDivisiones {

    public static double division(int dividendo, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("División entre cero");
        }
        return (double) dividendo / divisor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double cociente;

        System.out.println("Introduce el dividendo: ");
        int dividendo = sc.nextInt();

        System.out.println("Introduce el divisor: ");
        int divisor = sc.nextInt();

        try {
            cociente = division(dividendo, divisor);
            System.out.println("La división es: " + cociente);
        } catch (ArithmeticException e) {
            System.out.println("Error: no es posible dividir entre cero.");
        }

        sc.close();
    }
}    