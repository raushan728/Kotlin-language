interface ClickListener { fun onClick(x: Int, y: Int) }
fun main() {
    println("""
OBJECT EXPRESSIONS
- Anonymous object for ad-hoc implementations
""")
    val listener = object: ClickListener {
        override fun onClick(x: Int, y: Int) { println("Clicked $x,$y") }
    }
    listener.onClick(10,20)
}
