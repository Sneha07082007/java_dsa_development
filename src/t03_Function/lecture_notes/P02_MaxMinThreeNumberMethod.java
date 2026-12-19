package t03_Function.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Find the maximum and minimum among three given integers using methods.
 *
 * Logic / Approach:
 * - findMax(num1, num2, num3): Nested if-else se pehle num1 aur num2 mein se
 *   bada number nikal kar num3 se compare karenge aur maximum return karenge.
 * - findMin(num1, num2, num3): Nested if-else se pehle num1 aur num2 mein se
 *   chhota number nikal kar num3 se compare karenge aur minimum return karenge.
 *
 * Complexity:
 * - Time Complexity: O(1)
 * - Space Complexity: O(1)
 */

public class P02_MaxMinThreeNumberMethod {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the three number: ");
        int num1 = in.nextInt();
        int num2 = in.nextInt();
        int num3 = in.nextInt();
        System.out.println("Maximum : " + FindMax(num1, num2, num3));
        System.out.println("Minimum : " + FindMin(num1, num2, num3));
        in.close();
    }

    static int FindMax(int num1, int num2, int num3) {
        int max = 0;
        if (num1 > num2) {
            max = num1;
            if (num1 < num3) {
                max = num3;
            }
        } else {
            max = num2;
            if (num2 < num3) {
                max = num3;
            }
        }
        return max;
    }

    static int FindMin(int num1, int num2, int num3) {
        int min = 0;
        if (num1 > num2) {
            min = num2;
            if (num2 > num3) {
                min = num3;
            }
        } else {
            min = num1;
            if (num1 > num3) {
                min = num3;
            }
        }

        return min;
    }
}
