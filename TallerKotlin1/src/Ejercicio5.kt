/*
 Ejercicio 5: Función con when

 Objetivo:
 1. Crear una función clasificarNota(nota: Int): String que clasifique una nota numérica.
 2. Usar la expresión when en lugar de varios if/else.
 3. Mostrar el resultado según el rango:
    - 90–100 → "Excelente"
    - 70–89  → "Buena"
    - 50–69  → "Regular"
    - Menor de 50 → "Insuficiente"
*/

fun main() {

    print("Ingrese una nota (0–100): ")
    val nota = readLine()?.toIntOrNull() ?: 0


    println("La nota es: ${clasificarNota(nota)}")
}

fun clasificarNota(nota: Int): String {
    return when (nota) {
        in 90..100 -> "Excelente"    // rango entre 90 y 100
        in 70..89 -> "Buena"         // rango entre 70 y 89
        in 50..69 -> "Regular"       // rango entre 50 y 69
        in 0..49 -> "Insuficiente"   // menor que 50
        else -> "Nota no válida"
    }
}
