package excepciones;

import java.util.Scanner;

/*Gestión de notas
El programa principal será el encargado de pedir una nota al usuario y enviar esa nota a un método para validar si es correcta.
Además deberá capturar y gestionar la excepción si la nota es incorrecta.  IllegalArgumentException
*/

public class GestionNotas {
	
	public static void validarNota(int nota) {
	    if (nota < 0 || nota > 10) {
	        throw new IllegalArgumentException("Nota fuera de rango. La nota debe estar entre 0 y 10");
	    }
	}

	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Introduce la nota:");
	    int nota = sc.nextInt();

	    try {
	        validarNota(nota);
	        System.out.println("Nota válida: " + nota);
	    } catch (IllegalArgumentException e) {
	        System.out.println("ERROR:" + e.getMessage());
	    }

	    sc.close();
	}
	
}