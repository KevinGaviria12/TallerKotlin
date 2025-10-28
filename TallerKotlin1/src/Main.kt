/*
Ejercicio 1: Variables y tipos

 Objetivo:
 1. Declarar variables de distintos tipos (Int, Double, String, Boolean, Char)
 2. Imprimir sus valores y tipos usando interpolación de strings
 3. Usar val y var e identificar cuándo se usa cada uno
*/

fun main() {
    // val se usa cuando el valor no va a cambiar es inmutable
    val edad: Int = 21
    val nombre: String = "Kevin"
    val esEstudiante: Boolean = true
    val inicial: Char = 'K'

    // var se usa cuando el valor puede cambiar es mutable
    var altura: Double = 1.65

    // inserta el valor de la variable edad y inserta el tipo de dato edad, lo mismo asa en nombre , es estudiante.
    println("Edad: $edad (Tipo: ${edad::class.simpleName})")
    println("Nombre: $nombre (Tipo: ${nombre::class.simpleName})")
    println("¿Soy estudiante?: $esEstudiante (Tipo: ${esEstudiante::class.simpleName})")
    println("Inicial: $inicial (Tipo: ${inicial::class.simpleName})")
    println("Altura: $altura (Tipo: ${altura::class.simpleName})")

    // var permite cambiar la altura
    altura = 1.85
    println("Altura modificada: $altura")
}
