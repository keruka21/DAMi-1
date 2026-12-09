package proyectoNutricion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;

/*Vamos a hacer un programa para controlar la gestión de una clínica de nutrición. 
Por cada cliente guardamos toda la información correspondiente a persona (dni, nombre y fecha nacimiento) y además: 
• Código de cliente: se forma automáticamente con las dos primeras letras del nombre en mayúsculas, un guión y los dos últimos dígitos del año. No controlar que pueda haber repetidos 
Ejemplos: 
	Un cliente de nombre Ana nacida el 17-11-1959 tiene como código: AN-59. 
	Kepa nacido el 23-04-2001 tiene como código: KE-01 
• Altura en metros (ejemplo: 1.72). No controlar los rangos mínimo y máximo 
• ArrayList con las parejas de mediciones: fecha y peso (en kilos) 
Crear la clase Cliente teniendo en cuenta que hereda de la clase Persona indicada.
Por cada Empleado guardamos los atributos de persona (nombre y fecha nacimiento) y además: 
•	Departamento. Solo podrá tener los valores rrhh, comercial o administrativo (Gestionar mediante un enumerado)
•	La fecha de alta en la empresa 
Crear la clase empelado teniendo en cuenta lo indicado. El programa gestiona un menú repetitivo tal y como se especifica a continuación:
1.- Alta Cliente/Empleado: Se preguntará qué se quiere introducir y se manejará un único ArrayList.
En el caso de introducir un cliente se le informará del código de cliente que le ha sido asignado y se le dará la opción de introducir más de una pareja de fecha/peso (mínimo introducirá 1).
Se deberá realizar la comprobación del formato del dni.

String regexDNI = "^[0-9]{8}[A-Z]$";

2.- Listado de clientes: Si no hay clientes se indicará mediante un mensaje. Si hay, por cada cliente se sacará: 
•	Nombre, edad, código de cliente y el índice de masa corporal
•	IMC = peso / (altura*altura) 
*NOTA: El peso que será tenido en cuenta para este cálculo será el último del ArrayList. Controlar aquí la posible excepción de dividir por cero.
3.- Listado de empleados ordenados por nombre
4.- Eliminar un Empleado dado su dni
5.- Buscar un cliente dado su código de cliente
*/

public class PrincipalNutricion {
	
	//MÉTODOS AUXILIARES
	
	// Valida que el email cumpla con la expresión regular exigida en el enunciado.
		public static boolean validarDni(String dni) {
			String regex = "^[0-9]{8}[A-Z]$";
			return Pattern.matches(regex, dni);
		}
	
	//METODOS MENÚ
	
/*6. Salir*/
		public static void salir() {
			System.out.println("Saliendo del programa. Hasta pronto :-)");
		}
	
/*1.- Alta Cliente/Empleado: Se preguntará qué se quiere introducir y se manejará un único ArrayList.
En el caso de introducir un cliente se le informará del código de cliente que le ha sido asignado y
se le dará la opción de introducir más de una pareja de fecha/peso (mínimo introducirá 1).
Se deberá realizar la comprobación del formato del dni.

String regexDNI = "^[0-9]{8}[A-Z]$";*/
		
		public static void alta(ArrayList<Persona> aPersonas, Scanner sc) {
			int tipoPersona, anio;
			String nombre, dni, codigoCliente, letrasCodigoCliente, numerosCodigoCliente, continuar;
			LocalDate fechaNacimiento, fechaMedicion;
			double peso;
			
			System.out.println("¿A quien quieres dar de alta? \n 1.Cliente \n2.Eempleado");
			tipoPersona = sc.nextInt();
			if(tipoPersona == 1 | tipoPersona ==2) {
				System.out.println("Introduce el nombre:");
				nombre = sc.next();
				System.out.println("Introduce el dni");
				dni = sc.next();
				while (!validarDni(dni)) {
					System.out.println("Error: el DNI no tiene formato válido.");
					System.out.print("Introduce un dni válido: ");
					dni = sc.next();
				}
				 if (tipoPersona == 1) {
					 System.out.println("Introduce la fecha de nacimiento (yyyy-mm-dd):");
					 fechaNacimiento = LocalDate.parse(sc.next());
					 letrasCodigoCliente = nombre.substring(0, 2).toUpperCase();
					 anio = fechaNacimiento.getYear();
					 numerosCodigoCliente = String.valueOf(anio).substring(2);   
					 codigoCliente = letrasCodigoCliente + "-" + numerosCodigoCliente;
					 System.out.println("codigo de cliente" + codigoCliente);
					 
					 do{
						 System.out.println("Introduce la fecha medición (yyyy-mm-dd)");
						 fechaMedicion = LocalDate.parse(sc.next());
						 System.out.println("Introduce tu peso en kg");
						 peso = sc.nextDouble();
						 ArrayList<Medicion> aMediciones=new ArrayList<Medicion>();
						 System.out.println("¿quieres continuar? SI/NO"); 
						 continuar = sc.next();
						
					 }while(continuar != "NO" || continuar != "no");
					 
				 }
				
			}else {
				System.out.println("Opción no válida");
			}
		}
	
/*2.- Listado de clientes: Si no hay clientes se indicará mediante un mensaje. Si hay, por cada cliente se sacará: 
•	Nombre, edad, código de cliente y el índice de masa corporal
•	IMC = peso / (altura*altura) */
	
		public static void listarClientes(ArrayList<Persona> aPersonas, Scanner sc) {
			System.out.println("Saliendo del programa. Hasta pronto :-)");
		}
/*3.- Listado de empleados ordenados por nombre
*/
		public static void listarEmpleado(ArrayList<Persona> aPersonas, Scanner sc) {
			System.out.println("Saliendo del programa. Hasta pronto :-)");
		}
/*4.- Eliminar un Empleado dado su dni
*/
		public static void eliminarEmpleado(ArrayList<Persona> aPersonas, Scanner sc) {
			System.out.println("Saliendo del programa. Hasta pronto :-)");
		}
		
/*5.- Buscar un cliente dado su código de cliente
*/

		public static void buscarCliente(ArrayList<Persona> aPersonas, Scanner sc) {
			System.out.println("Saliendo del programa. Hasta pronto :-)");
		}
		
//MAIN-----------------------------------------------------------------------------------------------------------------------
	public static void main(String[] args) {
		//variables
		ArrayList<Persona> aPersonas=new ArrayList<Persona>();
		int opcion;
		Scanner sc = new Scanner(System.in);


		do {
			System.out.println("\n=== MENÚ ===");
			System.out.println("1. Alta Cliente/Empleado:");
			System.out.println("2. Listado de clientes");
			System.out.println("2. Listado de empleados ordenados por nombre");
			System.out.println("4. Eliminar un Empleado dado su dni");
			System.out.println("5. Buscar un cliente dado su código de cliente");
			System.out.println("6. Salir");

			System.out.print("Elige una opción: ");
			opcion = sc.nextInt();
			sc.nextLine();

			// Cada caso invoca a un método propio de la clase Principal
			switch (opcion) {
				case 1:
					alta(aPersonas, sc);
					break;
				case 2:
					listarClientes(aPersonas, sc);
					break;
				case 3:
					listarEmpleado(aPersonas, sc);
					break;
				case 4:
					eliminarEmpleado(aPersonas, sc);
					break;
				case 5:
					buscarCliente(aPersonas, sc);
					break;
				case 6:
					salir();
					break;
				default:
					System.out.println("Opción no válida. Introduce una opción del 1 al 6.");
					break;
			}
		} while (opcion != 6);

		// .close() es un método propio de Java (Scanner)
		sc.close();
	}
}

