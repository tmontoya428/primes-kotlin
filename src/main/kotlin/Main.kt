fun main() {
    val numbers = listOf(1, 2, 4, 7, 13, 9, 23)

    // map applies isPrime function to each element of the list
    val result = numbers.map { isPrime(it) }

    println("Numbers: $numbers")
    println("Are they prime?: $result")
}

/*
TODO: function that checks if a number is prime
 */
fun isPrime(n: Int): Boolean {
    if (n == 1) return true
    if (n < 2) return false
    for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true
}
