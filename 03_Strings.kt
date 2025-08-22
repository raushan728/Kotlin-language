fun main() {
    println("""
STRINGS
- Immutable, support templates and raw strings (triple quotes)
- Useful ops: length, substring, replace, split, trim
- String templates: $var or ${expr}
""")
    val lang = "Kotlin"
    println("Hello $lang ${lang.length}")
    val path = """C:\\Users\\Raushan\\Documents"""
    println(path.trim())
    val multi = """
        Triple-quoted keeps newlines.
        Use trimMargin() to control indentation.
    """.trimIndent()
    println(multi)
    println("replace: " + "abca".replace('a','x'))
    println("split: " + "a,b,c".split(','))
}
