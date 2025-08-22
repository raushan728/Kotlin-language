fun main() {
    println("""
REGEX
- Regex("pattern").find, findAll, matches
""")
    val re = Regex("\\d{3}-\\d{2}-\\d{4}")
    println(re.matches("123-45-6789"))
    println(re.findAll("ids: 111-11-1111, 222-22-2222").map { it.value }.toList())
}
