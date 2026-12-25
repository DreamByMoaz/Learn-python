fn main() {
    let mut x: i32 = 20;
    let y: f64 = 3.14;
    let s: &str = "ABC";
    let b: bool = true;
    const MAX: i32 = 100;
    x += 5;
    println!("Result: {}", x);
    println!("{}", y);
    println!("{}", s);
    println!("{}", b);
    println!("{}", MAX);
    println!("{}", 5 / 2);
}
