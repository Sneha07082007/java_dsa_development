package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Check whether a given 3-digit integer is an Armstrong Number.
 *
 * Logic / Approach:
 * - Negative numbers Armstrong nahi hote, isliye originalNumber < 0 par
 *   message print karke return kar denge.
 * - originalNumber ki copy temNumber par while loop chalakar har digit
 *   (rem = temNumber % 10) ke cube ka sum armstrongSum mein nikalenge.
 * - Loop ke baad originalNumber == armstrongSum compare karke result print karenge.
 *
 * Complexity:
 * - Time Complexity: O(d) (jahan d = number of digits)
 * - Space Complexity: O(1)
 */

public class P12_ArmstrongNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int originalNumber = in.nextInt();
        int temNumber = originalNumber;
        int armstrongSum = 0;
        if (originalNumber < 0) {
            System.out.println(originalNumber + " is not armstrong number . ");
            in.close();
            return;
        }

        while (temNumber > 0) {
            int rem = temNumber % 10;
            armstrongSum = armstrongSum + (rem * rem * rem);
            temNumber = temNumber / 10;
        }
        if (originalNumber == armstrongSum) {
            System.out.println( originalNumber + " is the armstrong Number . " );

        } else {
            System.out.println(originalNumber + " is not armstrong Number .");
        }
        in.close();
    }
}
