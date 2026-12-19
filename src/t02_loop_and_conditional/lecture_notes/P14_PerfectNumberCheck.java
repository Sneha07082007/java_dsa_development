package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Check whether a given integer is a Perfect Number.
 *
 * Logic / Approach:
 * - Numbers <= 1 (0, 1, aur negative numbers) Perfect Number nahi hote.
 * - 1 se lekar originalNumber / 2 tak loop chalakar sabhi proper divisors
 *   (factors) ka sum factorSum mein calculate karenge.
 * - Loop ke baad agar originalNumber == factorSum ho, toh woh Perfect Number hai.
 *
 * Complexity:
 * - Time Complexity: O(N)
 * - Space Complexity: O(1)
 */

public class P14_PerfectNumberCheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the number : ");
        int originalNumber = in.nextInt();

        if (originalNumber <= 1) {
            System.out.println(originalNumber + " is not perfect number .");
            in.close();
            return;
        }
        int factorSum = 0;
        for (int i = 1; i <= originalNumber / 2; i++) {
            if (originalNumber % i == 0) {
                factorSum = factorSum + i;
            }
        }
        if (originalNumber == factorSum) {
            System.out.println(originalNumber + " is a perfect number. ");
        } else {
            System.out.println(originalNumber + " is not perfect number .");
        }
        in.close();
    }
}
