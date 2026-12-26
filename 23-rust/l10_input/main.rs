use std::io;

fn parse(text: &str) -> Option<i32> {
    match text.trim().parse::<i32>() {
        Ok(n) => Some(n),
        Err(_) => None,
    }
}

fn main() {
    for _ in 0..2 {
        let mut line = String::new();
        io::stdin().read_line(&mut line).unwrap();
        match parse(&line) {
            Some(n) => println!("{}", n * 2),
            None => println!("Not a number"),
        }
    }
}
