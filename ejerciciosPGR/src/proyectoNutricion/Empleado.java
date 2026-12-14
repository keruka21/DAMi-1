package proyectoNutricion;

import java.time.LocalDate;

public class Empleado extends Persona {
	private Departamento departamento;
	private LocalDate fechaAlta;
	
	//constructores
	public Empleado(String dni, String nombre, LocalDate fechaNac, Departamento departamento, LocalDate fechaAlta) {
		super(dni, nombre, fechaNac);
		this.departamento = departamento;
		this.fechaAlta = fechaAlta;
	}
	
	public Empleado() {
		super();
		this.departamento = null;
		this.fechaAlta = null;
	}
//get & set
	public Departamento getDepartamento() {
		return departamento;
	}

	public void setDepartamento(Departamento departamento) {
		this.departamento = departamento;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	
//to string
	@Override
	public String toString() {
		return "Empleado [departamento=" + departamento + ", fechaAlta=" + fechaAlta + ", dni=" + dni + ", nombre="
				+ nombre + ", fechaNacimiento=" + fechaNacimiento + "]";
	}
	
}
