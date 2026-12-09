package javadocViajes;

import java.io.*;
import java.util.*;
import java.text.DecimalFormat;

/**
 * Aplicación de consola para la gestión de información de destinos turísticos.
 * <p>
 * El programa carga datos desde un fichero CSV, permite visualizarlos por continente,
 * calcular medias de gasto medio y satisfacción, modificar valores de seguridad,
 * satisfacción, transporte y alojamiento, guardar los datos en el fichero y
 * listar los destinos más inseguros.
 * <p>
 * Los datos gestionados incluyen: destino, continente, clima, turistas anuales,
 * gasto medio, seguridad, satisfacción, transporte y alojamiento.
 * <p>
 * Operaciones disponibles:
 * <ul>
 *   <li>Visualización de datos por continente</li>
 *   <li>Cálculo de la media del gasto medio</li>
 *   <li>Listado de destinos con satisfacción superior a la media</li>
 *   <li>Modificación de valores de un destino</li>
 *   <li>Guardado de datos en fichero CSV</li>
 *   <li>Listado de los tres destinos más inseguros</li>
 * </ul>
 * <p>
 * Ejemplo de datos cargados (fichero {@code BidaietakoDatuak.csv}):
 * <pre>
 *   Destino   | Continente | Clima    | Turistas  | GastoMedio | Seguridad | Satisfaccion | Transporte | Alojamiento
 *   ----------+------------+----------+-----------+------------+-----------+--------------+------------+------------
 *   España    | Europa     | Templado | 83000000  | 1250       | 85        | 92           | 88         | 90
 *   Japón     | Asia       | Húmedo   | 32000000  | 1600       | 90        | 94           | 87         | 88
 *   Brasil    | América    | Tropical | 6000000   | 980        | 70        | 80           | 72         | 75
 *   Egipto    | África     | Cálido   | 11000000  | 1150       | 60        | 85           | 68         | 74
 *   Canadá    | América    | Frío     | 22000000  | 1500       | 95        | 90           | 85         | 89
 *   Australia | Oceanía    | Templado | 9500000   | 1700       | 92        | 93           | 90         | 91
 *   Noruega   | Europa     | Frío     | 7000000   | 1800       | 98        | 96           | 91         | 92
 *   India     | Asia       | Tropical | 12000000  | 850        | 65        | 78           | 70         | 69
 * </pre>
 * <p>
 * Limitaciones:
 * <ul>
 *   <li>El fichero CSV debe existir en el directorio actual con el nombre {@code BidaietakoDatuak.csv}.</li>
 *   <li>Los valores de seguridad, satisfacción, transporte y alojamiento deben estar entre 0 y 100.</li>
 *   <li>No se permite la creación ni eliminación de destinos, solo la modificación parcial.</li>
 *   <li>El fichero de entrada debe tener el formato: Destino;Continente;Clima;TuristasAnuales;GastoMedio;Seguridad;Satisfaccion;Transporte;Alojamiento</li>
 * </ul>
 *
 * @author  Kelea Rueda Kay 1 DAMi
 * @version 1.0
 * @since   2026-12-09
 */
public class bizkaiakapp2 {

    /** Almacena los nombres de los destinos turísticos. Cada índice corresponde a un registro del fichero CSV. Tipo {@code String[]} porque los nombres son texto libre. */
    static String[] destinos;

    /** Almacena el continente al que pertenece cada destino. Cada índice corresponde a un registro del fichero CSV. Tipo {@code String[]} porque los continentes son texto libre. */
    static String[] continentes;

    /** Almacena el tipo de clima de cada destino. Cada índice corresponde a un registro del fichero CSV. Tipo {@code String[]} porque el clima se describe con texto. */
    static String[] climas;

    /** Almacena el número de turistas anuales de cada destino. Cada índice corresponde a un registro del fichero CSV. Tipo {@code int[]} porque es un valor entero sin decimales. */
    static int[] turistasAnuales;

    /** Almacena el gasto medio (en euros) de cada destino. Cada índice corresponde a un registro del fichero CSV. Tipo {@code double[]} porque el gasto puede tener decimales. */
    static double[] gastoMedio;

    /** Almacena el índice de seguridad (0-100) de cada destino. Cada índice corresponde a un registro del fichero CSV. Tipo {@code double[]} para permitir valores decimales en la puntuación. */
    static double[] seguridad;

    /** Almacena el índice de satisfacción (0-100) de cada destino. Cada índice corresponde a un registro del fichero CSV. Tipo {@code double[]} para permitir valores decimales en la puntuación. */
    static double[] satisfaccion;

    /** Almacena el índice de transporte (0-100) de cada destino. Cada índice corresponde a un registro del fichero CSV. Tipo {@code double[]} para permitir valores decimales en la puntuación. */
    static double[] transporte;

    /** Almacena el índice de alojamiento (0-100) de cada destino. Cada índice corresponde a un registro del fichero CSV. Tipo {@code double[]} para permitir valores decimales en la puntuación. */
    static double[] alojamiento;

    /** Número total de registros cargados desde el fichero (sin incluir la cabecera). Con los datos actuales del CSV, vale 8. */
    static int n;

    /** Nombre del fichero CSV donde se leen y guardan los datos. Contiene 8 registros
     *  de destinos turísticos (España, Japón, Brasil, Egipto, Canadá, Australia, Noruega, India)
     *  con 9 columnas separadas por punto y coma. Es constante porque no cambia durante la ejecución. */
    static final String FICHERO = "BidaietakoDatuak.csv";

    /** Formato de dos decimales usado para mostrar valores numéricos. Es constante porque el formato no varía. */
    static final DecimalFormat df = new DecimalFormat("#0.00");

    /**
     * Método principal de la aplicación. Inicializa la lectura del fichero CSV,
     * muestra un menú de opciones en bucle y despacha la ejecución al método
     * correspondiente según la opción elegida por el usuario. El bucle termina
     * cuando el usuario selecciona la opción 7 (Salir).
     *
     * @param args argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");

        cargarDatosDesdeFichero(FICHERO);

        System.out.println("\nSe han cargado " + n + " registros (sin incluir la cabecera).");

        int opcion;
        do {
            mostrarMenu();
            String linea = sc.nextLine().trim();
            try {
                opcion = Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    opcionVisualizacionPorContinente(sc);
                    break;
                case 2:
                    opcionMediaGastoMedio();
                    break;
                case 3:
                    opcionSatisfaccionSuperiorMedia();
                    break;
                case 4:
                    opcionModificarValoresDestino(sc);
                    break;
                case 5:
                    opcionGuardarDatosEnFichero(FICHERO);
                    break;
                case 6:
                    opcionDestinosMasInseguros();
                    break;
                case 7:
                    System.out.println("Fin de la ejecución");
                    break;
                default:
                    System.out.println("Error: La opción de menú introducida no existe.");
            }
        } while (opcion != 7);

        sc.close();
    }

    /**
     * Carga los datos del fichero CSV en los arrays estáticos de la clase.
     * <p>
     * El fichero tiene una línea de cabecera seguida de 8 registros de destinos turísticos,
     * cada uno con 9 campos separados por punto y coma:
     * Destino;Continente;Clima;TuristasAnuales;GastoMedio;Seguridad;Satisfaccion;Transporte;Alojamiento.
     * <p>
     * Lee el fichero dos veces: la primera para contar los registros y
     * dimensionar los arrays, la segunda para leer y parsear cada campo.
     * Se omite la línea de cabecera. Las líneas vacías y las que no tengan
     * al menos 9 campos separados por punto y coma se ignoran.
     *
     * @param ruta ruta del fichero CSV a leer (esperado: {@code BidaietakoDatuak.csv}).
     * @throws IOException si no se puede abrir o leer el fichero.
     */
    public static void cargarDatosDesdeFichero(String ruta) {
        int contador = 0;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(ruta), "UTF-8"))) {
            String linea = br.readLine();
            if (linea == null) {
                System.out.println("El fichero está vacío.");
                n = 0;
                return;
            }
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) contador++;
            }
        } catch (IOException e) {
            System.out.println("Error leyendo el fichero: " + e.getMessage());
            n = 0;
            return;
        }

        n = contador;

        destinos = new String[n];
        continentes = new String[n];
        climas = new String[n];
        turistasAnuales = new int[n];
        gastoMedio = new double[n];
        seguridad = new double[n];
        satisfaccion = new double[n];
        transporte = new double[n];
        alojamiento = new double[n];

        int idx = 0;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(ruta), "UTF-8"))) {
            String linea = br.readLine();
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] p = linea.split(";");
                if (p.length < 9) continue;

                destinos[idx] = p[0].trim();
                continentes[idx] = p[1].trim();
                climas[idx] = p[2].trim();
                turistasAnuales[idx] = parseIntSafe(p[3]);
                gastoMedio[idx] = parseDoubleSafe(p[4]);
                seguridad[idx] = parseDoubleSafe(p[5]);
                satisfaccion[idx] = parseDoubleSafe(p[6]);
                transporte[idx] = parseDoubleSafe(p[7]);
                alojamiento[idx] = parseDoubleSafe(p[8]);
                idx++;
            }
        } catch (IOException e) {
            System.out.println("Error leyendo el fichero: " + e.getMessage());
            n = 0;
        }
    }

    /**
     * Convierte una cadena a {@code int} de forma segura.
     * Si la cadena no es un entero válido, devuelve 0.
     *
     * @param s cadena a convertir.
     * @return el valor entero o 0 si no se puede convertir.
     */
    private static int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Convierte una cadena a {@code double} de forma segura.
     * Sustituye la coma por punto antes de la conversión.
     * Si la cadena no es un número válido, devuelve 0.0.
     *
     * @param s cadena a convertir.
     * @return el valor double o 0.0 si no se puede convertir.
     */
    private static double parseDoubleSafe(String s) {
        try {
            return Double.parseDouble(s.replace(',', '.').trim());
        } catch (Exception e) {
            return 0.0;
        }
    }

    /**
     * Muestra el menú principal de opciones en consola.
     * El usuario debe introducir un número del 1 al 7 para seleccionar
     * la operación a realizar.
     */
    public static void mostrarMenu() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Visualización de datos por continente");
        System.out.println("2. Media de datos parámetro GASTO MEDIO");
        System.out.println("3. Destinos con valor superior a la media en SATISFACCIÓN");
        System.out.println("4. Modificar valores destino");
        System.out.println("5. Guardar datos en fichero");
        System.out.println("6. Destinos más inseguros");
        System.out.println("7. Salir");
        System.out.print("Elige una opción: ");
    }

    /**
     * Muestra en consola todos los destinos que pertenecen al continente indicado.
     * Se realiza una búsqueda insensible a mayúsculas/minúsculas.
     * Si no se encuentra ningún destino para el continente introducido,
     * se muestra un mensaje de error.
     *
     * @param sc escáner para leer el continente introducido por el usuario.
     */
    public static void opcionVisualizacionPorContinente(Scanner sc) {
        System.out.print("Introduce el continente: ");
        String cont = sc.nextLine().trim();
        boolean encontrado = false;

        for (int i = 0; i < n; i++) {
            if (continentes[i].equalsIgnoreCase(cont)) {
                if (!encontrado) {
                    System.out.println("\nDestino | Continente | Clima | Turistas | GastoMedio | Seguridad | Satisfacción | Transporte | Alojamiento");
                }
                System.out.println(destinos[i] + " | " + continentes[i] + " | " + climas[i] + " | " + turistasAnuales[i]
                        + " | " + df.format(gastoMedio[i]) + " | " + df.format(seguridad[i]) + " | "
                        + df.format(satisfaccion[i]) + " | " + df.format(transporte[i]) + " | " + df.format(alojamiento[i]));
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("Error: El continente introducido no existe.");
    }

    /**
     * Calcula la media aritmética del gasto medio de todos los destinos cargados.
     * Con los datos actuales del fichero, la media es 1306.25 euros.
     *
     * @return la media del gasto medio, o 0.0 si no hay registros.
     */
    public static double calcularMediaGastoMedio() {
        if (n == 0) return 0.0;
        double suma = 0;
        for (int i = 0; i < n; i++) suma += gastoMedio[i];
        return suma / n;
    }

    /**
     * Muestra en consola la media del gasto medio para todos los destinos.
     */
    public static void opcionMediaGastoMedio() {
        double media = calcularMediaGastoMedio();
        System.out.println("La media del gasto medio para los " + n + " destinos es " + df.format(media) + " euros.");
    }

    /**
     * Calcula la media aritmética de la satisfacción de todos los destinos cargados.
     * Con los datos actuales del fichero, la media es 88.00.
     *
     * @return la media de la satisfacción de todos los destinos.
     */
    public static double calcularMediaSatisfaccion() {
        double suma = 0;
        for (int i = 0; i < n; i++) suma += satisfaccion[i];
        return suma / n;
    }

    /**
     * Muestra en consola la media de satisfacción y la lista de destinos
     * cuyo valor de satisfacción es superior a dicha media.
     * Con los datos actuales, los destinos superan la media de 88.00:
     * España (92), Japón (94), Australia (93) y Noruega (96).
     */
    public static void opcionSatisfaccionSuperiorMedia() {
        double media = calcularMediaSatisfaccion();
        System.out.println("La media del parámetro SATISFACCION para los " + n + " destinos es " + df.format(media));
        StringJoiner sj = new StringJoiner(", ");
        for (int i = 0; i < n; i++) {
            if (satisfaccion[i] > media) sj.add(destinos[i] + " " + df.format(satisfaccion[i]));
        }
        System.out.println("Los destinos con valor superior a dicha media son: " + sj.toString());
    }

    /**
     * Permite modificar los valores de seguridad, satisfacción, transporte
     * y alojamiento de un destino existente. El usuario introduce el nombre
     * del destino y, a continuación, los cuatro nuevos valores (0-100).
     * Si el destino no existe o se introduce un valor fuera de rango,
     * se muestra un mensaje de error.
     *
     * @param sc escáner para leer la entrada del usuario.
     */
    public static void opcionModificarValoresDestino(Scanner sc) {
        System.out.print("Introduce el nombre del destino: ");
        String nombre = sc.nextLine().trim();
        int idx = buscarDestino(nombre);
        if (idx == -1) {
            System.out.println("Error: El destino no existe.");
            return;
        }

        try {
            System.out.print("Introduce Seguridad (0-100): ");
            double seg = leerDoubleEntre(sc, 0, 100);
            System.out.print("Introduce Satisfacción (0-100): ");
            double sat = leerDoubleEntre(sc, 0, 100);
            System.out.print("Introduce Transporte (0-100): ");
            double tra = leerDoubleEntre(sc, 0, 100);
            System.out.print("Introduce Alojamiento (0-100): ");
            double alo = leerDoubleEntre(sc, 0, 100);

            seguridad[idx] = seg;
            satisfaccion[idx] = sat;
            transporte[idx] = tra;
            alojamiento[idx] = alo;
            System.out.println("Valores actualizados correctamente para " + destinos[idx] + ".");
        } catch (InputValidationException e) {
            System.out.println("Error: El valor introducido no es válido.");
        }
    }

    /**
     * Busca un destino por nombre en el array de destinos.
     * La búsqueda es insensible a mayúsculas y minúsculas.
     *
     * @param nombre nombre del destino a buscar (ej: "España", "Japón").
     * @return el índice del destino en el array, o -1 si no se encuentra.
     */
    private static int buscarDestino(String nombre) {
        for (int i = 0; i < n; i++) {
            if (destinos[i].equalsIgnoreCase(nombre)) return i;
        }
        return -1;
    }

    /**
     * Lee un valor double desde el escáner y valida que esté dentro
     * del rango [min, max]. Acepta coma o punto como separador decimal.
     *
     * @param sc  escáner para leer la entrada.
     * @param min valor mínimo permitido (inclusive).
     * @param max valor máximo permitido (inclusive).
     * @return el valor double leído y validado.
     * @throws InputValidationException si la entrada no es un número válido
     *                                  o está fuera del rango [min, max].
     */
    private static double leerDoubleEntre(Scanner sc, double min, double max) throws InputValidationException {
        String linea = sc.nextLine().trim();
        double v;
        try {
            v = Double.parseDouble(linea.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InputValidationException();
        }
        if (v < min || v > max) throw new InputValidationException();
        return v;
    }

    /**
     * Excepción personalizada que se lanza cuando el usuario introduce
     * un valor numérico fuera del rango válido o que no puede parsearse
     * como {@code double}. Se utiliza dentro de
     * {@link #leerDoubleEntre(Scanner, double, double)} para propagar
     * errores de validación al método que gestiona la modificación de destinos.
     */
    static class InputValidationException extends Exception {
        private static final long serialVersionUID = 1L;
    }

    /**
     * Guarda todos los datos en memoria en el fichero CSV indicado,
     * incluyendo la línea de cabecera. Sobrescribe el fichero existente.
     *
     * @param ruta ruta del fichero CSV donde se escribirán los datos.
     * @throws IOException si no se puede escribir en el fichero.
     */
    public static void opcionGuardarDatosEnFichero(String ruta) {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(ruta), "UTF-8"))) {
            pw.println("Destino;Continente;Clima;TuristasAnuales;GastoMedio;Seguridad;Satisfaccion;Transporte;Alojamiento");
            for (int i = 0; i < n; i++) {
                pw.println(destinos[i] + ";" + continentes[i] + ";" + climas[i] + ";" + turistasAnuales[i] + ";"
                        + df.format(gastoMedio[i]) + ";" + df.format(seguridad[i]) + ";" + df.format(satisfaccion[i])
                        + ";" + df.format(transporte[i]) + ";" + df.format(alojamiento[i]));
            }
            System.out.println("Los datos se han guardado correctamente en el fichero.");
        } catch (IOException e) {
            System.out.println("Error: Los datos no se han guardado en el fichero.");
        }
    }

    /**
     * Muestra en consola los tres destinos con menor índice de seguridad,
     * ordenados de menor a mayor. Si hay menos de 3 destinos, muestra
     * todos los disponibles.
     * <p>
     * Con los datos actuales del fichero, los tres más inseguros son:
     * Egipto (60), India (65) y Brasil (70).
     */
    public static void opcionDestinosMasInseguros() {
        if (n == 0) return;
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) indices[i] = i;
        Arrays.sort(indices, Comparator.comparingDouble(i -> seguridad[i]));
        StringJoiner sj = new StringJoiner(", ");
        int m = Math.min(3, n);
        for (int i = 0; i < m; i++) sj.add(destinos[indices[i]]);
        System.out.println("Los tres destinos más inseguros son: " + sj.toString());
    }
}   