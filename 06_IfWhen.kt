fun gradeIf(score: Int): String {
    return if (score >= 90) "A"
    else if (score >= 80) "B"
    else if (score >= 70) "C"
    else "D"
}
fun gradeWhen(score: Int): String = when (score) {
    in 90..100 -> "A"
    in 80..89 -> "B"
    in 70..79 -> "C"
    else -> "D"
}
fun main() {
    println("""
IF / WHEN
- if is an expression (returns a value)
- when replaces switch and supports ranges, types, conditions
""")
    println(gradeIf(85))
    println(gradeWhen(72))
}
