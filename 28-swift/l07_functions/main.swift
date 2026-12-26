func add(_ a: Int, _ b: Int) -> Int {
    return a + b
}

func subtract(_ a: Int, _ b: Int) -> Int {
    return a - b
}

func isEven(_ n: Int) -> Bool {
    return n % 2 == 0
}

func minMax(_ a: Int, _ b: Int) -> (Int, Int) {
    if a < b {
        return (a, b)
    }
    return (b, a)
}

print(add(2, 3))
print(isEven(4))
let (low, high) = minMax(7, 3)
print(low, high)
print(subtract(10, 4))
