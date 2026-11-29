package ud05Vehiculo;

public class Furgoneta extends Vehiculo {
    /* ATRIBUTOS */
    private double alto;
    private double tara;
    private static double cargaMaxima = 500.0;

    /* CONSTRUCTORES */
    public Furgoneta() {
        super();
        this.alto = 0.0;
        this.tara = 0.0;
    }

    public Furgoneta(String matricula, String marca, String modelo, int aniosAntiguedad,
                     double precioAlquilerDia, double alto, double tara) {
        super(matricula, marca, modelo, aniosAntiguedad, precioAlquilerDia);
        this.alto = alto;
        this.tara = tara;
    }

    /* GETTERS Y SETTERS */
    public double getAlto() {
        return alto;
    }

    public void setAlto(double alto) {
        this.alto = alto;
    }

    public double getTara() {
        return tara;
    }

    public void setTara(double tara) {
        this.tara = tara;
    }

    public static double getCargaMaxima() {
        return cargaMaxima;
    }

    public static void setCargaMaxima(double nuevaCarga) {
        cargaMaxima = nuevaCarga;
    }

    /* TO-STRING Y VISUALIZAR */
    @Override
    public String toString() {
        return "[FURGONETA] " + super.toString()
                + " | Alto: " + alto + " m"
                + " | Tara: " + tara + " kg"
                + " | Carga máx.: " + cargaMaxima + " kg";
    }

    @Override
    public void visualizar() {
        System.out.println(this.toString());
    }
}
