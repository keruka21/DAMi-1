# Sistema de personajes de un videojuego RPG

Desarrolla un programa para modelar los distintos tipos de habitantes de un reino medieval.

## 1. Clase base: `Personaje`

Crea una clase padre llamada `Personaje` que represente las características comunes de todos los habitantes:

* **Atributos:**
  * `nombre` (cadena de texto)
  * `nivel` (entero)
  * `puntosVida` (entero)
* **Métodos:**
  * **Constructor:** inicializa los atributos básicos.
  * `presentarse()`: muestra por pantalla el nombre, nivel y vida actual del personaje.
  * `play()`: método base que representa la actividad principal del personaje en el juego (será sobrescrito por cada subclase).
  * `recibirDanio(cantidad)`: resta puntos de vida al personaje (será sobrescrito en algunas subclases según sus defensas).

## 2. Clases hijas (Herencia y Sobrescritura)

Crea tres clases que hereden de `Personaje`, añadiendo sus propios atributos y sobrescribiendo los métodos indicados:

### 1. Clase `Mago`

* **Atributos propios:**
  * `hechizos` (entero)
  * `ataque` (enumerado: `Fuego` o `Hielo`)
* **Método propio:**
  * `meditar(cantidad)`: le permite aumentar el número de hechizos tanto como indique `cantidad` (`hechizos += cantidad`).
* **Sobrescritura de `play()`:**
  * Si tiene suficientes hechizos (ej. al menos 10), resta 1 a `hechizos` e imprime el ataque mágico. Si no tiene hechizos, indica por consola que se ha quedado sin hechizos y que debe meditar para recuperarlos.
* **Sobrescritura de `presentarse()`:**
  * Llama al método de la clase padre y además muestra los atributos propios.

### 2. Clase `Soldado`

* **Atributos propios:**
  * `arma` (texto, ej. `"Espada larga"`, `"Lanza"`)
  * `armadura` (entero, valor de defensa)
* **Sobrescritura de `play()`:**
  * Realiza un ataque físico con su arma e imprime el daño infligido según su arma (`Lanza` 5 y `Espada Larga` 6).
* **Sobrescritura de `recibirDanio(cantidad)`:**
  * Reduce el daño entrante restando el valor de su armadura antes de descontarlo de `puntosVida`.

### 3. Clase `Campesino`

* **Atributos propios:**
  * `herramienta` (texto, ej. `"Azada"`, `"Hoz"`)
  * `cosechaRecolectada` (entero)
* **Sobrescritura de `play()`:**
  * Usa su herramienta para trabajar la tierra: incrementa su `cosechaRecolectada` en 5 unidades si tiene azada y en 3 si tiene hoz e imprime el nuevo valor de `cosechaRecolectada`.
* **Método propio:**
  * `venderCosecha()`: muestra las monedas ganadas (`100 * cosechaRecolectada`) y reinicia la cosecha a 0.

## Programas principales

### Primera versión (`PrincipalPrimeraVersion.java`)

En el método principal (`main`):
* Crea un `Campesino`, un `Mago` y un `Soldado` y prueba que funcionan los métodos de acuerdo al enunciado.

### Segunda versión (`PrincipalSegundaVersion.java`)

En el método principal (`main`):
1. Crea un `ArrayList` del tipo de la clase padre (`Personaje`).
2. Guarda en él al menos un `Mago`, un `Soldado` y un `Campesino`.
3. Recorre la lista con un único bucle y, sin preguntar de qué tipo es cada objeto (`instanceof`), llama a:
   * `personaje.presentarse()`
   * `personaje.play()`
   * `personaje.recibirDanio(20)`
4. Verifica por consola cómo cada personaje responde de manera diferente a exactamente las mismas llamadas de método.
