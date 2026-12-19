# Number Guessing Game (Java)

**OIBSIP – Java Development – Task 2**

A console game where the computer picks a random number and the player guesses it with "Too High!" / "Too Low!" / "Correct!" hints.

## Features
- Random number generated each round (`java.util.Random`)
- Hints after every guess: **Too High! / Too Low! / Correct!**
- Attempt counter shown on every prompt
- Maximum attempts limit, with **"You Lost!"** and the number revealed
- **Play Again** (yes/no) after each round
- Score tracking: final summary like `Round 1 - guessed in 4 attempts`
- **Bonus – difficulty levels:** Easy (1–50, 10 attempts), Medium (1–100, 7), Hard (1–200, 5)
- Input validation: non-numeric or out-of-range guesses don't consume an attempt

## Run
```bash
javac NumberGuessingGame.java
java NumberGuessingGame
```
Requires JDK 11+.

## Concepts used
`Scanner`, `Random`, `while` loops, `if/else`, `enum` with fields, `ArrayList`, exception handling.

## Screenshots
Add your terminal screenshots here (`screenshots/` folder).
