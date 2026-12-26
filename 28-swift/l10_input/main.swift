func parse(_ text: String) -> Int? {
    return Int(text)
}

for _ in 0..<2 {
    let line = readLine() ?? ""
    if let n = parse(line) {
        print(n * 2)
    } else {
        print("Not a number")
    }
}
