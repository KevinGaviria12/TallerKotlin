/*
 Ejercicio 7: Uso de funciones de orden superior

 Objetivo:
 1. Partir de una lista de enteros [1, 2, 3, 4, 5, 6].
 2. Crear una función que:
     - Devuelva solo los números pares (usando filter).
     - Eleve cada número al cuadrado (usando map).
     - Calcule la suma total (usando sum).
*/

fun main() {
    val numeros = listOf(1, 2, 3, 4, 5, 6)

    val resultado = procesarNumeros(numeros)

    println("La suma de los cuadrados de los números pares es: $resultado")
}

fun procesarNumeros(lista: List<Int>): Int {
    return lista
        .filter { it % 2 == 0 }   // 1️ Filtra los pares
        .map { it * it }          // 2 Eleva cada número al cuadrado
        .sum()                    // 3 Suma todos los resultados
}
