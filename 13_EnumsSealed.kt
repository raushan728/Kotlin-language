enum class Direction { NORTH, SOUTH, EAST, WEST }
sealed class Result {
    data class Ok(val data: String): Result()
    data class Err(val message: String): Result()
}
fun handle(r: Result) = when (r) {
    is Result.Ok -> "OK: ${r.data}"
    is Result.Err -> "ERR: ${r.message}"
}
fun main() {
    println("""
ENUMS & SEALED
- enum: fixed constants
- sealed: restricted hierarchy for exhaustive when
""")
    println(Direction.NORTH)
    println(handle(Result.Ok("done")))
    println(handle(Result.Err("fail")))
}
