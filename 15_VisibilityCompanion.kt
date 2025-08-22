class Counter private constructor(private var count: Int) {
    fun inc() { count++ }
    fun value() = count
    companion object {
        fun start(initial: Int) = Counter(initial)
    }
}
object Logger { fun log(msg: String) = println("[LOG] $msg") }
fun main() {
    println("""
VISIBILITY & COMPANION / OBJECT
- private/protected/internal/public
- companion holds factory/static-like members
- object: singleton
""")
    val c = Counter.start(10)
    c.inc(); println(c.value())
    Logger.log("ready")
}
