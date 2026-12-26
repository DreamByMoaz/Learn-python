function add(a, b) {
    return a + b;
}

function subtract(a, b) {
    return a - b;
}

function isEven(n) {
    return n % 2 === 0;
}

function minMax(a, b) {
    if (a < b) {
        return [a, b];
    }
    return [b, a];
}

console.log(add(2, 3));
console.log(isEven(4));
const [low, high] = minMax(7, 3);
console.log(low, high);
console.log(subtract(10, 4));
