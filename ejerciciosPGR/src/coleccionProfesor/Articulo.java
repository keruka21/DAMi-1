package coleccionProfesor;

import java.time.LocalDate;

public class Articulo extends Publicacion {
	private Medio medio;

	public Articulo(LocalDate fecha, String titulo, String medio) {
		super(fecha, titulo);
		if(medio.equalsIgnoreCase("digital")){
			this.medio = Medio.DIGITAL;
		}else {
			this.medio = Medio.PAPEL;
		}
	}

	public Medio getMedio() {
		return medio;
	}

	public void setMedio(Medio medio) {
		this.medio = medio;
	}

	@Override
	public String toString() {
		return "Articulo [medio=" + medio + ", fecha=" + fecha + ", titulo=" + titulo + "]";
	}

}
