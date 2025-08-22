fun String.title(): String = split(' ').joinToString(" ") { it.lowercase().replaceFirstChar { c -> c.uppercase() } }
fun main() {
    println("""
EXTENSION FUNCTIONS
- Add functions without inheritance
- Can't access private members
""")
    println("hello world from kotlin".title())
}
