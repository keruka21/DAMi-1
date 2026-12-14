package proyectoNutricion;

import java.time.LocalDate;
import java.util.ArrayList;

public class Cliente extends Persona{
	private String codigo;
	private double altura;
	private ArrayList<Medicion>aMediciones;
	
	//constructores
	
	public Cliente(String dni, String nombre, LocalDate fechaNacimiento, String codigo, double altura, ArrayList<Medicion>aMediciones) {
		super(dni, nombre, fechaNacimiento);
		this.codigo = codigo;
		this.altura = altura;
		this.aMediciones = aMediciones;
	}

	public Cliente() {
		super();
		this.codigo = "";
		this.altura = 0.0;
		this.aMediciones = new ArrayList<Medicion>();
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public ArrayList<Medicion> getaMediciones() {
		return aMediciones;
	}

	public void setaMediciones(ArrayList<Medicion> aMediciones) {
		this.aMediciones = aMediciones;
	}

	@Override
	public String toString() {
		return "Cliente [codigo=" + codigo + ", altura=" + altura + ", aMediciones=" + aMediciones + ", dni=" + dni
				+ ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento + "]";
	}
	
	
}
