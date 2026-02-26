class Evaluador {

    var calificacion: Int = 0

    fun resultado(): String {
        return when {
            calificacion < 6 -> "Reprobado"
            calificacion <= 7 -> "Suficiente"
            calificacion <= 9 -> "Bueno"
            else -> "Excelente"
        }
    }
}

fun main() {
    val eval = Evaluador()
    eval.calificacion = 8

    println(eval.resultado())
}