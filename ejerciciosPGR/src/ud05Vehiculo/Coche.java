package ud05Vehiculo;

public class Coche extends Vehiculo {
    /* ATRIBUTOS */
    private boolean descapotable;

    /* CONSTRUCTORES */
    public Coche() {
        super();
        this.descapotable = false;
    }

    public Coche(String matricula, String marca, String modelo, int aniosAntiguedad,
                 double precioAlquilerDia, boolean descapotable) {
        super(matricula, marca, modelo, aniosAntiguedad, precioAlquilerDia);
        this.descapotable = descapotable;
    }

    /* GETTERS Y SETTERS */
    public boolean isDescapotable() {
        return descapotable;
    }

    public void setDescapotable(boolean descapotable) {
        this.descapotable = descapotable;
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "Coche [matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo
                + ", color=" + color + ", aniosAntiguedad=" + aniosAntiguedad
                + ", precioAlquilerDia=" + precioAlquilerDia + ", descapotable=" + descapotable + "]";
    }

    /* MÉTODOS */
    @Override
    public void visualizar() {
        super.visualizar();
        if (this.descapotable) {
            System.out.println("Descapotable: Sí");
        } else {
            System.out.println("Descapotable: No");
        }
    }
}
