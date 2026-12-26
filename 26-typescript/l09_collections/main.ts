const nums: number[] = [3, 1, 2];
nums.push(5);
nums.push(10);
console.log(nums.length);
console.log(nums[0]);
let total: number = 0;
for (const x of nums) {
    total += x;
}
console.log(total);
const ages = new Map<string, number>([["Ala", 20], ["Ola", 22]]);
ages.set("Ela", 19);
ages.set("Iga", 21);
console.log(ages.get("Ola"));
console.log(ages.has("Ela"));
console.log(ages.size);
