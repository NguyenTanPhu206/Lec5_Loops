package Lec5_Loops;

import java.util.Scanner;

public class DrawanIsoscelesTrianglewithAsterisks10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the height of the triangle: ");
        int h = scanner.nextInt();

        for (int i = 1; i <= h; i++) {
            // Print leading spaces
            for (int j = 1; j <= h - i; j++) {
                System.out.print(" ");
            }

            // Print asterisks and spaces inside
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1 || i == h) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
