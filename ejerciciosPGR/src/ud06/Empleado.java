package ud06Personal;

import java.time.LocalDate;

public class Empleado extends Personal {

    /* ATRIBUTOS */
    private String departamento;

    /* CONSTRUCTORES */
    public Empleado() {
        super();
        this.departamento = "";
    }

    public Empleado(int id, String nombre, String apellido, LocalDate fechaNacimiento,
                    double sueldo, String departamento) {
        super(id, nombre, apellido, fechaNacimiento, sueldo);
        this.departamento = departamento;
    }

    /* GETTERS Y SETTERS */
    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "[EMPLEADO] ID: " + id
                + " | Nombre: " + nombre + " " + apellido
                + " | Fecha Nac.: " + fechaNacimiento
                + " | Sueldo base: " + sueldo + " €"
                + " | Departamento: " + departamento
                + " | Empresa: " + getNombreEmpresa();
    }

    /* MÉTODOS */
    @Override
    public void visualizar() {
        super.visualizar();
        System.out.println("Puesto: Empleado");
        System.out.println("Departamento: " + this.departamento);
    }
}
