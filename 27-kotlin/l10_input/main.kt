fun parse(text: String): Int? {
    return try {
        text.toInt()
    } catch (e: NumberFormatException) {
        null
    }
}

fun main() {
    repeat(2) {
        val line = readln()
        val n = parse(line)
        if (n == null) {
            println("Not a number")
        } else {
            println(n * 2)
        }
    }
}
