/*
 Ejercicio 10: Listado textual de objetos

 Objetivo:
 1. Crear una lista de 3 objetos Usuario.
 2. Mostrar la descripción de cada uno usando forEach.
*/

fun main() {
    val usuarios = listOf(
        Usuario(nombre = "Luis", edad = 55),
        Usuario(nombre = "Mateo Leyton", edad = 19),
        Usuario(nombre = "Cristian", edad = 35)
    )

    usuarios.forEach { usuario ->
        println(descripcionUsuario(usuario))
    }
}

/**
 * Clase de datos que representa a un usuario.
 */
data class Usuario1(val nombre: String, val edad: Int)

fun descripcionUsuario(usuario: Usuario): String {
    return "${usuario.nombre} tiene ${usuario.edad} años."
}
