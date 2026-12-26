fn main() {
    let s = String::from("Codespaces");
    println!("{}", s.len());
    println!("{}", s.chars().next().unwrap());
    println!("{}", s.to_uppercase());
    println!("{}", format!("{}!", s));
    println!("{}", s.contains("th"));
    println!("{}", &s[1..4]);
}
