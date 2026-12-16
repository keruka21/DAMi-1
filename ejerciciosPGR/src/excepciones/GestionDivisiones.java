package excepciones;

import java.util.Scanner;

/*
Gestión de divisiones

El programa principal pedirá dos números al usuario, intentará hacer la división (en un método) y
gestionará la excepción si ocurre un error (división entre cero).
ArithmeticException 


*/

public class GestionDivisiones {
	
	public static double Division() {
		Scanner sc = new Scanner(System.in);
		int dividendo, divisor;
		double cociente;
		
		System.out.println("Introduce el dividendo: ");
		dividendo = sc.nextInt();
		
		System.out.println("Introduce el divisor: ");
		divisor = sc.nextInt();
						
		cociente = dividendo/divisor;
		return cociente;
	}

	public static void main(String[] args) {
		
		try {
			Division();
			System.out.println("La división es: " +cociente);
		}catch (ArithmeticException e) {
			System.out.println("Error, no es posible dividir entre cero.");
		}
		
	}

}
