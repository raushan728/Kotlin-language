data class User(var name: String, var score: Int)
fun main() {
    println("""
SCOPE FUNCTIONS: let, run, also, apply, with
- Use for scoping + concise object config
""")
    val u = User("Asha", 0).apply { score = 10 }
    println(u)
    val len = "kotlin".let { it.length }
    println(len)
    val built = StringBuilder().run { append("A"); append("B"); toString() }
    println(built)
    val list = mutableListOf(1,2).also { it.add(3) }
    println(list)
    with(u) { println("$name $score") }
}
