fun main() {
    println("""
SEQUENCES
- Lazy pipelines for large chains
""")
    val res = generateSequence(1) { it + 1 }
        .take(10)
        .filter { it%2==0 }
        .map { it*it }
        .toList()
    println(res)
}
