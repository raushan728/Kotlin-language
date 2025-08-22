sealed interface Shape {
    fun area(): Double
}
data class Circle(val r: Double): Shape { override fun area() = Math.PI*r*r }
data class Rect(val w: Double, val h: Double): Shape { override fun area() = w*h }
fun main() {
    println("""
SEALED INTERFACES (Kotlin 1.5+)
- Like sealed classes but interface
- when over Shape is exhaustive
""")
    val shapes: List<Shape> = listOf(Circle(2.0), Rect(2.0,3.0))
    println(shapes.map { it.area() })
}
