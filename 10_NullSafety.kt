fun lengthSafe(s: String?): Int = s?.length ?: 0
fun main() {
    println("""
NULL SAFETY
- ? nullable types
- ?. safe call, ?: elvis, !! not-null (avoid)
- let for scoped non-null
""")
    val a: String? = null
    println(lengthSafe(a))
    val b: String? = "Kotlin"
    b?.let { println("len=${it.length}") }
    // val crash = a!!.length // don't
}
