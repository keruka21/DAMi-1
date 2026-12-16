package ejercicioMapa;

import java.util.HashMap;
import java.util.Scanner;

/*Vamos a crear una aplicación para la gestión de publicaciones. De cada publicación
queremos almacenar su id (único para cada publicación), nombre y tipo. Tanto nombre
como id serán alfanuméricos, en cambio el atributo tipo define el tipo de público al que
está dirigida la publicación y está limitado exclusivamente a tres opciones: infantil,
adulto y senior (enum)
Los datos de las publicaciones se almacenan en una estructura que organiza los datos
por un código único (HashMap).
El programa principal gestiona las siguientes opciones:
1. Introducir nueva publicación.
2. Mostrar publicaciones.
3. Modificar publicación dado su id.
4. Eliminar publicación dado su id.
5. Salir
¿Qué quieres hacer?
*/


public class GestionPublicaciones {

	private static boolean esAlfanumerico(String s) {
	    boolean valido = false;

	    if (s != null) {
	        if (!s.isEmpty()) {
	            if (s.matches("[a-zA-Z0-9]+")) {
	                valido = true;
	            }
	        }
	    }

	    return valido;
	}   

    //
    private static Tipo leerTipo(Scanner sc) {
        System.out.print("Tipo (INFANTIL / ADULTO / SENIOR): ");
        String t;
        Tipo resultado = null;
        boolean valido = false;
        t = sc.next().toUpperCase();

        if (t.equals("INFANTIL")) {
            resultado = Tipo.INFANTIL;
            valido = true;
        } else if (t.equals("ADULTO")) {
            resultado = Tipo.ADULTO;
            valido = true;
        } else if (t.equals("SENIOR")) {
            resultado = Tipo.SENIOR;
            valido = true;
        }

        if (!valido) {
            System.out.println("Tipo no válido.");
        }
        return resultado;
    }

    //añadir publicación
    private static void nuevaPublicacion(HashMap<String, Publicacion> publicaciones, Scanner sc) {
        boolean valido = true;

        System.out.print("ID (alfanumérico): ");
        String id = sc.next();

        if (!esAlfanumerico(id)) {
            System.out.println("ID no válido: solo letras y números.");
            valido = false;
        }
        if (valido && publicaciones.containsKey(id)) {
            System.out.println("Ya existe una publicación con el ID: " + id);
            valido = false;
        }

        String nombre = "";
        if (valido) {
            System.out.print("Nombre (alfanumérico): ");
            nombre = sc.next();
            if (!esAlfanumerico(nombre)) {
                System.out.println("Nombre no válido: solo letras y números.");
                valido = false;
            }
        }

        Tipo tipo = null;
        if (valido) {
            tipo = leerTipo(sc);
            if (tipo == null) {
                valido = false;
            }
        }

        if (valido) {
            publicaciones.put(id, new Publicacion(id, nombre, tipo));
            System.out.println("Publicación registrada correctamente.");
        }
    }
    
    //mostrar publicaciones
    private static void mostrarPublicaciones(HashMap<String, Publicacion> publicaciones) {
        if (publicaciones.isEmpty()) {
            System.out.println("No hay publicaciones registradas.");
            return;
        }
        System.out.println("\n--- Listado de publicaciones ---");
        for (Publicacion p : publicaciones.values()) {
            System.out.println(p);
        }
    }

    //modificar puplicacion
    private static void modificarPublicacion(HashMap<String, Publicacion> publicaciones, Scanner sc) {
        System.out.print("ID a modificar: ");
        String id = sc.next();

        Publicacion pub = publicaciones.get(id);
        if (pub == null) {
            System.out.println("No se encontró la publicación con ID: " + id);
            return;
        }

        System.out.println("Actual: " + pub);

        System.out.print("Nuevo nombre (Enter para mantener): ");
        String nombre = sc.next();
        if (esAlfanumerico(nombre)) {
            pub.setNombre(nombre);
        }

        System.out.print("Nuevo tipo (Enter para mantener): ");
        String t = sc.next().toUpperCase();
        boolean tipoValido = false;
        if (t.equals("INFANTIL")) {
            pub.setTipo(Tipo.INFANTIL);
            tipoValido = true;
        } else if (t.equals("ADULTO")) {
            pub.setTipo(Tipo.ADULTO);
            tipoValido = true;
        } else if (t.equals("SENIOR")) {
            pub.setTipo(Tipo.SENIOR);
            tipoValido = true;
        }
        if (!tipoValido) {
            System.out.println("Tipo no válido, se mantiene el anterior.");
        }

        System.out.println("Publicación modificada: " + pub);
    }

    //eliminar
    private static void eliminarPublicacion(HashMap<String, Publicacion> publicaciones, Scanner sc) {
        System.out.print("ID a eliminar: ");
        String id = sc.next();

        if (publicaciones.remove(id) != null) {
            System.out.println("Publicación eliminada.");
        } else {
            System.out.println("No se encontró la publicación con ID: " + id);
        }
    }

    // salir
    private static void salir() {
        System.out.println("Saliendo del programa. Hasta pronto :-)");
    }

    
    public static void main(String[] args) {
        HashMap<String, Publicacion> publicaciones = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        int opcion;
        do {
            System.out.println("\n===== GESTIÓN DE PUBLICACIONES =====");
            System.out.println("1. Introducir nueva publicación");
            System.out.println("2. Mostrar publicaciones");
            System.out.println("3. Modificar publicación dado su id");
            System.out.println("4. Eliminar publicación dado su id");
            System.out.println("5. Salir");
            System.out.print("¿Qué quieres hacer? ");
            
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> nuevaPublicacion(publicaciones, sc);
                case 2 -> mostrarPublicaciones(publicaciones);
                case 3 -> modificarPublicacion(publicaciones, sc);
                case 4 -> eliminarPublicacion(publicaciones, sc);
                case 5 -> salir();
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }
}     
