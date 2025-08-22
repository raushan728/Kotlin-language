fun main() {
    println("""
ARRAYS
- Array<T> for refs, IntArray/DoubleArray for primitives
- size fixed; use MutableList for flexible size
""")
    val arr = arrayOf("a","b","c")
    arr[1] = "B"
    println(arr.joinToString())
    val ia = intArrayOf(1,2,3)
    println(ia.sum())
}
