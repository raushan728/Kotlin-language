fun main() {
    println("""
COLLECTIONS
- listOf/setOf/mapOf are read-only views
- mutableListOf/mutableSetOf/mutableMapOf are mutable
- map/filter/forEach/reduce
""")
    val nums = listOf(1,2,3,4,5)
    println(nums.filter { it%2==0 }.map { it*10 })
    val m = mutableMapOf("a" to 1, "b" to 2)
    m["c"] = 3
    println(m)
}
