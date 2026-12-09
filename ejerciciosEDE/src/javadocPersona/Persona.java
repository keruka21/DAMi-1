package javadocPersona;


/**
 * Clase de modelo que representa una persona.
 * <p>
 * Almacena las propiedades básicas de una persona (nombre, edad, sexo, origen,
 * pareja, peso y altura) y proporciona métodos para comparar edades, obtener
 * el origen en formato largo, mostrar datos, calcular el IMC y verificar
 * si tiene sobrepeso.
 * <p>
 * Valores soportados:
 * <ul>
 *   <li>Sexo: {@code 'M'} (hombre) u otro (mujer)</li>
 *   <li>Origen: {@code 'N'} (norte), {@code 'S'} (sur), {@code 'E'} (este), {@code 'O'} (oeste)</li>
 * </ul>
 *
 * @author Kelea Rueda Kay 1 DAMi
 * @version 1.0
 * @since 2026-12-09
 */
public class Persona {

    /** Nombre de la persona. Tipo {@code String} porque es texto libre. */
    String nombre;

    /** Edad de la persona en años. Tipo {@code int} porque es un valor entero. */
    int edad;

    /** Sexo de la persona: {@code 'M'} (hombre) u otro valor (mujer).
     *  Tipo {@code char} porque se usa un único carácter como identificador. */
    char sexo;

    /** Origen geográfico de la persona: {@code 'N'} (norte), {@code 'S'} (sur),
     *  {@code 'E'} (este) o {@code 'O'} (oeste).
     *  Tipo {@code char} porque se usa un único carácter como identificador. */
    char origen;

    /** Peso de la persona en kilogramos. Tipo {@code float} porque puede tener decimales. */
    float peso;

    /** Altura de la persona en centímetros. Tipo {@code int} porque se expresa como entero. */
    int altura;

    /** Pareja de la persona. Tipo {@code Persona} porque es una relación de composición
     *  (una persona puede tener otra persona como pareja). Puede ser {@code null}. */
    Persona pareja;

    /**
     * Constructor por defecto. Crea una persona sin inicializar sus propiedades.
     */
    public Persona() {
    }

    /**
     * Constructor con parámetros. Crea una persona con todas las propiedades especificadas.
     *
     * @param nombre nombre de la persona.
     * @param edad   edad en años.
     * @param sexo   sexo: {@code 'M'} (hombre) u otro (mujer).
     * @param origen origen geográfico: {@code 'N'}, {@code 'S'}, {@code 'E'} o {@code 'O'}.
     * @param pareja pareja de la persona (puede ser {@code null}).
     * @param peso   peso en kilogramos.
     * @param altura altura en centímetros.
     */
    public Persona(String nombre, int edad, char sexo, char origen,
                   Persona pareja, float peso, int altura) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.origen = origen;
        this.pareja = pareja;
        this.peso = peso;
        this.altura = altura;
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return el nombre.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la persona.
     *
     * @param nombre nuevo nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la edad de la persona.
     *
     * @return la edad en años.
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Establece la edad de la persona.
     *
     * @param edad nueva edad en años.
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Obtiene el sexo de la persona.
     *
     * @return el sexo: {@code 'M'} (hombre) u otro (mujer).
     */
    public char getSexo() {
        return sexo;
    }

    /**
     * Establece el sexo de la persona.
     *
     * @param sexo nuevo sexo: {@code 'M'} (hombre) u otro (mujer).
     */
    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    /**
     * Obtiene el origen geográfico de la persona.
     *
     * @return el origen: {@code 'N'}, {@code 'S'}, {@code 'E'} o {@code 'O'}.
     */
    public char getOrigen() {
        return origen;
    }

    /**
     * Establece el origen geográfico de la persona.
     *
     * @param origen nuevo origen: {@code 'N'}, {@code 'S'}, {@code 'E'} o {@code 'O'}.
     */
    public void setOrigen(char origen) {
        this.origen = origen;
    }

    /**
     * Obtiene la pareja de la persona.
     *
     * @return la pareja, o {@code null} si no tiene pareja.
     */
    public Persona getPareja() {
        return pareja;
    }

    /**
     * Establece la pareja de la persona.
     *
     * @param pareja nueva pareja (puede ser {@code null}).
     */
    public void setPareja(Persona pareja) {
        this.pareja = pareja;
    }

    /**
     * Obtiene el peso de la persona.
     *
     * @return el peso en kilogramos.
     */
    public float getPeso() {
        return peso;
    }

    /**
     * Establece el peso de la persona.
     *
     * @param peso nuevo peso en kilogramos.
     */
    public void setPeso(float peso) {
        this.peso = peso;
    }

    /**
     * Obtiene la altura de la persona.
     *
     * @return la altura en centímetros.
     */
    public int getAltura() {
        return altura;
    }

    /**
     * Establece la altura de la persona.
     *
     * @param altura nueva altura en centímetros.
     */
    public void setAltura(int altura) {
        this.altura = altura;
    }

    /**
     * Compara la edad de esta persona con la de otra.
     *
     * @param p persona de referencia con la que se compara.
     * @return {@code true} si esta persona es más joven (edad menor) que la indicada.
     */
    public boolean esMasJovenQue(Persona p) {
        return edad < p.getEdad();
    }

    /**
     * Compara la edad de esta persona con la de su pareja.
     *
     * @return {@code true} si esta persona es más joven que su pareja.
     * @throws NullPointerException si {@code pareja} es {@code null}.
     */
    public boolean esMasJovenQueSuPareja() {
        return edad < pareja.getEdad();
    }

    /**
     * Devuelve el origen geográfico en formato de texto largo.
     * <p>
     * Conversión: {@code 'N'} → "norte", {@code 'S'} → "sur",
     * {@code 'E'} → "este", {@code 'O'} → "oeste".
     * Si el carácter no coincide, devuelve una cadena vacía.
     *
     * @return el origen en formato largo.
     */
    public String getOrigenFormatoLargo() {
        String origenLargo = new String();
        switch (origen) {
            case 'N': origenLargo = "norte"; break;
            case 'S': origenLargo = "sur"; break;
            case 'E': origenLargo = "este"; break;
            case 'O': origenLargo = "oeste"; break;
        }
        return origenLargo;
    }

    /**
     * Muestra en consola el nombre, la edad y el sexo de la persona.
     * El sexo se muestra como "hombre" si es {@code 'M'},
     * o "mujer" en caso contrario.
     */
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        if (sexo == 'M')
            System.out.println("Sexo: hombre");
        else
            System.out.println("Sexo: mujer");
    }

    /**
     * Calcula el Índice de Masa Corporal (IMC) de la persona.
     * <p>
     * Fórmula: {@code peso / (alturaEnMetros * alturaEnMetros)}.
     * La altura se convierte de centímetros a metros dividiendo entre 100.
     *
     * @return el IMC calculado.
     */
    public float calcularIMC() {
        float alturaMetros = altura / 100f;
        return peso / (alturaMetros * alturaMetros);
    }

    /**
     * Indica si la persona tiene sobrepeso según su IMC.
     * Se considera sobrepeso un IMC superior a 25.
     *
     * @return {@code true} si el IMC es mayor que 25.
     */
    public boolean tieneSobrepeso() {
        float imc = calcularIMC();
        return imc > 25;
    }
}   