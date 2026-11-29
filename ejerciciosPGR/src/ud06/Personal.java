package ud06Personal;

import java.time.LocalDate;

public class Personal {

    /* ATRIBUTOS */
    protected int id;
    protected String nombre;
    protected String apellido;
    protected LocalDate fechaNacimiento;
    protected double sueldo;
    private static final String NOMBRE_EMPRESA = "Suspenso S.L.";

    /* CONSTRUCTORES */
    public Personal() {
        this.id = 0;
        this.nombre = "";
        this.apellido = "";
        this.fechaNacimiento = LocalDate.now();
        this.sueldo = 0.0;
    }

    public Personal(int id, String nombre, String apellido, LocalDate fechaNacimiento, double sueldo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.sueldo = sueldo;
    }

    /* GETTERS Y SETTERS */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public static String getNombreEmpresa() {
        return NOMBRE_EMPRESA;
    }

    /* TO-STRING */
    @Override
    public String toString() {
        return "ID: " + id
                + " | Nombre: " + nombre + " " + apellido
                + " | Fecha Nac.: " + fechaNacimiento
                + " | Sueldo base: " + sueldo + " €"
                + " | Empresa: " + NOMBRE_EMPRESA;
    }

    /* MÉTODOS */
    public void visualizar() {
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre + " " + this.apellido);
        System.out.println("Fecha de nacimiento: " + this.fechaNacimiento);
        System.out.println("Sueldo base: " + this.sueldo + " €");
        System.out.println("Empresa: " + NOMBRE_EMPRESA);
    }
}
