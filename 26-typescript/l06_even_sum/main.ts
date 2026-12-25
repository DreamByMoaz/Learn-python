const n: number = 10;
let total: number = 0;
for (let i = 1; i <= n; i++) {
    if (i % 2 === 0) {
        console.log(i);
        total += i;
    }
}
console.log(total);
