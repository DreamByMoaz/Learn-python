fun add(a: Int, b: Int): Int {
    return a + b
}

fun subtract(a: Int, b: Int): Int {
    return a - b
}

fun isEven(n: Int): Boolean {
    return n % 2 == 0
}

fun minMax(a: Int, b: Int): Pair<Int, Int> {
    if (a < b) {
        return Pair(a, b)
    }
    return Pair(b, a)
}

fun main() {
    println(add(2, 3))
    println(isEven(4))
    val (low, high) = minMax(7, 3)
    println("$low $high")
    println(subtract(10, 4))
}
