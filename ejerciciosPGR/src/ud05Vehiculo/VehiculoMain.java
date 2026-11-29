package ud05Vehiculo;

import java.util.Scanner;

public class GestionAlquilerVehiculos {

    /* MÉTODOS AUXILIARES */

    // Comprueba si ya existe un vehículo con esa matrícula en el array
    public static boolean existeMatricula(Vehiculo[] aVehiculos, String matricula) {
        boolean encontrada;
        int i;

        encontrada = false;
        i = 0;
        while (i < aVehiculos.length && !encontrada) {
            if (aVehiculos[i] != null && aVehiculos[i].getMatricula().equalsIgnoreCase(matricula)) {
                encontrada = true;
            }
            i++;
        }

        return encontrada;
    }

    // Busca la primera posición libre (null) en el array; devuelve -1 si está lleno
    public static int buscarHueco(Vehiculo[] aVehiculos) {
        int pos;
        boolean encontrado;
        int i;

        pos = -1;
        encontrado = false;
        i = 0;
        while (i < aVehiculos.length && !encontrado) {
            if (aVehiculos[i] == null) {
                pos = i;
                encontrado = true;
            }
            i++;
        }

        return pos;
    }

    /* MÉTODOS DEL MENÚ */

    // Opción 1: pide tipo (coche o furgoneta), valida matrícula única y guarda en aVehiculos
    public static void anadirVehiculo(Vehiculo[] aVehiculos, Scanner sc) {
        int tipo;
        boolean tipoValido;
        int hueco;
        String matricula;
        String marca;
        String modelo;
        int antiguedad;
        double precio;
        boolean descapotable;
        double alto;
        double tara;

        hueco = buscarHueco(aVehiculos);
        if (hueco == -1) {
            System.out.println("No hay espacio disponible en el array de vehículos.");
        } else {
            tipo = 0;
            tipoValido = true;
            while (tipoValido) {
                System.out.print("¿Qué deseas introducir? (1 = Coche, 2 = Furgoneta): ");
                tipo = sc.nextInt();
                sc.nextLine();
                if (tipo == 1 || tipo == 2) {
                    tipoValido = true;
                } else {
                    System.out.println("Opción no válida. Introduce 1 o 2.");
                    tipoValido = false;
                }
            }

            System.out.print("Matrícula: ");
            matricula = sc.nextLine();

            if (existeMatricula(aVehiculos, matricula)) {
                System.out.println("Error: ya existe un vehículo con la matrícula " + matricula + ".");
            } else {
                System.out.print("Marca: ");
                marca = sc.nextLine();
                System.out.print("Modelo: ");
                modelo = sc.nextLine();

                System.out.print("Años de antigüedad: ");
                antiguedad = sc.nextInt();
                while (antiguedad < 0) {
                    System.out.print("Error: introduce un número positivo: ");
                    antiguedad = sc.nextInt();
                }

                System.out.print("Precio de alquiler por día: ");
                precio = sc.nextDouble();
                while (precio < 0) {
                    System.out.print("Error: introduce un número positivo: ");
                    precio = sc.nextDouble();
                }
                sc.nextLine();

                if (tipo == 1) {
                    System.out.print("¿Es descapotable? (true/false): ");
                    descapotable = sc.nextBoolean();
                    sc.nextLine();
                    aVehiculos[hueco] = new Coche(matricula, marca, modelo, antiguedad, precio, descapotable);
                    System.out.println("Coche añadido correctamente.");
                } else {
                    System.out.print("Alto (en metros): ");
                    alto = sc.nextDouble();
                    while (alto < 0) {
                        System.out.print("Error: introduce un número positivo: ");
                        alto = sc.nextDouble();
                    }

                    System.out.print("Tara (en kg): ");
                    tara = sc.nextDouble();
                    while (tara < 0) {
                        System.out.print("Error: introduce un número positivo: ");
                        tara = sc.nextDouble();
                    }
                    sc.nextLine();

                    aVehiculos[hueco] = new Furgoneta(matricula, marca, modelo, antiguedad, precio, alto, tara);
                    System.out.println("Furgoneta añadida correctamente (Carga inicial: "
                            + Furgoneta.getCargaMaxima() + " kg).");
                }
            }
        }
    }

    // Opción 2: lista los coches que sean descapotables
    public static void listarDescapotables(Vehiculo[] aVehiculos) {
        boolean hayDescapotables;
        Coche cocheActual;
        int i;

        hayDescapotables = false;
        for (i = 0; i < aVehiculos.length; i++) {
            if (aVehiculos[i] != null && aVehiculos[i].getClass() == Coche.class) {
                cocheActual = (Coche) aVehiculos[i];
                if (cocheActual.isDescapotable()) {
                    System.out.println(cocheActual);
                    hayDescapotables = true;
                }
            }
        }
        if (!hayDescapotables) {
            System.out.println("No hay coches descapotables registrados.");
        }
    }

    // Opción 3: pide una tara y lista las furgonetas con tara menor a la indicada
    public static void listarFurgonetasTara(Vehiculo[] aVehiculos, Scanner sc) {
        double taraLimite;
        boolean encontrada;
        Furgoneta furgonetaActual;
        int i;

        System.out.print("Introduce la tara límite (kg): ");
        taraLimite = sc.nextDouble();
        sc.nextLine();

        encontrada = false;
        for (i = 0; i < aVehiculos.length; i++) {
            if (aVehiculos[i] != null && aVehiculos[i].getClass() == Furgoneta.class) {
                furgonetaActual = (Furgoneta) aVehiculos[i];
                if (furgonetaActual.getTara() < taraLimite) {
                    System.out.println(furgonetaActual);
                    encontrada = true;
                }
            }
        }
        if (!encontrada) {
            System.out.println("No hay furgonetas con una tara menor a " + taraLimite + " kg.");
        }
    }

    // Opción 4: pide una nueva carga y la modifica para todas las furgonetas
    public static void cambiarCargaFurgonetas(Scanner sc) {
        double nuevaCarga;

        System.out.print("Introduce la nueva carga máxima (kg) para todas las furgonetas: ");
        nuevaCarga = sc.nextDouble();
        while (nuevaCarga < 0) {
            System.out.print("Error: introduce un número positivo: ");
            nuevaCarga = sc.nextDouble();
        }
        sc.nextLine();

        Furgoneta.setCargaMaxima(nuevaCarga);
        System.out.println("Carga máxima actualizada a " + nuevaCarga + " kg para todas las furgonetas.");
    }

    // Opción 5: muestra los datos de la furgoneta más antigua y la más nueva
    public static void mostrarFurgonetasExtremas(Vehiculo[] aVehiculos) {
        Furgoneta masAntigua;
        Furgoneta masNueva;
        Furgoneta furgonetaActual;
        int i;

        masAntigua = null;
        masNueva = null;

        for (i = 0; i < aVehiculos.length; i++) {
            if (aVehiculos[i] != null && aVehiculos[i].getClass() == Furgoneta.class) {
                furgonetaActual = (Furgoneta) aVehiculos[i];
                if (masAntigua == null || furgonetaActual.getAniosAntiguedad() > masAntigua.getAniosAntiguedad()) {
                    masAntigua = furgonetaActual;
                }
                if (masNueva == null || furgonetaActual.getAniosAntiguedad() < masNueva.getAniosAntiguedad()) {
                    masNueva = furgonetaActual;
                }
            }
        }

        if (masAntigua == null) {
            System.out.println("No hay furgonetas registradas.");
        } else {
            System.out.println("Furgoneta más antigua:\n  " + masAntigua);
            System.out.println("Furgoneta más nueva:\n  " + masNueva);
        }
    }

    // Opción 6: muestra la antigüedad media de coches, furgonetas y de todos los vehículos
    public static void mostrarMediasAntiguedad(Vehiculo[] aVehiculos) {
        int sumaCoches;
        int numCoches;
        int sumaFurgonetas;
        int numFurgonetas;
        int sumaTodos;
        int numTodos;
        int i;

        sumaCoches = 0;
        numCoches = 0;
        sumaFurgonetas = 0;
        numFurgonetas = 0;
        sumaTodos = 0;
        numTodos = 0;

        for (i = 0; i < aVehiculos.length; i++) {
            if (aVehiculos[i] != null) {
                sumaTodos += aVehiculos[i].getAniosAntiguedad();
                numTodos++;

                if (aVehiculos[i].getClass() == Coche.class) {
                    sumaCoches += aVehiculos[i].getAniosAntiguedad();
                    numCoches++;
                } else if (aVehiculos[i].getClass() == Furgoneta.class) {
                    sumaFurgonetas += aVehiculos[i].getAniosAntiguedad();
                    numFurgonetas++;
                }
            }
        }

        if (numCoches > 0) {
            System.out.printf("Antigüedad media de coches: %.2f años%n", (double) sumaCoches / numCoches);
        } else {
            System.out.println("No hay coches para calcular su antigüedad media.");
        }

        if (numFurgonetas > 0) {
            System.out.printf("Antigüedad media de furgonetas: %.2f años%n", (double) sumaFurgonetas / numFurgonetas);
        } else {
            System.out.println("No hay furgonetas para calcular su antigüedad media.");
        }

        if (numTodos > 0) {
            System.out.printf("Antigüedad media de todos los vehículos: %.2f años%n", (double) sumaTodos / numTodos);
        } else {
            System.out.println("No hay vehículos registrados.");
        }
    }

    // Opción 7: ordena las furgonetas por tara y las muestra
    public static void ordenarFurgonetasTara(Vehiculo[] aVehiculos) {
        int totalFurgonetas;
        Furgoneta[] furgonetas;
        Furgoneta aux;
        int idx;
        int i;
        int a;
        int b;

        totalFurgonetas = 0;
        for (i = 0; i < aVehiculos.length; i++) {
            if (aVehiculos[i] != null && aVehiculos[i].getClass() == Furgoneta.class) {
                totalFurgonetas++;
            }
        }

        if (totalFurgonetas == 0) {
            System.out.println("No hay furgonetas registradas.");
        } else {
            furgonetas = new Furgoneta[totalFurgonetas];
            idx = 0;
            for (i = 0; i < aVehiculos.length; i++) {
                if (aVehiculos[i] != null && aVehiculos[i].getClass() == Furgoneta.class) {
                    furgonetas[idx] = (Furgoneta) aVehiculos[i];
                    idx++;
                }
            }

            for (a = 0; a < furgonetas.length - 1; a++) {
                for (b = 0; b < furgonetas.length - 1 - a; b++) {
                    if (furgonetas[b].getTara() > furgonetas[b + 1].getTara()) {
                        aux = furgonetas[b];
                        furgonetas[b] = furgonetas[b + 1];
                        furgonetas[b + 1] = aux;
                    }
                }
            }

            for (i = 0; i < furgonetas.length; i++) {
                System.out.println(furgonetas[i]);
            }
        }
    }

    // Opción 8: lista todos los vehículos ordenados por matrícula
    public static void listarPorMatricula(Vehiculo[] aVehiculos) {
        int totalTodos;
        Vehiculo[] activos;
        Vehiculo aux;
        int idx;
        int i;
        int a;
        int b;

        totalTodos = 0;
        for (i = 0; i < aVehiculos.length; i++) {
            if (aVehiculos[i] != null) {
                totalTodos++;
            }
        }

        if (totalTodos == 0) {
            System.out.println("No hay vehículos registrados.");
        } else {
            activos = new Vehiculo[totalTodos];
            idx = 0;
            for (i = 0; i < aVehiculos.length; i++) {
                if (aVehiculos[i] != null) {
                    activos[idx] = aVehiculos[i];
                    idx++;
                }
            }

            for (a = 0; a < activos.length - 1; a++) {
                for (b = 0; b < activos.length - 1 - a; b++) {
                    if (activos[b].getMatricula().compareToIgnoreCase(activos[b + 1].getMatricula()) > 0) {
                        aux = activos[b];
                        activos[b] = activos[b + 1];
                        activos[b + 1] = aux;
                    }
                }
            }

            for (i = 0; i < activos.length; i++) {
                System.out.println(activos[i]);
            }
        }
    }

    // Opción 9: pide una matrícula y borra el vehículo correspondiente
    public static void borrarVehiculo(Vehiculo[] aVehiculos, Scanner sc) {
        String matriculaBuscar;
        boolean eliminado;
        int i;

        System.out.print("Introduce la matrícula del vehículo a eliminar: ");
        matriculaBuscar = sc.nextLine();

        eliminado = false;
        i = 0;
        while (i < aVehiculos.length && !eliminado) {
            if (aVehiculos[i] != null && aVehiculos[i].getMatricula().equalsIgnoreCase(matriculaBuscar)) {
                aVehiculos[i] = null;
                eliminado = true;
            }
            i++;
        }

        if (eliminado) {
            System.out.println("Vehículo con matrícula " + matriculaBuscar + " eliminado.");
        } else {
            System.out.println("No se encontró ningún vehículo con la matrícula " + matriculaBuscar + ".");
        }
    }

    // Opción 10: muestra mensaje de salida
    public static void salir() {
        System.out.println("Saliendo del programa...");
    }

    /* MAIN */

    public static void main(String[] args) {
        Scanner sc;
        Vehiculo[] aVehiculos;
        int opcion;

        sc = new Scanner(System.in);
        aVehiculos = new Vehiculo[10];

        do {
            System.out.println("\n=== MENÚ AGENCIA DE ALQUILER ===");
            System.out.println("1. Introducir un nuevo vehículo");
            System.out.println("2. Listar los datos de los coches que sean descapotables");
            System.out.println("3. Pedir una tara y listar furgonetas con tara menor");
            System.out.println("4. Pedir una nueva carga y modificarla para todas las furgonetas");
            System.out.println("5. Mostrar los datos de la furgoneta más antigua y más nueva");
            System.out.println("6. Mostrar la antigüedad media de coches, furgonetas y vehículos");
            System.out.println("7. Ordenar el listado de furgonetas por tara y mostrarlo");
            System.out.println("8. Listar todos los vehículos ordenados por matrícula");
            System.out.println("9. Introducir una matrícula y borrar dicho vehículo");
            System.out.println("10. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    anadirVehiculo(aVehiculos, sc);
                    break;
                case 2:
                    listarDescapotables(aVehiculos);
                    break;
                case 3:
                    listarFurgonetasTara(aVehiculos, sc);
                    break;
                case 4:
                    cambiarCargaFurgonetas(sc);
                    break;
                case 5:
                    mostrarFurgonetasExtremas(aVehiculos);
                    break;
                case 6:
                    mostrarMediasAntiguedad(aVehiculos);
                    break;
                case 7:
                    ordenarFurgonetasTara(aVehiculos);
                    break;
                case 8:
                    listarPorMatricula(aVehiculos);
                    break;
                case 9:
                    borrarVehiculo(aVehiculos, sc);
                    break;
                case 10:
                    salir();
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        } while (opcion != 10);

        sc.close();
    }
}
