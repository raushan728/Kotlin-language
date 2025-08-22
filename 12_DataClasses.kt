data class User(val id: Int, val name: String)
fun main() {
    println("""
DATA CLASSES
- Generates equals/hashCode/toString/copy/componentN
""")
    val u1 = User(1,"Neo")
    val u2 = u1.copy(name="Trinity")
    println(u1)
    println(u2)
    val (id, name) = u1
    println("$id $name")
}
