fun operate(a: Int, b: Int, op: (Int, Int) -> Int) = op(a,b)
fun main() {
    println("""
HIGHER-ORDER & LAMBDAS
- Functions are values
- Trailing lambda syntax
- it for single parameter
""")
    val mul = operate(3,4) { x,y -> x*y }
    val sq = listOf(1,2,3).map { it*it }
    println(mul)
    println(sq)
}
