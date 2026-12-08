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
							// new Articulo(...) llama al constructor propio de Articulo
							profesor.getPublicaciones().add(new Articulo(fecha, titulo, medio));
							System.out.println("Artículo añadido correctamente.");
						}
					} else {
						System.out.println("Error: tipo de publicación no válido.");
					}

					System.out.print("¿Deseas introducir otra publicación? (S/N): ");
					continuar = sc.nextLine().trim();
				}
			}
		}
	}

	// 3. Mostrar los libros galardonados de un año concreto
	public static void mostrarLibrosGalardonados(ArrayList<Profesor> aProfesores, Scanner sc) {
		int anio; // Año consultado por el usuario
		int i; // Índice externo para recorrer los profesores
		int j; // Índice interno para recorrer las publicaciones de cada profesor
		Profesor profActual; // Profesor que se está revisando en cada iteración
		Publicacion pubActual; // Publicación actual del profesor
		Libro libroActual; // Referencia tipada como Libro cuando la publicación es un libro
		boolean hayLibros; // Indica si se ha encontrado al menos un libro premiado en ese año

		System.out.print("Introduce el año: ");
		anio = sc.nextInt();
		sc.nextLine();

		hayLibros = false;
		System.out.println("\n=== Libros galardonados en el año " + anio + " ===");

		// .size() y .get() son métodos propios de Java (ArrayList)
		for (i = 0; i < aProfesores.size(); i++) {
			profActual = aProfesores.get(i);
			// .getPublicaciones() es un método propio de Profesor; .size() y .get() son propios de Java
			for (j = 0; j < profActual.getPublicaciones().size(); j++) {
				pubActual = profActual.getPublicaciones().get(j);
				// instanceof es un operador propio de Java para comprobar el tipo real del objeto
				if (pubActual instanceof Libro) {
					libroActual = (Libro) pubActual;
					// .isPremiado() es un método propio de Libro; .getAnio() es un método propio de Publicacion
					if (libroActual.isPremiado() && libroActual.getAnio() == anio) {
						// .getFecha(), .getTitulo() y .getIsbn() son métodos propios de las clases del modelo;
						// .getNombre() y Profesor.getDepartamento() son métodos propios de Profesor
						System.out.println("Fecha: " + libroActual.getFecha()
								+ " | Título: " + libroActual.getTitulo()
								+ " | ISBN: " + libroActual.getIsbn()
								+ " | Profesor: " + profActual.getNombre()
								+ " | Departamento: " + Profesor.getDepartamento());
						hayLibros = true;
					}
				}
			}
		}

		if (!hayLibros) {
			System.out.println("No hay libros premiados en el año " + anio + ".");
		}
	}

	// 4. Listado de los profesores ordenados por nombre
	public static void listarProfesores(ArrayList<Profesor> aProfesores) {
		ArrayList<Profesor> copiaOrdenada; // Copia de la lista original para ordenarla sin modificar el orden base
		int i; // Índice para recorrer la lista ordenada

		// .isEmpty() es un método propio de Java (ArrayList)
		if (aProfesores.isEmpty()) {
			System.out.println("No hay profesores registrados.");
		} else {
			// new ArrayList<>(...) es constructor propio de Java; .sort() y Comparator.comparing() son métodos propios de Java;
			// Profesor::getNombre es referencia a un método propio de Profesor; String.CASE_INSENSITIVE_ORDER es constante de Java
			copiaOrdenada = new ArrayList<Profesor>(aProfesores);
			copiaOrdenada.sort(Comparator.comparing(Profesor::getNombre, String.CASE_INSENSITIVE_ORDER));

			System.out.println("\n=== Listado de profesores (ordenados por nombre) ===");
			// .size() y .get() son propios de Java; .toString() llama al método propio sobrescrito en Profesor
			for (i = 0; i < copiaOrdenada.size(); i++) {
				System.out.println(copiaOrdenada.get(i).toString());
			}
		}
	}

	// 5. Salir
	public static void salir() {
		System.out.println("Saliendo del programa. Hasta pronto :-)");
	}

	// Muestra un mensaje cuando la opción del menú no está entre 1 y 5.
	public static void opcionNoValida() {
		System.out.println("Opción no válida. Introduce una opción del 1 al 5.");
	}

	// MAIN ---------------------------------------------------------------------------------
	// Punto de entrada del programa: gestiona el menú repetitivo y coordina las opciones.
	public static void main(String[] args) {
		ArrayList<Profesor> aProfesores; // Colección principal donde se almacenan los profesores
		int opcion; // Opción del menú elegida por el usuario
		Scanner sc; // Objeto Scanner para leer datos desde la consola

		// new ArrayList<>() y new Scanner(...) son constructores propios de Java
		aProfesores = new ArrayList<Profesor>();
		sc = new Scanner(System.in);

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

			// Cada caso invoca a un método propio de la clase Principal
			switch (opcion) {
				case 1:
					introducir(aProfesores, sc);
					break;
				case 2:
					anadirPublicacion(aProfesores, sc);
					break;
				case 3:
					mostrarLibrosGalardonados(aProfesores, sc);
					break;
				case 4:
					listarProfesores(aProfesores);
					break;
				case 5:
					salir();
					break;
				default:
					opcionNoValida();
					break;
			}
		} while (opcion != 5);

		// .close() es un método propio de Java (Scanner)
		sc.close();
	}
}
