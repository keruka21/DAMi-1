package ud05Medieval;

public class Campesino extends Personaje {

    /* ATRIBUTOS */
    private String herramienta;
    private int cosechaRecolectada;

    /* CONSTRUCTORES */
    public Campesino() {
        super();
        this.herramienta = "";
        this.cosechaRecolectada = 0;
    }

    public Campesino(String nombre, int nivel, int puntosVida, String herramienta, int cosechaRecolectada) {
        super(nombre, nivel, puntosVida);
        this.herramienta = herramienta;
        this.cosechaRecolectada = cosechaRecolectada;
    }

    /* GETTERS Y SETTERS */
    public String getHerramienta() {
        return herramienta;
    }

    public void setHerramienta(String herramienta) {
        this.herramienta = herramienta;
    }

    public int getCosechaRecolectada() {
        return cosechaRecolectada;
    }

    public void setCosechaRecolectada(int cosechaRecolectada) {
        this.cosechaRecolectada = cosechaRecolectada;
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "Campesino [nombre=" + nombre + ", nivel=" + nivel + ", puntosVida=" + puntosVida
                + ", herramienta=" + herramienta + ", cosechaRecolectada=" + cosechaRecolectada + "]";
    }

    /* MÉTODOS */
    public void venderCosecha() {
        int monedas;

        monedas = 100 * this.cosechaRecolectada;
        System.out.println(this.nombre + " vende su cosecha y gana " + monedas + " monedas.");
        this.cosechaRecolectada = 0;
    }

    @Override
    public void play() {
        if (this.herramienta.equalsIgnoreCase("Azada")) {
            this.cosechaRecolectada = this.cosechaRecolectada + 5;
        } else if (this.herramienta.equalsIgnoreCase("Hoz")) {
            this.cosechaRecolectada = this.cosechaRecolectada + 3;
        } else {
            this.cosechaRecolectada = this.cosechaRecolectada + 1;
        }

        System.out.println(this.nombre + " trabaja la tierra con " + this.herramienta
                + ". Cosecha recolectada: " + this.cosechaRecolectada);
    }

    @Override
    public void presentarse() {
        super.presentarse();
        System.out.println("   -> Tipo: Campesino | Herramienta: " + this.herramienta
                + " | Cosecha: " + this.cosechaRecolectada);
    }
}
