/*
 Ejercicio 9: Modelo de datos y función descriptiva

 Objetivo:
 1. Crear una clase de datos llamada Usuario con dos propiedades: nombre y edad.
 2. Crear una función descripcion(usuario: Usuario): String
    que devuelva un texto con el formato: "Juan tiene 22 años."
*/

fun main() {
    val usuario1 = Usuario("Juan", 22)
    val usuario2 = Usuario("María", 19)

    println(descripcion(usuario1))
    println(descripcion(usuario2))
}

data class Usuario(val nombre: String, val edad: Int)

fun descripcion(usuario: Usuario): String {
    return "${usuario.nombre} tiene ${usuario.edad} años."
}
