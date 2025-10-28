/*
 Ejercicio 3: Expresiones y condiciones

 Objetivo:
 1. Crear una función llamada esPar(numero: Int): Boolean que determine si un número es par.
 2. Pedir al usuario un número entero desde la consola.
 3. Imprimir un mensaje indicando si el número es par o impar.
*/

fun main() {
    // El usuario ingresa un numero
    print("Ingrese un número entero: ")

    // Se lee el numero y se convierte a int

    val numero = readLine()?.toIntOrNull() ?: 0

    if (esPar(numero)) {
        println("El número $numero es par.")
    } else {
        println("El número $numero es impar.")
    }
}

fun esPar(numero: Int): Boolean {
    return numero % 2 == 0
}
