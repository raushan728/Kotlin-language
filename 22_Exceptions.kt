fun risky(x: Int): Int {
    if (x < 0) throw IllegalArgumentException("x < 0")
    return x*x
}
fun main() {
    println("""
EXCEPTIONS
- try/catch/finally
- throw to signal error
- Kotlin doesn't have checked exceptions
""")
    try {
        println(risky(2))
        println(risky(-1))
    } catch (e: IllegalArgumentException) {
        println("Caught: ${e.message}")
    } finally {
        println("finally")
    }
}
