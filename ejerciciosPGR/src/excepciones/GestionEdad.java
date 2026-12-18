package excepciones;

import java.util.Scanner;

/*
 Gestionar edad

El programa principal pedirá la edad de una persona y gestionará una excepción personalizada si la edad es inválida (negativa o demasiado alta). 
*/

public class GestionEdad {
	
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Introduce tu edad: ");
	        int edad = sc.nextInt();

	        try {
	            validarEdad(edad);
	            System.out.println("La edad es correcta.");

	        } catch (EdadInvalidaException e) {
	            System.out.println("Error: " + e.getMessage());
	        }

	        sc.close();
	    }

	    public static void validarEdad(int edad) throws EdadInvalidaException {

	        if (edad < 0 || edad > 120) {
	            throw new EdadInvalidaException(
	                "La edad debe estar entre 0 y 120 años."
	            );
	        }
	    }

}
