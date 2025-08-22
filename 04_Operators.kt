fun main() {
    println("""
OPERATORS
- Arithmetic + - * / %
- Comparison < > <= >= == != (== uses equals for references)
- Referential equality: === and !==
- Elivs ?: and null-safe ?. are important
""")
    val a = 7; val b = 3
    println(a + b)
    println(a / b) // Int division
    println(a.toDouble() / b)
    val s1 = String(charArrayOf('a'))
    val s2 = String(charArrayOf('a'))
    println("== ${s1 == s2}")   // true (structural)
    println("=== ${s1 === s2}") // false (referential)
    val maybe: String? = null
    println(maybe?.length ?: -1)
}
