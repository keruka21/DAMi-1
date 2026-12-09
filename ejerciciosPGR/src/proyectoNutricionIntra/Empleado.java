package proyectoNutricionIntra;

import java.time.LocalDate;

public class Empleado extends Persona {
	private Departamento dpto;
	private LocalDate fechaAlta;
	
	
	public Empleado(String dni, String nombre, LocalDate fechaNac, Departamento dpto, LocalDate fechaAlta) {
		super(dni, nombre, fechaNac);
		this.dpto = dpto;
		this.fechaAlta = fechaAlta;
	}
	public Departamento getDpto() {
		return dpto;
	}
	public void setDpto(Departamento dpto) {
		this.dpto = dpto;
	}
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}
	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	@Override
	public String toString() {
		return "Empleado [dpto=" + dpto + ", fechaAlta=" + fechaAlta + ", dni=" + dni + ", nombre=" + nombre
				+ ", fechaNac=" + fechaNac + "]";
	}
	
	
	
	
	
}
