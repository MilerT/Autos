package Autos

// main.kt
fun crearAutos() {
    val deportivo = Deportivo()
    val familiar = Familiar()

    val garage: List<Auto> = listOf(deportivo, familiar)

    for (auto in garage) {
        println("Marca: ${auto.marca} | Color: ${auto.color}")
        if (auto is AccionAuto) {
            auto.conducir()
        }
        println("------------")
    }
}

fun main() {
    println("🚗 Bienvenido al Garage Virtual 🚙")
    crearAutos()
}
