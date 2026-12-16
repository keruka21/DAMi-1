package maps;

import java.util.Scanner;
import java.util.HashMap;

public class PublicacionPrincipal {

	/*public static boolean buscar(HashMap<String, Publicacion> map, String id) {

		boolean existe = map.containsKey(id); // toto kontroluje ci existuje
												// dany key

		return existe;
	}*/

	public static void introducir(HashMap<String, Publicacion> map,
			Scanner teclado) {
		String id, nombre, respuestaTipo;
		Tipo tipo = null;
		boolean existe;

		do {
			System.out.println("Dime id: ");
			id = teclado.next();
			if (map.containsKey(id)) {
				// existe=buscar(map,id);
				// if(existe==true) {
				System.err.println("Publicacion con ese id ya existe.");
			}
		} while (map.containsKey(id));

		System.out.println("Dime nombre: ");
		nombre = teclado.next();

		do {
			System.out.println("Dime tipo INFANTIL | ADULTO | SENIOR");
			respuestaTipo = teclado.next();

			if (respuestaTipo.equalsIgnoreCase("INFANTIL")) {
				tipo = Tipo.INFANTIL;
			} else if (respuestaTipo.equalsIgnoreCase("ADULTO")) {
				tipo = Tipo.ADULTO;
			} else if (respuestaTipo.equalsIgnoreCase("SENIOR")) {
				tipo = Tipo.SENIOR;
			} else {
				System.out.println("Tipo incorrecto");
			}
		} while (!respuestaTipo.equalsIgnoreCase("INFANTIL")
				&& !respuestaTipo.equalsIgnoreCase("ADULTO")
				&& !respuestaTipo.equalsIgnoreCase("SENIOR"));

		Publicacion p1 = new Publicacion(id, nombre, tipo);

		map.put(id, p1);

		System.out.println("Publicacion añadida correctamente.");

	}

	public static void mostrarPublicaciones(HashMap<String, Publicacion> map) {

		// hashmap nezarucuje poradie, nemusi ich vypisat v takom poradi v akom
		// sme ich dali

		if (!map.isEmpty()) {
			for (Publicacion p : map.values()) {
				System.out.println(p);
			}
		} else {
			System.out.println("No hay publicaciones.");
		}

	}

	public static void modificar(HashMap<String, Publicacion> map,
			Scanner teclado) {
		boolean existe;
		String id, respuestaModificar, tip1 = "nombre", tip2 = "tipo", nombre, respuestaTipo;
		Tipo tipo = null;

		if (!map.isEmpty()) {
			System.out.println("Dime id: ");
			id = teclado.next();

			//existe = buscar(map, id);
			if (map.containsKey(id)) {
				do {
					System.out.println("Que quieres modificar nombre o tipo ?");
					respuestaModificar = teclado.next();
					if (respuestaModificar.equalsIgnoreCase(tip1)) {
						System.out.println("Dime nuevo nombre de la publicacion:");
						nombre = teclado.next();
						map.get(id).setNombre(nombre);

						System.out.println("Nombre modificado correctamente.");

					} else if (respuestaModificar.equalsIgnoreCase(tip2)) {
						do {
							System.out.println("Dime tipo INFANTIL | ADULTO | SENIOR");
							respuestaTipo = teclado.next();

							if (respuestaTipo.equalsIgnoreCase("INFANTIL")) {
								tipo = Tipo.INFANTIL;
							} else if (respuestaTipo.equalsIgnoreCase("ADULTO")) {
								tipo = Tipo.ADULTO;
							} else if (respuestaTipo.equalsIgnoreCase("SENIOR")) {
								tipo = Tipo.SENIOR;
							} else {
								System.out.println("Tipo incorrecto");
							}
						} while (!respuestaTipo.equalsIgnoreCase("INFANTIL")
								&& !respuestaTipo.equalsIgnoreCase("ADULTO")
								&& !respuestaTipo.equalsIgnoreCase("SENIOR"));

						map.get(id).setTipo(tipo);
						System.out.println("Tipo modificado correctamente.");
					}

				} while (!respuestaModificar.equalsIgnoreCase(tip1)
						&& !respuestaModificar.equalsIgnoreCase(tip2));// opakuj
																		// dovtedy
																		// kym
																		// je
																		// zla
																		// moznost

			} else {
				System.err.println("No existe nignuna publicacion con ese id.");
			}

		} else {
			System.err.println("No hay publicaciones.");
		}
	}

	public static void eliminar(HashMap<String, Publicacion> map,
			Scanner teclado) {
		String id;
		boolean existe;

		if (!map.isEmpty()) {
			System.out.println("Dime id: ");
			id = teclado.next();

			//existe = buscar(map, id);
			if (map.containsKey(id)) {
				map.remove(id);
				System.out.println("Publicacion con id" + id +" está eliminada correctamente.");
			} else {
				System.err.println("No hay publicacion con ese id.");
			}
		} else {
			System.out.println("No hay publicaciones.");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<String, Publicacion> map = new HashMap<String, Publicacion>();

		Scanner teclado = new Scanner(System.in);

		int opcion;

		do {
			System.out.println("\n====Menu====");
			System.out.println("1.- Introducir nueva publicacion.. ");
			System.out.println("2.- Mostrar publicaciones. ");
			System.out.println("3.- Modificar publicacion dado su id. ");
			System.out.println("4.- Eliminar publicacion dado su id. ");
			System.out.println("5.Salir");
			System.out.print("\n¿Que deseas hacer?: ");
			opcion = teclado.nextInt();

			switch (opcion) {
			case 1:
				introducir(map, teclado);
				break;

			case 2:
				mostrarPublicaciones(map);
				break;

			case 3:
				modificar(map, teclado);
				break;

			case 4:
				eliminar(map, teclado);
				break;

			case 5:
				System.out.println("Agur");
				break;

			default:
				System.out.println("Error");
				break;
			}

		} while (opcion != 5);

		teclado.close();
	}

}
