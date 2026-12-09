package clases;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Principal {
	public static int buscar(ArrayList<Profesor> aProfesores,String email) {
		for (int i=0;i<aProfesores.size();i++) {
			if (aProfesores.get(i).getEmail().equals(email)) {
				return i;
			}
		}
		return -1;
	}
	public static void listarProfes(ArrayList<Profesor> aProfesores) {
		Collections.sort(aProfesores);
		for (int i=0;i<aProfesores.size();i++) {
			System.out.println(aProfesores.get(i));
		}
	}
	
	public static boolean validar(String email) {
		String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
		if (email.matches(regex)) {
		    return true;
		} else {
		    return false;
		}
	}
	public static void mostrarGalardonados(ArrayList<Profesor> aProfesores,Scanner sc) {
		int anyo;
		ArrayList<Publicacion> aPublicaciones;
		boolean encontrado=false;
		
		System.out.println("Introduce el año: ");
		anyo=sc.nextInt();
		for (int i=0;i<aProfesores.size();i++){
			aPublicaciones=aProfesores.get(i).getPublicaciones();
			for (int j=0;j<aPublicaciones.size();j++) {
				if (aPublicaciones.get(j) instanceof Libro) {
					if (aPublicaciones.get(j).getFecha().getYear()==anyo) {
						if (((Libro)aPublicaciones.get(j)).isPremiado()) {
							System.out.println(aPublicaciones.get(j).getTitulo());
							System.out.println(aPublicaciones.get(j).getFecha());
							System.out.println(((Libro)aPublicaciones.get(j)).getIsbn());
							System.out.println(aProfesores.get(i).getNombre());
							System.out.println(aProfesores.get(i).getDepartamento());
						}
						
					}
				}
			}
			
		}
		
		
	}
	public static void anadirProfesor(ArrayList<Profesor> aProfesores,Scanner sc) {
		String email,nombre;
		System.out.println("Introduce el email: ");
		email=sc.next();
		if (!validar(email)) {
			System.out.println("Email con formato incorrecto");
		}else {
			if (buscar(aProfesores,email)==-1) {
				System.out.println("Introduce el nombre: ");
				nombre=sc.next();
				aProfesores.add(new Profesor(email,nombre));
			}else {
				System.out.println("Ese mail ya existe");
			}
			
		}
		
	}
	
	public static void anadirPublicaciones(ArrayList<Profesor> aProfesores,Scanner sc) {
		String email,respuesta,tipo, titulo,fa,isbn,medio;
		LocalDate fecha;
		boolean premiado;
		int pos;
		ArrayList<Publicacion> publicaciones;
		
		System.out.println("Introduce el email: ");
		email=sc.next();
		pos=buscar(aProfesores,email);
		if (pos!=-1) {
			publicaciones=aProfesores.get(pos).getPublicaciones();
			do {
				System.out.println("¿Quieres introducir un libro o un articulo ");
				tipo=sc.next();
				System.out.println("Fecha de publicacion: ");
				fa=sc.next();
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				fecha = LocalDate.parse(fa, formatter);
				System.out.println("Titulo: ");
				titulo=sc.next();
				if (tipo.equalsIgnoreCase("libro")) {
					System.out.println("Isbn: ");
					isbn=sc.next();
					System.out.println("Premiado: ");
					premiado=sc.nextBoolean();
					publicaciones.add(new Libro(fecha, titulo,isbn,premiado));
				}else if (tipo.equalsIgnoreCase("articulo")) {
					System.out.println("Medio: ");
					medio=sc.next();
					publicaciones.add(new Articulo(fecha, titulo,medio));
				}else {
					System.out.println("El tipo introducido no es correcto");
				}
				System.out.println("¿Quieres introducir mas? ");
				respuesta=sc.next();
			}while(respuesta.equalsIgnoreCase("si"));
		}else {
			System.out.println("Ese profesor no existe");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Profesor> aProfesores = new ArrayList<Profesor>();
		int opcion;
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("1- Añadir profesor");
			System.out.println("2- Añadir publicacion");
			System.out.println("3- Mostrar libros galardonados");
			System.out.println("4- Listar profesores");
			System.out.println("5- Salir");
			System.out.println("¿Qué quieres hacer?");
			opcion=sc.nextInt();
			switch(opcion){
				case 1: 
					anadirProfesor (aProfesores,sc);
					break;
				case 2: 
					anadirPublicaciones (aProfesores,sc);
				break;
				case 3: 
					mostrarGalardonados(aProfesores,sc);
					break;
				case 4: 
					listarProfes(aProfesores);
					break;
				case 5: 
					System.out.println("Salir");
					break;
			}
		}while (opcion!=5);
		sc.close();
	}
	

}
