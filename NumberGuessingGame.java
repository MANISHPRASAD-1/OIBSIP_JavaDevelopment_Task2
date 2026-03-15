
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        int rounds = 3;

        for (int r = 1; r <= rounds; r++) {

            int number = rand.nextInt(100) + 1;
            int attempts = 5;
            boolean guessed = false;

            System.out.println("Round " + r);
            System.out.println("Guess the number between 1 and 100");

            for (int i = 1; i <= attempts; i++) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Correct! You guessed the number.");
                    score += (attempts - i + 1) * 10;
                    guessed = true;
                    break;
                } 
                else if (guess < number) {
                    System.out.println("Too low! Try again.");
                } 
                else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessed) {
                System.out.println("You lost! The number was: " + number);
            }

            System.out.println("---------------------------");
        }

        System.out.println("Game Over!");
        System.out.println("Your final score: " + score);

        sc.close();
    }
}
