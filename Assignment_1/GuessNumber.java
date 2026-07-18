import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int secretNumber = 27;
        int attempts = 5;

        for (int i = 0; i < attempts; i++) {
            System.out.print("Guess the number: ");
            int guess = scanner.nextInt();

            if (guess == secretNumber) {
                System.out.println("Congratulations! You guessed it.");
                break;
            } else if (guess < secretNumber) {
                System.out.println("Too Low");
            } else {
                System.out.println("Too High");
            }

            if (i == attempts - 1) {
                System.out.println("Better Luck Next Time!");
            }
        }

        scanner.close();
    }
}