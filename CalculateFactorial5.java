package Lec5_Loops;

import java.util.Scanner;

public class CalculateFactorial5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a non-negative integer N: ");
        int N = scanner.nextInt();
        long factorial = 1;

        for (int i = 1; i <= N; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + N + " is: " + factorial);
    }
}
