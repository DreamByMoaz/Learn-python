# Learn Python

A repository with my Python learning exercises, ending with a final project: a simple command-line calculator.

## How to run the final program

```
python3 06-final-project/main.py
```

## Features 

- Menu-driven calculator that repeats until you choose `0`
- Addition, subtraction, multiplication and division
- Division by zero is detected and reports an error
- Unknown menu options are handled with a message

## Limitations

- The program assumes the numbers are typed correctly; entering text instead of a number crashes it (`ValueError`).
- Only two operands per calculation.

## Test examples

| Option | First number | Second number | Expected result |
|--------|--------------|---------------|-----------------|
| 1 (Add) | 2 | 3 | `Result: 5.0` |
| 2 (Subtract) | 10 | 4 | `Result: 6.0` |
| 3 (Multiply) | 6 | 7 | `Result: 42.0` |
| 4 (Divide) | 8 | 2 | `Result: 4.0` |
| 4 (Divide) | 5 | 0 | `Error: Cannot divide by zero.` |
| 9 (invalid) | – | – | `Unknown option. Please try again.` |
| 0 (Exit) | – | – | `End of program.` |

## Exercise folders

- `01-variables`
- `02-input-output`
- `03-arithmetic`
- `04-conditions`
- `05-loops`
- `06-final-project`
