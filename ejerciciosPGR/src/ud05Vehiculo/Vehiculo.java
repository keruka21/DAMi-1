package ud05Vehiculo;

public class Vehiculo {
    /* ATRIBUTOS */
    protected String matricula;
    protected String marca;
    protected String modelo;
    protected final String color = "Negro";
    protected int aniosAntiguedad;
    protected double precioAlquilerDia;

    /* CONSTRUCTORES */
    public Vehiculo() {
        this.matricula = "";
        this.marca = "";
        this.modelo = "";
        this.aniosAntiguedad = 0;
        this.precioAlquilerDia = 0.0;
    }

    public Vehiculo(String matricula, String marca, String modelo, int aniosAntiguedad, double precioAlquilerDia) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.aniosAntiguedad = aniosAntiguedad;
        this.precioAlquilerDia = precioAlquilerDia;
    }

    /* GETTERS Y SETTERS */
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public int getAniosAntiguedad() {
        return aniosAntiguedad;
    }

    public void setAniosAntiguedad(int aniosAntiguedad) {
        this.aniosAntiguedad = aniosAntiguedad;
    }

    public double getPrecioAlquilerDia() {
        return precioAlquilerDia;
    }

    public void setPrecioAlquilerDia(double precioAlquilerDia) {
        this.precioAlquilerDia = precioAlquilerDia;
    }

    /* TO-STRING Y VISUALIZAR */
    @Override
    public String toString() {
        return "Matrícula: " + matricula
                + " | Marca: " + marca
                + " | Modelo: " + modelo
                + " | Color: " + color
                + " | Antigüedad: " + aniosAntiguedad + " años"
                + " | Precio/día: " + precioAlquilerDia + " €";
    }

    public void visualizar() {
        System.out.println(this.toString());
    }
}
