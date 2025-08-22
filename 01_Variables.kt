fun main() {
    println("""
VARIABLES
- var: mutable
- val: read-only (can reference mutable objects but binding can't change)
- Type inference usually works
- Explicit type when needed
""")
    var x = 10
    val y = 20
    println("x=$x y=$y")
    x = 15
    println("x changed=$x")
    val name: String = "Raushan"
    println("name=$name")
    // val can't be reassigned:
    // y = 30 // compile error
}
