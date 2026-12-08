package coleccionProfesor;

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

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Principal {

	// MÉTODOS AUXILIARES -------------------------------------------------------------------

	// Comprueba si ya existe un profesor en la lista con el email indicado.
	public static boolean existe(ArrayList<Profesor> aProfesores, String email) {
		boolean encontrado; // Bandera que indica si se ha encontrado el profesor
		int i; // Índice para recorrer el ArrayList de profesores

		encontrado = false;
		i = 0;
		// .size() es un método propio de Java (ArrayList)
		while (i < aProfesores.size() && !encontrado) {
			// .get() es un método propio de Java (ArrayList); .getEmail() es un método propio de la clase Profesor;
			// .equalsIgnoreCase() es un método propio de Java (String)
			if (aProfesores.get(i).getEmail().equalsIgnoreCase(email)) {
				encontrado = true;
			}
			i++;
		}
		return encontrado;
	}

	// Busca y devuelve el objeto Profesor asociado a un email, o null si no existe.
	public static Profesor buscarPorEmail(ArrayList<Profesor> aProfesores, String email) {
		Profesor profEncontrado; // Referencia al profesor encontrado (null si no existe)
		boolean encontrado; // Bandera para detener el bucle al encontrar coincidencia
		int i; // Índice para recorrer el ArrayList de profesores

		profEncontrado = null;
		encontrado = false;
		i = 0;
		// .size() es un método propio de Java (ArrayList)
		while (i < aProfesores.size() && !encontrado) {
			// .get() y .equalsIgnoreCase() son métodos propios de Java; .getEmail() es un método propio de Profesor
			if (aProfesores.get(i).getEmail().equalsIgnoreCase(email)) {
				profEncontrado = aProfesores.get(i);
				encontrado = true;
			}
			i++;
		}
		return profEncontrado;
	}

	// Valida que el email cumpla con la expresión regular exigida en el enunciado.
	public static boolean validarEmail(String email) {
		String regex; // Patrón de expresión regular para validar el formato del email

		regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
		// Pattern.matches() es un método propio de Java (clase Pattern)
		return Pattern.matches(regex, email);
	}

	// Lee una fecha por consola en formato AAAA-MM-DD y la convierte a LocalDate.
	public static LocalDate leerFecha(Scanner sc) {
		LocalDate fecha; // Objeto fecha resultante si el formato es válido
		boolean fechaValida; // Controla si el usuario ha introducido una fecha válida
		String textoFecha; // Cadena introducida por el usuario antes de parsear

		fecha = null;
		fechaValida = false;
		while (!fechaValida) {
			// System.out.print() es un método propio de Java; .nextLine() y .trim() son métodos propios de Java
			System.out.print("Introduce la fecha de publicación (AAAA-MM-DD): ");
			textoFecha = sc.nextLine().trim();
			try {
				// LocalDate.parse() es un método propio de Java (clase LocalDate)
				fecha = LocalDate.parse(textoFecha);
				fechaValida = true;
			} catch (DateTimeParseException e) {
				// System.out.println() es un método propio de Java
				System.out.println("Error: formato de fecha no válido. Usa AAAA-MM-DD (ejemplo: 2025-03-15).");
			}
		}
		return fecha;
	}

	// Solicita 'S' o 'N' para indicar si un libro ha sido premiado y devuelve un booleano.
	public static boolean leerPremiado(Scanner sc) {
		boolean premiado; // Valor booleano final (true para 'S', false para 'N')
		boolean respuestaValida; // Controla que la respuesta sea únicamente 'S' o 'N'
		String resp; // Texto introducido por el usuario

		premiado = false;
		respuestaValida = false;
		while (!respuestaValida) {
			// System.out.print(), .nextLine(), .trim() y .equalsIgnoreCase() son métodos propios de Java
			System.out.print("¿Ha sido premiado? (S/N): ");
			resp = sc.nextLine().trim();
			if (resp.equalsIgnoreCase("S")) {
				premiado = true;
				respuestaValida = true;
			} else if (resp.equalsIgnoreCase("N")) {
				premiado = false;
				respuestaValida = true;
			} else {
				System.out.println("Error: introduce únicamente 'S' o 'N'.");
			}
		}
		return premiado;
	}

	// MÉTODOS MENÚ ------------------------------------------------------------------------

	// 1. Introducir un nuevo profesor
	public static void introducir(ArrayList<Profesor> aProfesores, Scanner sc) {
		String email; // Correo electrónico del nuevo profesor (identificador único)
		String nombre; // Nombre completo del nuevo profesor

		System.out.print("Introduce el email del profesor: ");
		email = sc.nextLine().trim();

		// validarEmail() es un método propio de Principal
		while (!validarEmail(email)) {
			System.out.println("Error: el email no tiene formato válido.");
			System.out.print("Introduce un email válido: ");
			email = sc.nextLine().trim();
		}

		// existe() es un método propio de Principal
		if (existe(aProfesores, email)) {
			System.out.println("Error: el profesor ya existe.");
		} else {
			System.out.print("Introduce el nombre del nuevo profesor: ");
			nombre = sc.nextLine().trim();
			// new Profesor(...) llama al constructor propio de Profesor; new ArrayList<>() y .add() son propios de Java
			aProfesores.add(new Profesor(email, nombre, new ArrayList<Publicacion>()));
			System.out.println("Profesor añadido correctamente.");
		}
	}

	// 2. Añadir publicación
	public static void anadirPublicacion(ArrayList<Profesor> aProfesores, Scanner sc) {
		String email; // Email del profesor al que se le añadirá la publicación
		Profesor profesor; // Profesor encontrado en la lista
		String continuar; // Controla si el usuario quiere añadir más publicaciones ('S' o 'N')
		int tipo; // Tipo de publicación elegido (1: Libro, 2: Artículo)
		String titulo; // Título de la publicación
		LocalDate fecha; // Fecha de publicación
		String isbn; // Código ISBN del libro
		boolean premiado; // Indica si el libro ha sido premiado
		String medio; // Medio en el que se publicó el artículo

		System.out.print("Introduce el email del profesor: ");
		email = sc.nextLine().trim();

		// validarEmail() es un método propio de Principal
		if (!validarEmail(email)) {
			System.out.println("Error: el email introducido no tiene un formato válido.");
		} else {
			// buscarPorEmail() es un método propio de Principal
			profesor = buscarPorEmail(aProfesores, email);
			if (profesor == null) {
				System.out.println("Error: no existe ningún profesor con ese email.");
			} else {
				// mostrarDatosCompletos() es un método propio de la clase Profesor
				profesor.mostrarDatosCompletos();
				continuar = "S";

				while (continuar.equalsIgnoreCase("S")) {
					System.out.println("\n¿Qué tipo de publicación deseas añadir?");
					System.out.println("1. Libro");
					System.out.println("2. Artículo");
					System.out.print("Elige tipo (1 o 2): ");
					// .nextInt() y .nextLine() son métodos propios de Java (Scanner)
					tipo = sc.nextInt();
					sc.nextLine();

					if (tipo == 1 || tipo == 2) {
						System.out.print("Introduce el título: ");
						titulo = sc.nextLine().trim();
						// leerFecha() es un método propio de Principal
						fecha = leerFecha(sc);

						if (tipo == 1) {
							System.out.print("Introduce el ISBN (letras y números): ");
							isbn = sc.nextLine().trim();
							// leerPremiado() es un método propio de Principal
							premiado = leerPremiado(sc);
							// .getPublicaciones() es un método propio de Profesor; .add() es propio de Java;
							// new Libro(...) llama al constructor propio de Libro
							profesor.getPublicaciones().add(new Libro(fecha, titulo, isbn, premiado));
							System.out.println("Libro añadido correctamente.");
						} else {
							System.out.print("Introduce el medio de publicación: ");
							medio = sc.nextLine().trim();
							// .getPublicaciones() es un método propio de Profesor; .add() es propio de Java;
							//
