class ValidadorEdad {

    var edad: Int = 0

    fun categoria(): String {
        return when {
            edad < 18 -> "Menor de edad"
            edad <= 64 -> "Adulto"
            else -> "Adulto mayor"
        }
    }
}

fun main() {
    val persona = ValidadorEdad()
    persona.edad = 70

    println(persona.categoria())
}