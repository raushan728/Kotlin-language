class Box<T>(val value: T)
fun <T> head(list: List<T>): T = list.first()
fun main() {
    println("""
GENERICS
- Class and function generics
- Type inference works
""")
    val b = Box("text")
    println(b.value)
    println(head(listOf(1,2,3)))
}
