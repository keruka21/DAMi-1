package excepciones;
import java.util.Scanner;

public class Principal2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = 0;
		boolean error;
		String cadena;
		
		do {
			error=false;
			System.out.println("Introduce un número: ");
			cadena = sc.next();
			try {
				num = Integer.parseInt(cadena); //parsea el string para sacar el int
			}catch(NumberFormatException e) {
				System.out.println("ERROR, no has introducido un número");
				error = true;
			}
		}while(error);
		
		System.out.println("El número introducido es: " +num);
		sc.close();
	}

}