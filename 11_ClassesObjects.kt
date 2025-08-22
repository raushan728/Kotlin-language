class Person(var name: String, val age: Int) {
    fun birthday() { println("Happy ${age+1}, $name!") }
}
fun main() {
    println("""
CLASSES & OBJECTS
- Primary constructor in header
- var for mutable property, val for read-only
- Methods are functions inside class
""")
    val p = Person("Asha", 20)
    println(p.name)
    p.name = "Asha Kumar"
    p.birthday()
}
