import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;
        int choice;

        System.out.println("================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("================================");

        do {

            int number = (int) (Math.random() * 100) + 1;
            int guess = 0;
            int attempts = 0;

            System.out.println("\nGuess a number between 1 and 100.");
            System.out.println("You have 5 attempts to find it.");

            while (guess != number && attempts < 5) {

                System.out.print("\nEnter your guess: ");
                guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue;
                }

                attempts++;

                if (guess == number) {

                    System.out.println("Congratulations! Correct guess!");
                    score++;

                } else if (guess < number) {

                    System.out.println("Too low! Try a higher number.");

                } else {

                    System.out.println("Too high! Try a lower number.");

                }

                System.out.println("Attempts used: " + attempts);
                System.out.println("Attempts remaining: " + (5 - attempts));
            }

            if (guess != number) {

                System.out.println("\nSorry! You have used all 5 attempts.");
                System.out.println("The correct number was: " + number);

            }

            System.out.println("\nYour current score: " + score);

            System.out.println("\nDo you want to play again?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            while (choice != 1 && choice != 2) {
                System.out.print("Invalid choice. Enter 1 or 2: ");
                choice = sc.nextInt();
            }

        } while (choice == 1);
        System.out.println("\n================================");
        System.out.println("          GAME OVER");
        System.out.println("================================");
        System.out.println("Your final score: " + score);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}


