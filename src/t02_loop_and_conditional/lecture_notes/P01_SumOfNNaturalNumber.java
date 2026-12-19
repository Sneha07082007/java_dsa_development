package t02_loop_and_conditional.lecture_notes;


import java.util.Scanner;
/*
 * Problem: Calculate the sum of the first N natural numbers.
 *
 * Logic / Approach:
 * - hasNextInt() se valid integer input verify karenge.
 * - Natural numbers 1 se shuru hote hain, isliye num <= 0 par validation message
 *   print karke return kar denge.
 * - Integer overflow se bachne ke liye long sum = 0 lenge aur 1 se num tak
 *   for loop chalakar sum += i calculate karenge.
 *
 * Complexity:
 * - Time Complexity: O(N) (Formula (long) num * (num + 1) / 2 se O(1) bhi ho sakti hai)
 * - Space Complexity: O(1)
 */

public class P01_SumOfNNaturalNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter the natural number : ");
        if (!in.hasNextInt()) {
            System.out.println("invalid input! please enter a valid integer .  ");
            in.close();
            return;
        }
        int num = in.nextInt();
        if (num <= 0) {
            System.out.println(" is not a natural number! please enter a positive integer >=1.");
            in.close();
            return;
        }
        long sum = 0;

        for (int i = 1; i <= num; i++) {
            sum = sum + i;

        }
        System.out.print("the sum of first" + num + " natural number is : " + sum);
        in.close();
    }

}
