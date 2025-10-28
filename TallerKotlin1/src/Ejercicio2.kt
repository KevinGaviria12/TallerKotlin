/*
 Ejercicio 2: Conversión de tipos

 Objetivo:
 1. Crear una función que convierta una temperatura de Celsius a Fahrenheit.
 2. Pedir al usuario (por consola) una temperatura en Celsius.
 3. Mostrar el resultado convertido en Fahrenheit.
*/

fun main() {
    // Pedir al usuario que ingrese la temperatura
    print("Ingrese una temperatura en grados Celsius: ")

    // Si el usuario escribe algo inválido una letra devuelve 0.0
    val celsius = readLine()?.toDoubleOrNull() ?: 0.0

    // Llama a la función para convertir la temperatura
    val fahrenheit = convertirTemperatura(celsius)

    println("$celsius°C equivalen a $fahrenheit°F")
}

fun convertirTemperatura(celsius: Double): Double {
    return (celsius * 9 / 5) + 32
}
