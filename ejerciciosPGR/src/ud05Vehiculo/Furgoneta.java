package ud05Vehiculo;

public class Furgoneta extends Vehiculo implements Comparable<Furgoneta> {
    /* ATRIBUTOS */
    private double alto;
    private double tara;
    //static furgonetas empiezan con 500 kg y se puede modificar para todas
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

    /* COMPARABLE (ordenación natural por tara de menor a mayor) */
    @Override
    public int compareTo(Furgoneta otra) {
        return Double.compare(this.tara, otra.tara);
    }

    public int compararPorTara(Furgoneta otra) {
        return Double.compare(this.tara, otra.tara);
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "Furgoneta [matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo
                + ", color=" + color + ", aniosAntiguedad=" + aniosAntiguedad
                + ", precioAlquilerDia=" + precioAlquilerDia + ", alto=" + alto
                + ", tara=" + tara + ", cargaMaxima=" + cargaMaxima + "]";
    }

    /* MÉTODOS */
    @Override
    public void visualizar() {
        super.visualizar();
        System.out.println("Alto (m): " + this.alto);
        System.out.println("Tara (kg): " + this.tara);
        System.out.println("Carga máxima (kg): " + cargaMaxima);
    }
}
