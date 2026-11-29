package ud05Medieval;

public class Mago extends Personaje {

    public enum TipoAtaque {
        FUEGO, HIELO
    }

    /* ATRIBUTOS */
    private int hechizos;
    private TipoAtaque ataque;

    /* CONSTRUCTORES */
    public Mago() {
        super();
        this.hechizos = 0;
        this.ataque = TipoAtaque.FUEGO;
    }

    public Mago(String nombre, int nivel, int puntosVida, int hechizos, TipoAtaque ataque) {
        super(nombre, nivel, puntosVida);
        this.hechizos = hechizos;
        this.ataque = ataque;
    }

    /* GETTERS Y SETTERS */
    public int getHechizos() {
        return hechizos;
    }

    public void setHechizos(int hechizos) {
        this.hechizos = hechizos;
    }

    public TipoAtaque getAtaque() {
        return ataque;
    }

    public void setAtaque(TipoAtaque ataque) {
        this.ataque = ataque;
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "Mago [nombre=" + nombre + ", nivel=" + nivel + ", puntosVida=" + puntosVida
                + ", hechizos=" + hechizos + ", ataque=" + ataque + "]";
    }

    /* MÉTODOS */
    public void meditar(int cantidad) {
        if (cantidad > 0) {
            this.hechizos = this.hechizos + cantidad;
            System.out.println(this.nombre + " medita y recupera " + cantidad + " hechizos. Total hechizos: " + this.hechizos);
        }
    }

    @Override
    public void play() {
        if (this.hechizos >= 10) {
            this.hechizos = this.hechizos - 1;
            System.out.println(this.nombre + " lanza un hechizo de " + this.ataque + ". Hechizos restantes: " + this.hechizos);
        } else {
            System.out.println(this.nombre + " se ha quedado sin suficientes hechizos (tiene " + this.hechizos + ") y debe meditar para recuperarlos.");
        }
    }

    @Override
    public void presentarse() {
        super.presentarse();
        System.out.println("   -> Tipo: Mago | Hechizos: " + this.hechizos + " | Ataque: " + this.ataque);
    }
}
