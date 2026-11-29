package ud05Medieval;

public class Personaje {

    /* ATRIBUTOS */
    protected String nombre;
    protected int nivel;
    protected int puntosVida;

    /* CONSTRUCTORES */
    public Personaje() {
        this.nombre = "";
        this.nivel = 0;
        this.puntosVida = 0;
    }

    public Personaje(String nombre, int nivel, int puntosVida) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosVida = puntosVida;
    }

    /* GETTERS Y SETTERS */
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getPuntosVida() {
        return puntosVida;
    }

    public void setPuntosVida(int puntosVida) {
        this.puntosVida = puntosVida;
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "Personaje [nombre=" + nombre + ", nivel=" + nivel + ", puntosVida=" + puntosVida + "]";
    }

    /* MÉTODOS */
    public void presentarse() {
        System.out.println("Me llamo: " + this.nombre + " | Nivel: " + this.nivel + " | Vida: " + this.puntosVida);
    }

    public void play() {
        System.out.println(this.nombre + " realiza su actividad en el reino.");
    }

    public int recibirDanio(int cantidad) {
        if (cantidad > 0) {
            this.puntosVida = this.puntosVida - cantidad;
            if (this.puntosVida < 0) {
                this.puntosVida = 0;
            }
        }
        System.out.println(this.nombre + " recibe " + cantidad + " de daño. Vida restante: " + this.puntosVida);
        return this.puntosVida;
    }
}
