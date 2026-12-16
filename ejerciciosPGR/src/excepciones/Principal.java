package excepciones;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = 0;
		boolean error;
		
		do {
			error=false;
			System.out.println("Introduce un número: ");
			try {
				num = sc.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("ERROR, no has introducido un número");
				sc.next(); //limpieza de buffer
				error = true;
			}
		}while(error);
		
		System.out.println("El número introducido es: " +num);
		sc.close();
	}

}
