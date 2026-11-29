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

    /* TO-STRING Y VISUALIZAR */
   @Override
    public String toString() {
        String textoDescapotable;

        if (descapotable) {
            textoDescapotable = "Sí";
        } else {
            textoDescapotable = "No";
        }

        return "[COCHE] " + super.toString() + " | Descapotable: " + textoDescapotable;
    }

    @Override
    public void visualizar() {
        System.out.println(this.toString());
    }
}
