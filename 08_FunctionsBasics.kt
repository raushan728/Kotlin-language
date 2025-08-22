fun add(a: Int, b: Int) = a + b
fun greet(name: String = "World") = "Hello $name"
fun sumAll(vararg nums: Int) = nums.sum()
fun main() {
    println("""
FUNCTIONS
- Expression body = short form
- Default args, named args, vararg
- Top-level functions allowed
""")
    println(add(2,3))
    println(greet())
    println(greet(name="Raushan"))
    println(sumAll(1,2,3,4))
}
