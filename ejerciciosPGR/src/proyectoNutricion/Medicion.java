package proyectoNutricion;
import java.time.LocalDate;

public class Medicion extends Cliente{
	private double peso;
	private LocalDate fechaMedicion;
	
	//constructores
	
	public Medicion(double peso, LocalDate fechaMedicion) {
		this.peso = peso;
		this.fechaMedicion = fechaMedicion;
	}
	
	public Medicion() {
		super();
		this.peso = 0.0;
		this.fechaMedicion = LocalDate.now();
	}
	
 //get &set
	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public LocalDate getFechaMedicion() {
		return fechaMedicion;
	}

	public void setFechaMedicion(LocalDate fechaMedicion) {
		this.fechaMedicion = fechaMedicion;
	}
	
//to-string

	@Override
	public String toString() {
		return "Medicion [peso=" + peso + ", fechaMedicion=" + fechaMedicion + ", dni=" + dni + ", nombre=" + nombre
				+ ", fechaNacimiento=" + fechaNacimiento + "]";
	}

	
	
}
