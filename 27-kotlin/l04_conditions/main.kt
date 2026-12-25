fun main() {
    val x = 0
    if (x > 0) {
        println("Positive")
    } else if (x == 0) {
        println("Zero")
    } else {
        println("Negative")
    }
    val age = 20
    val member = false
    if (age >= 18 && !member) {
        println("Adult guest")
    }
    if (age < 13 || member) {
        println("Discount")
    } else {
        println("Full price")
    }
}
