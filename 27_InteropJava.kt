// Demonstrates simple interop ideas (run on JVM)
fun main() {
    println("""
JAVA INTEROP
- Kotlin runs on JVM; uses Java libs directly
- @JvmOverloads/@JvmStatic for nicer interop when needed
""")
    val sys = System.getProperty("java.version")
    println("Java version: $sys")
}
