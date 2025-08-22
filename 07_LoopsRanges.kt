fun main() {
    println("""
LOOPS & RANGES
- for (i in 1..5), downTo, step, until
- while / do-while as usual
- break, continue, labels
""")
    for (i in 1..5) print("$i ")
    println()
    for (i in 10 downTo 0 step 2) print("$i ")
    println()
    var x = 3
    while (x > 0) { print("$x "); x-- }
    println()
    outer@ for (i in 1..3) {
        for (j in 1..3) {
            if (i*j == 4) break@outer
            print("($i,$j) ")
        }
    }
    println()
}
