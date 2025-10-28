/*
 Ejercicio 8: Función lambda personalizada

 Objetivo:
 1. Crear una función llamada operar(a: Int, b: Int, operacion: (Int, Int) -> Int): Int
    que reciba dos números y una función (lambda) que define la operación a realizar.
 2. Probarla con sumas, restas y multiplicaciones usando lambdas.
*/

fun main() {
    val suma = operar(5, 3) { a, b -> a + b }
    println("Suma: $suma")

    val resta = operar(5, 3) { a, b -> a - b }
    println("Resta: $resta")

    val multiplicacion = operar(5, 3) { a, b -> a * b }
    println("Multiplicación: $multiplicacion")
}

fun operar(a: Int, b: Int, operacion: (Int, Int) -> Int): Int {
    return operacion(a, b)
}
