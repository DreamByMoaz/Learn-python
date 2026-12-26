use std::collections::HashMap;

fn main() {
    let mut nums = vec![3, 1, 2];
    nums.push(5);
    nums.push(10);
    println!("{}", nums.len());
    println!("{}", nums[0]);
    let mut total = 0;
    for x in &nums {
        total += x;
    }
    println!("{}", total);
    let mut ages = HashMap::from([("Ala", 20), ("Ola", 22)]);
    ages.insert("Ela", 19);
    ages.insert("Iga", 21);
    println!("{}", ages["Ola"]);
    println!("{}", ages.contains_key("Ela"));
    println!("{}", ages.len());
}
