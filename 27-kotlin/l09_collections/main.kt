fun main() {
    val nums = mutableListOf(3, 1, 2)
    nums.add(5)
    nums.add(10)
    println(nums.size)
    println(nums[0])
    var total = 0
    for (x in nums) {
        total += x
    }
    println(total)
    val ages = mutableMapOf("Ala" to 20, "Ola" to 22)
    ages["Ela"] = 19
    ages["Iga"] = 21
    println(ages["Ola"])
    println("Ela" in ages)
    println(ages.size)
}
