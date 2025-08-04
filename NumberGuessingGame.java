import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int roundsWon = 0;
        int totalRounds = 0;

        System.out.println(" Welcome to the Number Guessing Game!");

        boolean playAgain = true;

        while (playAgain) {
            int numberToGuess = (int)(Math.random() * 100) + 1; // 1 to 100
            int attempts = 0;
            int maxAttempts = 7;
            boolean isCorrect = false;

            System.out.println("\nI have picked a number between 1 and 100.");
            System.out.println("Can you guess it in " + maxAttempts + " attempts?");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess;

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number!");
                    sc.next(); // invalid input skip
                    continue;
                }

                userGuess = sc.nextInt();
                attempts++;

                if (userGuess == numberToGuess) {
                    System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                    isCorrect = true;
                    roundsWon++;
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println(" Too low!");
                } else {
                    System.out.println(" Too high!");
                }
            }

            if (!isCorrect) {
                System.out.println("You've used all " + maxAttempts + " attempts.");
                System.out.println("The correct number was: " + numberToGuess);
            }

            totalRounds++;

            System.out.print("\nDo you want to play again? (yes/no): ");
            sc.nextLine(); // consume newline
            String choice = sc.nextLine().trim().toLowerCase();

            playAgain = choice.equals("yes") || choice.equals("y");
        }

        System.out.println("\nGame Over!");
        System.out.println("Total Rounds Played: " + totalRounds);
        System.out.println("Rounds Won: " + roundsWon);
        sc.close();
    }
}
