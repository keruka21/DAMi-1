package ud06;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Menú repetitivo que gestiona una única lista:
1- Añadir empleado o jefe. El id no se debe repetir
2- Modificar el departamento de un empleado dado su id
3- Mostrar todos los empleados y jefes
4- Eliminar un jefe dado su id
5- Mostrar los salarios. Para mostrar el salario final de los jefes se tendrá que sumar al sueldo el plus.
6- Mostrar el personal ordenado por nombre.
7- Salir

** No deberá entrar en las opciones del 2 al 5 si previamente no hay personal.
*/

public class EmpleadosMain {
	/* MÉTODOS AUXILIARES */

    //busca la posición de una persona por su id usando bandera booleana
    public static int buscarPorId(List<Personal> lista, int idBuscado) {
        int i;
        int posicion;
        boolean encontrado;

        i = 0;
        posicion = -1;
        encontrado = false;

        while (i < lista.size() && !encontrado) {
            if (lista.get(i).getId() == idBuscado) {
                posicion = i;
                encontrado = true;
            }
            i++;
        }

        return posicion;
    }

    //1 - pide datos, evita id repetido e instancía Empleado o Jefe
    public static void anadirPersonal(List<Personal> lista, Scanner sc) {
        int tipo;
        int id;
        String nombre;
        String apellido;
        String fechaTexto;
        LocalDate fechaNacimiento;
        double sueldo;
        String departamento;
        double plus;

        System.out.print("¿Qué quieres añadir? (1 = Empleado, 2 = Jefe): ");
        tipo = sc.nextInt();
        sc.nextLine();

        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo no válido.");
        } else {
            System.out.print("Introduce el ID: ");
            id = sc.nextInt();
            sc.nextLine();

            if (buscarPorId(lista, id) != -1) {
                System.out.println("Error: ya existe una persona con el ID " + id);
            } else {
                System.out.print("Nombre: ");
                nombre = sc.nextLine();
                System.out.print("Apellido: ");
                apellido = sc.nextLine();
                System.out.print("Fecha de nacimiento (AAAA-MM-DD): ");
                fechaTexto = sc.nextLine();
                fechaNacimiento = LocalDate.parse(fechaTexto);
                System.out.print("Sueldo base: ");
                sueldo = sc.nextDouble();
                sc.nextLine();

                if (tipo == 1) {
                    System.out.print("Departamento: ");
                    departamento = sc.nextLine();
                    lista.add(new Empleado(id, nombre, apellido, fechaNacimiento, sueldo, departamento));
                    System.out.println("Empleado añadido correctamente.");
                } else {
                    System.out.print("Plus: ");
                    plus = sc.nextDouble();
                    sc.nextLine();
                    lista.add(new Jefe(id, nombre, apellido, fechaNacimiento, sueldo, plus));
                    System.out.println("Jefe añadido correctamente.");
                }
            }
        }
    }

    //2 - comprueba que exista el id y que el objeto sea instancia de Empleado
    public static void modificarDepartamentoEmpleado(List<Personal> lista, Scanner sc) {
        int idBuscado;
        int pos;
        String nuevoDepartamento;
        Empleado emp;

        System.out.print("Introduce el ID del empleado: ");
        idBuscado = sc.nextInt();
        sc.nextLine();

        pos = buscarPorId(lista, idBuscado);

        if (pos == -1) {
            System.out.println("No se ha encontrado ninguna persona con ese ID.");
        } else if (!(lista.get(pos) instanceof Empleado)) {
            System.out.println("El ID indicado no corresponde a un empleado.");
        } else {
            System.out.print("Nuevo departamento: ");
            nuevoDepartamento = sc.nextLine();
            emp = (Empleado) lista.get(pos);
            emp.setDepartamento(nuevoDepartamento);
            System.out.println("Departamento actualizado correctamente.");
        }
    }

    //3 - recorre la lista y llama al método visualizar() de cada objeto
    public static void mostrarTodoPersonal(List<Personal> lista) {
        int i;

        for (i = 0; i < lista.size(); i++) {
            System.out.println("--- Registro " + (i + 1) + " ---");
            lista.get(i).visualizar();
        }
    }

    //4 - elimina un Jefe por id usando remove(pos) (no deja huecos en ArrayList)
    public static void eliminarJefePorId(List<Personal> lista, Scanner sc) {
        int idBuscado;
        int pos;

        System.out.print("Introduce el ID del jefe a eliminar: ");
        idBuscado = sc.nextInt();
        sc.nextLine();

        pos = buscarPorId(lista, idBuscado);

        if (pos == -1) {
            System.out.println("No existe ninguna persona con ese ID.");
        } else if (!(lista.get(pos) instanceof Jefe)) {
            System.out.println("El ID indicado no corresponde a un jefe.");
        } else {
            lista.remove(pos);
            System.out.println("Jefe eliminado correctamente.");
        }
    }

    //5 - muestra el sueldo final sumando el plus si es Jefe
    public static void mostrarSalarios(List<Personal> lista) {
        int i;
        double salarioFinal;
        Personal persona;
        Jefe jefe;

        for (i = 0; i < lista.size(); i++) {
            persona = lista.get(i);
            salarioFinal = persona.getSueldo();

            if (persona instanceof Jefe) {
                jefe = (Jefe) persona;
                salarioFinal = salarioFinal + jefe.getPlus();
            }

            System.out.println(persona.getNombre() + " " + persona.getApellido()
                    + " (ID: " + persona.getId() + ") -> Salario final: " + salarioFinal);
        }
    }

    //6 - ordena una copia de la lista por nombre (método burbuja) y la muestra
    public static void mostrarOrdenadoPorNombre(List<Personal> lista) {
        List<Personal> copia;
        int i;
        int j;
        Personal aux;

        copia = new ArrayList<Personal>(lista);

        for (i = 0; i < copia.size() - 1; i++) {
            for (j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).getNombre().compareToIgnoreCase(copia.get(j + 1).getNombre()) > 0) {
                    aux = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, aux);
                }
            }
        }

        for (i = 0; i < copia.size(); i++) {
            copia.get(i).visualizar();
        }
    }

    public static void main(String[] args) {
        /* VARIABLES */
        int opcion;
        Scanner sc = new Scanner(System.in);
        //lista tipada con List<Personal> e ArrayList<Personal> para guardar empleados y jefes
        List<Personal> aPersonal = new ArrayList<Personal>();

        do {
            System.out.println("\n----- MENÚ DE GESTIÓN DE EMPLEADOS -----");
            System.out.println("1 - Añadir empleado o jefe.");
            System.out.println("2 - Modificar el departamento de un empleado.");
            System.out.println("3 - Mostrar todos los empleados y jefes.");
            System.out.println("4 - Eliminar un jefe.");
            System.out.println("5 - Mostrar los salarios.");
            System.out.println("6 - Mostrar el personal ordenado por nombre.");
            System.out.println("7 - Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    anadirPersonal(aPersonal, sc);
                    break;
                case 2:
                    if (aPersonal.isEmpty()) {
                        System.out.println("No hay personal registrado todavía.");
                    } else {
                        modificarDepartamentoEmpleado(aPersonal, sc);
                    }
                    break;
                case 3:
                    if (aPersonal.isEmpty()) {
                        System.out.println("No hay personal registrado todavía.");
                    } else {
                        mostrarTodoPersonal(aPersonal);
                    }
                    break;
                case 4:
                    if (aPersonal.isEmpty()) {
                        System.out.println("No hay personal registrado todavía.");
                    } else {
                        eliminarJefePorId(aPersonal, sc);
                    }
                    break;
                case 5:
                    if (aPersonal.isEmpty()) {
                        System.out.println("No hay personal registrado todavía.");
                    } else {
                        mostrarSalarios(aPersonal);
                    }
                    break;
                case 6:
                    if (aPersonal.isEmpty()) {
                        System.out.println("No hay personal registrado todavía.");
                    } else {
                        mostrarOrdenadoPorNombre(aPersonal);
                    }
                    break;
                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Introduce un número del 1 al 7");
                    break;
            }
        } while (opcion != 7);

        sc.close();
    }
}
