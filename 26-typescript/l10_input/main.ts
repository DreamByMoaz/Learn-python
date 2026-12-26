import { readFileSync } from "node:fs";

const lines: string[] = readFileSync(0, "utf8").split("\n");

function parse(text: string): number | null {
    const n = Number.parseInt(text, 10);
    if (Number.isNaN(n)) {
        return null;
    }
    return n;
}

for (let i = 0; i < 2; i++) {
    const n = parse(lines[i]);
    if (n === null) {
        console.log("Not a number");
    } else {
        console.log(n * 2);
    }
}
