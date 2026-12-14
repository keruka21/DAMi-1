package javadocVehiculos;

/**
 * Clase de modelo que representa un vehículo.
 * <p>
 * Almacena las propiedades básicas de un vehículo (marca, modelo, año, tipo,
 * potencia y peso) y proporciona métodos para comparar años, calcular consumo
 * medio, verificar potencia y mostrar los datos en consola.
 * <p>
 * Los tipos de vehículo soportados son:
 * <ul>
 *   <li>{@code 'C'} – Coche</li>
 *   <li>{@code 'M'} – Moto</li>
 *   <li>{@code 'T'} – Transporte</li>
 * </ul>
 *
 * @author Kelea Rueda Kay 1 DAMi
 * @version 1.0
 * @since 2026-12-09
 */
public class Vehiculo {

    /** Marca del vehículo (ej: "Seat", "Audi"). Tipo {@code String} porque es texto libre. */
    private String marca;

    /** Modelo del vehículo (ej: "Ibiza", "A3"). Tipo {@code String} porque es texto libre. */
    private String modelo;

    /** Año de fabricación del vehículo. Tipo {@code int} porque es un valor entero sin decimales. */
    private int data;

    /** Tipo de vehículo: {@code 'C'} (coche), {@code 'M'} (moto) o {@code 'T'} (transporte).
     *  Tipo {@code char} porque se usa un único carácter como identificador. */
    private char tipo;

    /** Potencia del motor en caballos de vapor (CV). Tipo {@code int} porque los CV se expresan como entero. */
    private int potenciaCV;

    /** Peso del vehículo en kilogramos. Tipo {@code float} porque puede tener decimales. */
    private float pesoKg;

    /**
     * Constructor por defecto. Crea un vehículo sin inicializar sus propiedades.
     */
    public Vehiculo() {}

    /**
     * Constructor con parámetros. Crea un vehículo con todas las propiedades especificadas.
     *
     * @param marca      marca del vehículo (ej: "Seat").
     * @param modelo     modelo del vehículo (ej: "Ibiza").
     * @param data       año de fabricación (ej: 2018).
     * @param tipo       tipo de vehículo: {@code 'C'}, {@code 'M'} o {@code 'T'}.
     * @param potenciaCV potencia del motor en CV.
     * @param pesoKg     peso del vehículo en kilogramos.
     */
    public Vehiculo(String marca, String modelo, int data, char tipo,
                    int potenciaCV, float pesoKg) {
        this.marca = marca;
        this.modelo = modelo;
        this.data = data;
        this.tipo = tipo;
        this.potenciaCV = potenciaCV;
        this.pesoKg = pesoKg;
    }

    /**
     * Obtiene la marca del vehículo.
     *
     * @return la marca del vehículo.
     */
    public String getMarca() { return marca; }

    /**
     * Establece la marca del vehículo.
     *
     * @param marca nueva marca del vehículo.
     */
    public void setMarca(String marca) { this.marca = marca; }

    /**
     * Obtiene el modelo del vehículo.
     *
     * @return el modelo del vehículo.
     */
    public String getModelo() { return modelo; }

    /**
     * Establece el modelo del vehículo.
     *
     * @param modelo nuevo modelo del vehículo.
     */
    public void setModelo(String modelo) { this.modelo = modelo; }

    /**
     * Obtiene el año de fabricación del vehículo.
     *
     * @return el año de fabricación.
     */
    public int getData() { return data; }

    /**
     * Establece el año de fabricación del vehículo.
     *
     * @param anio nuevo año de fabricación.
     */
    public void setData(int anio) { this.data = anio; }

    /**
     * Obtiene el tipo de vehículo como carácter.
     *
     * @return el tipo: {@code 'C'}, {@code 'M'} o {@code 'T'}.
     */
    public char getTipo() { return tipo; }

    /**
     * Establece el tipo de vehículo.
     *
     * @param tipo nuevo tipo: {@code 'C'}, {@code 'M'} o {@code 'T'}.
     */
    public void setTipo(char tipo) { this.tipo = tipo; }

    /**
     * Obtiene la potencia del motor en caballos de vapor.
     *
     * @return la potencia en CV.
     */
    public int getPotenciaCV() { return potenciaCV; }

    /**
     * Establece la potencia del motor en caballos de vapor.
     *
     * @param potenciaCV nueva potencia en CV.
     */
    public void setPotenciaCV(int potenciaCV) { this.potenciaCV = potenciaCV; }

    /**
     * Obtiene el peso del vehículo en kilogramos.
     *
     * @return el peso en kg.
     */
    public float getPesoKg() { return pesoKg; }

    /**
     * Establece el peso del vehículo en kilogramos.
     *
     * @param pesoKg nuevo peso en kg.
     */
    public void setPesoKg(float pesoKg) { this.pesoKg = pesoKg; }

    /**
     * Compara el año de fabricación de este vehículo con el de otro.
     *
     * @param v vehículo de referencia con el que se compara.
     * @return {@code true} si este vehículo es más nuevo (año mayor) que el indicado.
     */
    public boolean esMasNuevoQue(Vehiculo v) {
        return this.data > v.getData();
    }

    /**
     * Devuelve el tipo de vehículo en formato de texto largo.
     * <p>
     * Conversión: {@code 'C'} → "coche", {@code 'M'} → "moto",
     * {@code 'T'} → "transporte". Si el carácter no coincide,
     * devuelve "desconocido".
     *
     * @return el nombre del tipo en formato largo.
     */
    public String getTipoFormatoLargo() {
        switch (Character.toUpperCase(tipo)) {
            case 'C': return "coche";
            case 'M': return "moto";
            case 'T': return "transporte";
            default:  return "desconocido";
        }
    }

    /**
     * Calcula el consumo medio en litros por cada 100 km.
     * <p>
     * Fórmula: {@code (litros / km) * 100}.
     *
     * @param litros cantidad de combustible consumido en litros.
     * @param km     distancia recorrida en kilómetros (debe ser mayor que 0).
     * @return el consumo medio en L/100km.
     * @throws IllegalArgumentException si {@code km} es menor o igual que 0.
     */
    public float consumoMedioPor100Km(float litros, float km) {
        if (km <= 0) throw new IllegalArgumentException("La distancia (km) debe ser mayor que 0");
        return (litros / km) * 100f;
    }

    /**
     * Indica si el vehículo tiene alta potencia.
     * Se considera alta potencia un valor superior a 150 CV.
     *
     * @return {@code true} si la potencia es mayor que 150 CV.
     */
    public boolean tieneAltaPotencia() {
        return this.potenciaCV > 150;
    }

    /**
     * Muestra en consola todos los datos del vehículo en formato legible:
     * marca, modelo, año, tipo (formato largo), potencia y peso.
     */
    public void mostrarDatos() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + data);
        System.out.println("Tipo: " + getTipoFormatoLargo());
        System.out.println("Potencia (CV): " + potenciaCV);
        System.out.println("Peso (kg): " + pesoKg);
    }
}   