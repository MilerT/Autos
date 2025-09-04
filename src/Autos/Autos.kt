package Autos

// Autos.kt
abstract class Auto {
    abstract val color: String
    abstract val marca: String
}

interface AccionAuto {
    fun conducir()
}

class Deportivo : Auto(), AccionAuto {
    override val color: String = "rojo"
    override val marca: String = "Ferrari"

    override fun conducir() {
        println("El deportivo acelera rápidamente a gran velocidad.")
    }
}

class Familiar : Auto(), AccionAuto {
    override val color: String = "azul"
    override val marca: String = "Toyota"

    override fun conducir() {
        println("El auto familiar conduce de manera segura y cómoda.")
    }
}
