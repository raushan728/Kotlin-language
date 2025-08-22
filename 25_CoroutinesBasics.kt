import kotlinx.coroutines.*

fun main() = runBlocking {
    println("""
COROUTINES BASICS
- runBlocking for demo
- launch returns Job; async returns Deferred
""")
    val job = launch {
        delay(100)
        println("Hello from coroutine")
    }
    val result = async {
        delay(50)
        2 + 3
    }
    println("Result=" + result.await())
    job.join()
}
