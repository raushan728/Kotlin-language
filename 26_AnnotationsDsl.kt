@Target(AnnotationTarget.CLASS)
annotation class Table(val name: String)

@Table("users")
class Repo
fun main() {
    println("""
ANNOTATIONS & MINI DSL
- Create annotations with targets
- Builders via lambdas with receiver
""")
    fun html(block: StringBuilder.() -> Unit): String {
        val sb = StringBuilder()
        sb.block()
        return sb.toString()
    }
    val page = html { append("<h1>Hello</h1>") }
    println(page)
    println(Repo::class.annotations)
}
