package Lec5_Loops;

import java.util.Scanner;

public class CalculatetheSumofNumbersfrom1toN1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer N: ");
        int N = scanner.nextInt();
        int sum = 0;

        for (int i = 1; i <= N; i++) {
            sum += i;
        }

        System.out.println("The sum of numbers from 1 to " + N + " is: " + sum);
    }
}
