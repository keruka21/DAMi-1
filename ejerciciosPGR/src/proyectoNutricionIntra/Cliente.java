package proyectoNutricionIntra;

import java.time.LocalDate;
import java.util.ArrayList;

public class Cliente extends Persona{
	private String cod;
	private double altura;
	private ArrayList<Medicion> aMedicion;
	
	public Cliente(String dni, String nombre, LocalDate fechaNac, String cod, double altura,
			ArrayList<Medicion> aMedicion) {
		super(dni, nombre, fechaNac);
		this.cod = cod;
		this.altura = altura;
		this.aMedicion = aMedicion;
	}

	public String getCod() {
		return cod;
	}

	public void setCod(String cod) {
		this.cod = cod;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public ArrayList<Medicion> getaMedicion() {
		return aMedicion;
	}

	public void setaMedicion(ArrayList<Medicion> aMedicion) {
		this.aMedicion = aMedicion;
	}

	@Override
	public String toString() {
		return "Cliente [cod=" + cod + ", altura=" + altura + ", aMedicion=" + aMedicion + ", dni=" + dni + ", nombre="
				+ nombre + ", fechaNac=" + fechaNac + "]";
	}

	
	
	

}
