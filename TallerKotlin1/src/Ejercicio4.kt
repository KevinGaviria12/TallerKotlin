/*
 Ejercicio 4: Máximo de tres números

 Objetivo:
 1. Crear una función llamada mayorDeTres(a: Int, b: Int, c: Int): Int
    que devuelva el número más grande entre tres valores enteros.
 2. No usar listas, arrays ni colecciones.
 3. Probar la función con distintos valores.
*/

fun main() {

    // Pedimos tres números al usuario
    print("Ingrese el primer número: ")
    val a = readLine()?.toIntOrNull() ?: 0

    print("Ingrese el segundo número: ")
    val b = readLine()?.toIntOrNull() ?: 0

    print("Ingrese el tercer número: ")
    val c = readLine()?.toIntOrNull() ?: 0

    val mayor = mayorDeTres(a, b, c)

    println("El número mayor es: $mayor")
}

fun mayorDeTres(a: Int, b: Int, c: Int): Int {
    return if (a >= b && a >= c) {
        a
    } else if (b >= a && b >= c) {
        b
    } else {
        c
    }
}
