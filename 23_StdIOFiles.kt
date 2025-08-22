import java.io.File
fun main() {
    println("""
FILE I/O (JVM)
- Use java.io.File or Kotlin extensions
""")
    val tmp = File.createTempFile("demo",".txt")
    tmp.writeText("Hello file")
    println(tmp.readText())
    tmp.deleteOnExit()
}
