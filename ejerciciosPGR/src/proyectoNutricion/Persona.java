package proyectoNutricion;

import java.time.LocalDate;

public class Persona {
	protected String dni;
	protected String nombre;
	protected LocalDate fechaNacimiento;
	
	//constructores
	
	public Persona(String dni, String nombre, LocalDate fechaNacimiento) {
		this.dni = dni;
		this.nombre = nombre;
		this.fechaNacimiento  = fechaNacimiento;
	}

	public Persona() {
		this.dni = "";
		this.nombre = "";
		this.fechaNacimiento = null;
	}
	
	//get & set

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	
	//to-string

	@Override
	public String toString() {
		return "Persona [dni=" + dni + ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento + "]";
	}
	
	
	
}
