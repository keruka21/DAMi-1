package maps;
public class Publicacion { 

 
	
	private String id;  //tu mam nastavene id ako atribut ale mam id aj ako key v mape 
	private String nombre;
	private Tipo tipo;
	
	public Publicacion(){
		this.id=""; 
		this.nombre="";
		this.tipo=Tipo.INFANTIL;
	}
	
	public Publicacion(String id,String nom,Tipo tip){
		this.id=id; 
		this.nombre=nom;
		this.tipo=tip;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Tipo getTipo() {
		return tipo;
	}

	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}

	@Override
	public String toString() {
		return "Publicacion [id=" + id + ", nombre=" + nombre + ", tipo=" + tipo + "]";
	}
	

}
