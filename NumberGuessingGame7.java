package Lec5_Loops;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int secretNumber = rand.nextInt(100) + 1;
        int guess;

        do {
            System.out.print("Enter your guess (1–100): ");
            guess = scanner.nextInt();

            if (guess > secretNumber) {
                System.out.println("Your number is higher than the secret number.");
            } else if (guess < secretNumber) {
                System.out.println("Your number is lower than the secret number.");
            } else {
                System.out.println("🎉 Congratulations! You guessed correctly!");
            }
        } while (guess != secretNumber);
    }
}
