import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * OIBSIP - Java Development - Task 2: Number Guessing Game
 * Console game: guess the computer's random number with Higher/Lower hints.
 * Includes difficulty levels (bonus), attempt counter, play-again and score tracking.
 */
public class NumberGuessingGame {

    private static final Scanner SC = new Scanner(System.in);
    private static final Random RND = new Random();

    /** Difficulty settings: upper bound of range and max attempts. */
    private enum Difficulty {
        EASY(50, 10), MEDIUM(100, 7), HARD(200, 5);

        final int max;
        final int attempts;

        Difficulty(int max, int attempts) {
            this.max = max;
            this.attempts = attempts;
        }
    }

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("     WELCOME TO THE NUMBER GAME      ");
        System.out.println("=====================================");

        List<String> summary = new ArrayList<>();
        int round = 0;
        int wins = 0;
        boolean again = true;

        while (again) {
            round++;
            Difficulty d = chooseDifficulty();
            int secret = RND.nextInt(d.max) + 1;
            System.out.printf("%nRound %d: I'm thinking of a number between 1 and %d. You have %d attempts.%n",
                    round, d.max, d.attempts);

            int used = 0;
            boolean won = false;
            while (used < d.attempts) {
                System.out.printf("Attempt %d/%d - Enter your guess: ", used + 1, d.attempts);
                int guess = readInt(1, d.max);
                used++;
                if (guess == secret) {
                    System.out.println("Correct! You got it in " + used + " attempt(s).");
                    won = true;
                    break;
                } else if (guess > secret) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }
            }

            if (won) {
                wins++;
                summary.add("Round " + round + " - guessed in " + used + " attempts");
            } else {
                System.out.println("You Lost! The number was " + secret + ".");
                summary.add("Round " + round + " - lost (number was " + secret + ")");
            }

            System.out.print("\nPlay again? (yes/no): ");
            again = readYesNo();
        }

        System.out.println("\n========== GAME SUMMARY ==========");
        summary.forEach(System.out::println);
        System.out.printf("Rounds played: %d | Won: %d | Lost: %d%n", round, wins, round - wins);
        System.out.println("Thanks for playing!");
    }

    private static Difficulty chooseDifficulty() {
        System.out.println("\nChoose difficulty:");
        System.out.println("  1. Easy   (1-50,  10 attempts)");
        System.out.println("  2. Medium (1-100,  7 attempts)");
        System.out.println("  3. Hard   (1-200,  5 attempts)");
        System.out.print("Your choice: ");
        int c = readInt(1, 3);
        return Difficulty.values()[c - 1];
    }

    /** Reads an integer within [min, max], re-prompting on invalid input. */
    private static int readInt(int min, int max) {
        while (true) {
            if (!SC.hasNextLine()) {
                System.out.println("\nNo more input. Exiting.");
                System.exit(0);
            }
            String line = SC.nextLine().trim();
            try {
                int v = Integer.parseInt(line);
                if (v >= min && v <= max) return v;
                System.out.printf("Please enter a number between %d and %d: ", min, max);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a whole number: ");
            }
        }
    }

    private static boolean readYesNo() {
        while (true) {
            if (!SC.hasNextLine()) return false;
            String s = SC.nextLine().trim().toLowerCase();
            if (s.equals("yes") || s.equals("y")) return true;
            if (s.equals("no") || s.equals("n")) return false;
            System.out.print("Please type yes or no: ");
        }
    }
}
