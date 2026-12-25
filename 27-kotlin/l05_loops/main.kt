fun main() {
    for (i in 0 until 3) {
        println(i)
    }
    println("--")
    var i = 0
    while (i < 10) {
        i++
        if (i % 2 == 0) {
            continue
        }
        if (i > 7) {
            break
        }
        println(i)
    }
}
