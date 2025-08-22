fun main() {
    println("""
DATA TYPES (JVM primitives + references)
- Numbers: Byte Short Int Long Float Double
- Char, Boolean
- String
- Any, Unit, Nothing
- Conversion uses toInt(), toLong(), etc. No implicit widening.
""")
    val a: Int = 42
    val b: Long = 42L
    val pi: Double = 3.14159
    val f: Float = 2.5f
    val flag: Boolean = true
    val c: Char = 'A'
    val s: String = "Kotlin"
    println("$a $b $pi $f $flag $c $s")
    val widened = a.toLong()
    println("toLong: $widened")
}
