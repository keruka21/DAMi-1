package coleccionProfesor;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.time.LocalDate;

/*
Vamos a hacer un programa para gestionar las publicaciones de los profesores de cierta universidad.
Crear todas las clases tal y como se especifica.
Por cada profesor queremos saber: 
• Email: identificador único del profesor 
• Nombre 
• Nombre de departamento (estático, será "Informática")
• Colección de publicaciones: Las publicaciones podrán ser: libros o artículos 
De cada publicación nos interesa saber: 
• Fecha de publicación 
• Título 
De cada libro queremos saber: 
• ISBN: Identificador único de libro (letras y números) 
• Premiado: S/N si el libro ha sido premiado o no en algún momento 
De cada artículo queremos saber: 
• Medio: lugar de publicación (El Correo, Muy interesante, Nature…) 
El programa principal gestiona un menú repetitivo como se especifica a continuación: (Cada opción debe ser un método)
1. Introducir un nuevo profesor. 
Se pide el email del profesor. Si ya existe, se muestra un mensaje de error.
Si no existe, se pide el nombre del profesor. 
Se deberá validar que el email introducido tiene formato correcto, esto es, que cumple el siguiente patrón:

String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
(Para realizar esta parte debéis buscar información sobre Pattern.matches)

2. Añadir publicación.
Se pide el email del profesor (comprobar que sea válido).
Si no existe, se mostrará un mensaje de error. Si existe, se mostrará toda la información disponible incluyendo las publicaciones.
Se dará la opción de introducir tantas publicaciones como el usuario desee.

3. Mostrar los libros galardonados de un año concreto.
Se pide un año. Por cada libro premiado en ese año, mostramos: fecha, título, isbn, nombre del profesor y nombre del departamento.
4. Listado de los profesores
Listar los datos de los profesores ordenados por nombre.
5. Salir
*/

public class Principal {

    // MÉTODOS AUXILIARES
    public static boolean existe(ArrayList<Profesor> aProfesores, String email) {
        boolean encontrado = false;
        int i = 0;
        while (i < aProfesores.size() && !encontrado) {
            if (aProfesores.get(i).getEmail().equals(email)) {
                encontrado = true;
            }
            i++;
        }
        return encontrado;
    }
    
    public static Profesor buscarPorEmail(ArrayList<Profesor> aProfesores, String email) {
        for (int i = 0; i < aProfesores.size(); i++) {
            if (aProfesores.get(i).getEmail().equals(email)) {
                return aProfesores.get(i);
            }
        }
        return null;
    }

    public static boolean validarEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
        return Pattern.matches(regex, email);
    }

    // MÉTODOS MENÚ------------------------------------------------------------------------

    // 5. Salir
    public static void salir() {
        System.out.println("Saliendo del programa. Hasta pronto :-)");
    }

    // 1. Introducir
    public static void introducir(ArrayList<Profesor> aProfesores, Scanner sc) {
        String email, nombre;

        System.out.print("Introduce el email del profesor: ");
        email = sc.next();

        while (!validarEmail(email)) {
            System.out.println("Error: el email no tiene formato válido.");
            System.out.print("Introduce un email válido: ");
            email = sc.next();
        }

        if (existe(aProfesores, email)) {
            System.out.println("El profesor ya existe.");
        } else {
            System.out.print("Introduce el nombre del nuevo profesor: ");
            nombre = sc.next();
            aProfesores.add(new Profesor(email, nombre, null));
            System.out.println("Profesor añadido correctamente.");
        }
    }
    
    
    /*public static void introducir(ArrayList<Profesor> aProfesores, Scanner sc) {
        String email, nombre;

        System.out.print("Introduce el email del profesor: ");
        email = sc.next();

        while (!validarEmail(email)) {
            System.out.println("Error: el email no tiene formato válido.");
            System.out.print("Introduce un email válido: ");
            email = sc.next();
        }

        if (existe(aProfesores, email)) {
            System.out.println("El profesor ya existe.");
        } else {
            System.out.print("Introduce el nombre del nuevo profesor: ");
            nombre = sc.next();
            aProfesores.add(new Profesor(email, nombre, new ArrayList<>()));
            System.out.println("Profesor añadido correctamente.");
        }
    }*/
	
	//2.Añadir publicación
    
    
    
//MAIN-------------------------------------------------------------------------------------------------------------------
	
	public static void main(String[] args) {
		//VARIABLES
		ArrayList<Profesor> aProfesores = new ArrayList<Profesor>();
		int opcion;
		Scanner sc = new Scanner(System.in);
		
	       
        do {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Introducir un nuevo profesor");
            System.out.println("2. Añadir publicación");
            System.out.println("3. Mostrar libros galardonados de un año concreto");
            System.out.println("4. Listado de los profesores");
            System.out.println("5. Salir");
         
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                	introducir(aProfesores, sc);
                    break;
                case 2:
                	System.out.println("en construcción");
                    break;
                case 3:
                	System.out.println("en construcción");
                    break;
                case 4:
                	listarProfesores(aProfesores, sc);
                    break;
                case 5:
                	System.out.println("en construcción");
                    break;
                default:
                	System.out.println("Opción no válida. Introduce una opción del 1 al 5");
                    break;
            }
        } while (opcion != 5);

        sc.close();
		    	
	}
}
