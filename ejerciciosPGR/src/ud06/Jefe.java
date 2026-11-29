package ud06Personal;

import java.time.LocalDate;

public class Jefe extends Personal {

    /* ATRIBUTOS */
    private double plus;

    /* CONSTRUCTORES */
    public Jefe() {
        super();
        this.plus = 0.0;
    }

    public Jefe(int id, String nombre, String apellido, LocalDate fechaNacimiento,
                double sueldo, double plus) {
        super(id, nombre, apellido, fechaNacimiento, sueldo);
        this.plus = plus;
    }

    /* GETTERS Y SETTERS */
    public double getPlus() {
        return plus;
    }

    public void setPlus(double plus) {
        this.plus = plus;
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "[JEFE] ID: " + id
                + " | Nombre: " + nombre + " " + apellido
                + " | Fecha Nac.: " + fechaNacimiento
                + " | Sueldo base: " + sueldo + " €"
                + " | Plus: " + plus + " €"
                + " | Empresa: " + getNombreEmpresa();
    }

    /* MÉTODOS */
    @Override
    public void visualizar() {
        super.visualizar();
        System.out.println("Puesto: Jefe");
        System.out.println("Plus: " + this.plus + " €");
    }
}
