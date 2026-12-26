fn add(a: i32, b: i32) -> i32 {
    a + b
}

fn subtract(a: i32, b: i32) -> i32 {
    a - b
}

fn is_even(n: i32) -> bool {
    n % 2 == 0
}

fn min_max(a: i32, b: i32) -> (i32, i32) {
    if a < b {
        return (a, b);
    }
    (b, a)
}

fn main() {
    println!("{}", add(2, 3));
    println!("{}", is_even(4));
    let (low, high) = min_max(7, 3);
    println!("{} {}", low, high);
    println!("{}", subtract(10, 4));
}
