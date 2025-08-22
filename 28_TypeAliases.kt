typealias UserId = Int
typealias Callback = (Int) -> Unit
fun doWork(cb: Callback) { cb(42) }
fun main() {
    println("""
TYPEALIASES
- Create readable names for complex types
""")
    val id: UserId = 7
    doWork { println("got $it for id $id") }
}
