/*
 Ejercicio 6: Listas e iteraciones

 Objetivo:
 1. Declarar una lista de nombres (List<String>).
 2. Crear una función mostrarNombres(lista: List<String>):
     - Que recorra la lista con un bucle for.
     - Que imprima cada nombre en mayúsculas.
*/

fun main() {

    val nombres = listOf("Kevin", "Laura", "Andrés", "María", "Sofía")
    mostrarNombres(nombres)
}

fun mostrarNombres(lista: List<String>) {
    for (nombre in lista) {
        println(nombre.uppercase())//mayusculas
    }
}
