# Expense register

## Purpose of the program
A console program that records expenses in whole cents and shows their total.

## Requirements and acceptance criteria
- Adding 100 and 250 gives a total of 350.
- Restarting the program preserves the data.
- An unknown option shows a message and does not stop the program.
- abc, 0 and -5 are rejected with "Invalid amount".

## Increment plan
- P01: requirements and plan - this README
- P02: functions, list and menu - total 350 is shown
- P03: persistent data - total is kept after a restart
- P04: validation - invalid amounts are rejected
- P05: integration and tests - test_main.py prints OK
- P06: final README and handover

## How to run
From the repository root: `(cd 19-final-project && python3 main.py)`

## Data format
expenses.txt: one positive whole number of cents per line, UTF-8.
The file is ignored by Git.

## Tests
Run: `(cd 19-final-project && python3 test_main.py)`
- Automated tests: OK
- Unknown option 9: "Unknown option"
- abc, 0, -5: "Invalid amount"
- Total after a restart: preserved

## Limitations
- No dates, categories or descriptions
- Expenses cannot be edited or deleted
- One user, console only

## History
- P01: Requirements and project plan: https://github.com/DreamByMoaz/Learn-python/commit/e6ffbd2fcd763391979b4e9d449b3fb8b3864150
- P02: Functions, a list and a menu: https://github.com/DreamByMoaz/Learn-python/commit/4c5892d8d6b974ea4b62cdf039fff814241661fe
- P03: Persistent data: https://github.com/DreamByMoaz/Learn-python/commit/d98b9f3a8551de940f249e72c51d56de3185b863
- P04: Validation and error handling: https://github.com/DreamByMoaz/Learn-python/commit/ee52ebd7075424ab00f3af7a59f628203bd95028
- P05: The integrated project and tests: https://github.com/DreamByMoaz/Learn-python/commit/d2dbecfb3adf09affb1d79131855f1b7ad77ef3e
- P06: see the repository's commit history
