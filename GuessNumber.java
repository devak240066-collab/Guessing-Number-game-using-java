import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Random rnd = new Random();
        int secret = rnd.nextInt(100) + 1; // 1..100
        Scanner in = new Scanner(System.in);
        System.out.println("Welcome to Guess the Number! I'm thinking of a number between 1 and 100.");
        int attempts = 0;

        while (true) {
            System.out.print("Enter your guess: ");
            if (!in.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                in.next(); // discard
                continue;
            }
            int guess = in.nextInt();
            attempts++;
            if (guess < secret) {
                System.out.println("Too low.");
            } else if (guess > secret) {
                System.out.println("Too high.");
            } else {
                System.out.println("Correct! You got it in " + attempts + " attempts.");
                break;
            }
        }

        in.close();
    }
}
