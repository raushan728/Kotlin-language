open class Animal(open val name: String) { open fun speak() = println("...") }
interface Walker { fun walk() = println("walking") }
class Dog(override val name: String): Animal(name), Walker {
    override fun speak() = println("Woof $name")
}
fun main() {
    println("""
INHERITANCE & INTERFACES
- open to allow overriding
- interface can have default methods
""")
    val d = Dog("Sheru")
    d.speak()
    d.walk()
}
