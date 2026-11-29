package ud05Medieval;

public class Soldado extends Personaje {

    /* ATRIBUTOS */
    private String arma;
    private int armadura;

    /* CONSTRUCTORES */
    public Soldado() {
        super();
        this.arma = "";
        this.armadura = 0;
    }

    public Soldado(String nombre, int nivel, int puntosVida, String arma, int armadura) {
        super(nombre, nivel, puntosVida);
        this.arma = arma;
        this.armadura = armadura;
    }

    /* GETTERS Y SETTERS */
    public String getArma() {
        return arma;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }

    public int getArmadura() {
        return armadura;
    }

    public void setArmadura(int armadura) {
        this.armadura = armadura;
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "Soldado [nombre=" + nombre + ", nivel=" + nivel + ", puntosVida=" + puntosVida
                + ", arma=" + arma + ", armadura=" + armadura + "]";
    }

    /* MÉTODOS */
    @Override
    public void play() {
        int danio;

        danio = 4;
        if (this.arma.equalsIgnoreCase("Espada larga")) {
            danio = 6;
        } else if (this.arma.equalsIgnoreCase("Lanza")) {
            danio = 5;
        }

        System.out.println(this.nombre + " ataca con " + this.arma + " e inflige " + danio + " de daño.");
    }

    @Override
    public int recibirDanio(int cantidad) {
        int danioReducido;

        danioReducido = cantidad - this.armadura;
        if (danioReducido < 0) {
            danioReducido = 0;
        }

        this.puntosVida = this.puntosVida - danioReducido;
        if (this.puntosVida < 0) {
            this.puntosVida = 0;
        }

        System.out.println(this.nombre + " bloquea " + this.armadura + " con su armadura y recibe "
                + danioReducido + " de daño. Vida restante: " + this.puntosVida);
        return this.puntosVida;
    }

    @Override
    public void presentarse() {
        super.presentarse();
        System.out.println("   -> Tipo: Soldado | Arma: " + this.arma + " | Armadura: " + this.armadura);
    }
}
