package ud06Personal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class GestionPersonal {

    /* MÉTODOS AUXILIARES */

    // Comprueba si ya existe alguien con ese id en la lista
    public static boolean existeId(ArrayList<Personal> listaPersonal, int id) {
        boolean encontrado;
        int i;

        encontrado = false;
        i = 0;
        while (i < listaPersonal.size() && !encontrado) {
            if (listaPersonal.get(i).getId() == id) {
                encontrado = true;
            }
            i++;
        }

        return encontrado;
    }

    // Lee una fecha en formato AAAA-MM-DD de forma segura
    public static LocalDate leerFecha(Scanner sc) {
        LocalDate fecha;
        boolean fechaValida;
        String textoFecha;

        fecha = null;
        fechaValida = false;
        while (!fechaValida) {
            System.out.print("Fecha de nacimiento (AAAA-MM-DD): ");
            textoFecha = sc.nextLine();
            try {
                fecha = LocalDate.parse(textoFecha);
                fechaValida = true;
            } catch (Exception e) {
                System.out.println("Formato no válido. Usa AAAA-MM-DD (ejemplo: 1995-04-20).");
            }
        }

        return fecha;
    }

    /* MÉTODOS DEL MENÚ */

    // Opción 1: añade un Empleado o un Jefe validando que no se repita el id
    public static void anadirPersonal(ArrayList<Personal> listaPersonal, Scanner sc) {
        int tipo;
        boolean tipoValido;
        int id;
        String nombre;
        String apellido;
        LocalDate fechaNacimiento;
        double sueldo;
        String departamento;
        double plus;

        tipo = 0;
        tipoValido = false;
        while (!tipoValido) {
            System.out.print("¿Qué deseas añadir? (1 = Empleado, 2 = Jefe): ");
            tipo = sc.nextInt();
            sc.nextLine();
            if (tipo == 1 || tipo == 2) {
                tipoValido = true;
            } else {
                System.out.println("Opción no válida. Introduce 1 o 2.");
            }
        }

        System.out.print("ID: ");
        id = sc.nextInt();
        sc.nextLine();

        if (existeId(listaPersonal, id)) {
            System.out.println("Error: ya existe una persona registrada con el ID " + id + ".");
        } else {
            System.out.print("Nombre: ");
            nombre = sc.nextLine();
            System.out.print("Apellido: ");
            apellido = sc.nextLine();
            fechaNacimiento = leerFecha(sc);

            System.out.print("Sueldo base: ");
            sueldo = sc.nextDouble();
            while (sueldo < 0) {
                System.out.print("Error: introduce un sueldo positivo: ");
                sueldo = sc.nextDouble();
            }
            sc.nextLine();

            if (tipo == 1) {
                System.out.print("Departamento: ");
                departamento = sc.nextLine();
                listaPersonal.add(new Empleado(id, nombre, apellido, fechaNacimiento, sueldo, departamento));
                System.out.println("Empleado añadido correctamente.");
            } else {
                System.out.print("Plus: ");
                plus = sc.nextDouble();
                while (plus < 0) {
                    System.out.print("Error: introduce un plus positivo: ");
                    plus = sc.nextDouble();
                }
                sc.nextLine();
                listaPersonal.add(new Jefe(id, nombre, apellido, fechaNacimiento, sueldo, plus));
                System.out.println("Jefe añadido correctamente.");
            }
        }
    }

    // Opción 2: modifica el departamento de un empleado dado su id
    public static void modificarDepartamentoEmpleado(ArrayList<Personal> listaPersonal, Scanner sc) {
        int idBuscar;
        boolean encontrado;
        boolean esJefe;
        String nuevoDepartamento;
        int i;
        Personal personaActual;
        Empleado empActual;

        System.out.print("Introduce el ID del empleado: ");
        idBuscar = sc.nextInt();
        sc.nextLine();

        encontrado = false;
        esJefe = false;
        i = 0;

        while (i < listaPersonal.size() && !encontrado && !esJefe) {
            personaActual = listaPersonal.get(i);
            if (personaActual.getId() == idBuscar) {
                if (personaActual.getClass() == Empleado.class) {
                    empActual = (Empleado) personaActual;
                    System.out.print("Nuevo departamento: ");
                    nuevoDepartamento = sc.nextLine();
                    empActual.setDepartamento(nuevoDepartamento);
                    System.out.println("Departamento actualizado correctamente.");
                    encontrado = true;
                } else {
                    System.out.println("El ID " + idBuscar + " pertenece a un Jefe, no a un Empleado.");
                    esJefe = true;
                }
            }
            i++;
        }

        if (!encontrado && !esJefe) {
            System.out.println("No se encontró ningún empleado con el ID " + idBuscar + ".");
        }
    }

    // Opción 3: muestra todos los empleados y jefes
    public static void mostrarTodos(ArrayList<Personal> listaPersonal) {
        int i;

        System.out.println("\n--- LISTADO DE PERSONAL ---");
        for (i = 0; i < listaPersonal.size(); i++) {
            listaPersonal.get(i).visualizar();
            System.out.println("---------------------------");
        }
    }

    // Opción 4: elimina un jefe dado su id
    public static void eliminarJefePorId(ArrayList<Personal> listaPersonal, Scanner sc) {
        int idBuscar;
        boolean eliminado;
        boolean esEmpleado;
        int i;
        Personal personaActual;

        System.out.print("Introduce el ID del jefe a eliminar: ");
        idBuscar = sc.nextInt();
        sc.nextLine();

        eliminado = false;
        esEmpleado = false;
        i = 0;

        while (i < listaPersonal.size() && !eliminado && !esEmpleado) {
            personaActual = listaPersonal.get(i);
            if (personaActual.getId() == idBuscar) {
                if (personaActual.getClass() == Jefe.class) {
                    listaPersonal.remove(i);
                    System.out.println("Jefe con ID " + idBuscar + " eliminado correctamente.");
                    eliminado = true;
                } else {
                    System.out.println("El ID " + idBuscar + " pertenece a un Empleado, no a un Jefe.");
                    esEmpleado = true;
                }
            }
            i++;
        }

        if (!eliminado && !esEmpleado) {
            System.out.println("No se encontró ningún jefe con el ID " + idBuscar + ".");
        }
    }

    // Opción 5: muestra los salarios (sueldo + plus para jefes)
    public static void mostrarSalarios(ArrayList<Personal> listaPersonal) {
        int i;
        Personal personaActual;
        Jefe jefeActual;
        double salarioFinal;

        System.out.println("\n--- SALARIOS DEL PERSONAL ---");
        for (i = 0; i < listaPersonal.size(); i++) {
            personaActual = listaPersonal.get(i);
            if (personaActual.getClass() == Jefe.class) {
                jefeActual = (Jefe) personaActual;
                salarioFinal = jefeActual.getSueldo() + jefeActual.getPlus();
                System.out.println("ID: " + jefeActual.getId()
                        + " | Jefe: " + jefeActual.getNombre() + " " + jefeActual.getApellido()
                        + " | Sueldo base: " + jefeActual.getSueldo() + " €"
                        + " | Plus: " + jefeActual.getPlus() + " €"
                        + " | Salario final: " + salarioFinal + " €");
            } else {
                salarioFinal = personaActual.getSueldo();
                System.out.println("ID: " + personaActual.getId()
                        + " | Empleado: " + personaActual.getNombre() + " " + personaActual.getApellido()
                        + " | Salario final: " + salarioFinal + " €");
            }
        }
    }

    // Opción 6: muestra el personal ordenado por nombre
    public static void mostrarOrdenadoPorNombre(ArrayList<Personal> listaPersonal) {
        ArrayList<Personal> copiaOrdenada;
        int i;

        if (listaPersonal.isEmpty()) {
            System.out.println("No hay personal registrado para ordenar.");
        } else {
            copiaOrdenada = new ArrayList<Personal>(listaPersonal);
            Collections.sort(copiaOrdenada, new Comparator<Personal>() {
                @Override
                public int compare(Personal p1, Personal p2) {
                    return p1.getNombre().compareToIgnoreCase(p2.getNombre());
                }
            });

            System.out.println("\n--- PERSONAL ORDENADO POR NOMBRE ---");
            for (i = 0; i < copiaOrdenada.size(); i++) {
                copiaOrdenada.get(i).visualizar();
                System.out.println("------------------------------------");
            }
        }
    }

    // Opción 7: muestra mensaje de salida
    public static void salir() {
        System.out.println("Saliendo del programa...");
    }

    /* MAIN */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Personal> listaPersonal = new ArrayList<Personal>();
        int opcion;
        
        do {
            System.out.println("\n=== MENÚ GESTIÓN DE PERSONAL ===");
            System.out.println("1. Añadir empleado o jefe");
            System.out.println("2. Modificar el departamento de un empleado dado su id");
            System.out.println("3. Mostrar todos los empleados y jefes");
            System.out.println("4. Eliminar un jefe dado su id");
            System.out.println("5. Mostrar los salarios");
            System.out.println("6. Mostrar el personal ordenado por nombre");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    anadirPersonal(listaPersonal, sc);
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    if (listaPersonal.isEmpty()) {
                        System.out.println("No hay personal registrado todavía. Primero añade algún empleado o jefe.");
                    } else {
                        if (opcion == 2) {
                            modificarDepartamentoEmpleado(listaPersonal, sc);
                        } else if (opcion == 3) {
                            mostrarTodos(listaPersonal);
                        } else if (opcion == 4) {
                            eliminarJefePorId(listaPersonal, sc);
                        } else if (opcion == 5) {
                            mostrarSalarios(listaPersonal);
                        }
                    }
                    break;
                case 6:
                    mostrarOrdenadoPorNombre(listaPersonal);
                    break;
                case 7:
                    salir();
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        } while (opcion != 7);

        sc.close();
    }
}
