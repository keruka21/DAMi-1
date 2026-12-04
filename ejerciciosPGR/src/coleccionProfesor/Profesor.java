package coleccionProfesor;

import java.util.ArrayList;

public class Profesor {
	private String email;
	private String nombre;
	private static final String DEPARTAMENTO="informatica";
	private ArrayList<Publicacion> publicaciones;
	
	public Profesor(String email, String nombre, ArrayList<Publicacion> publicaciones) {
		this.email = email;
		this.nombre = nombre;
		this.publicaciones = publicaciones;
	}
	
	public Profesor() {
		this.email = "";
		this.nombre = "";
		this.publicaciones = new ArrayList<Publicacion>();
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public ArrayList<Publicacion> getPublicaciones() {
		return publicaciones;
	}

	public void setPublicaciones(ArrayList<Publicacion> publicaciones) {
		this.publicaciones = publicaciones;
	}

	public static String getDepartamento() {
		return DEPARTAMENTO;
	}

	@Override
	public String toString() {
		return "Profesor [email=" + email + ", nombre=" + nombre + ", publicaciones=" + publicaciones + "]";
	}
	
}
