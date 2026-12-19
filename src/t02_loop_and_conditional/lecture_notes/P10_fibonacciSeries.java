package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Print the Fibonacci series up to N terms
 *
 * Logic / Approach:
 * - User se termCount input lenge aur check karenge ki number > 0 ho.
 * - Do variables firstTerm = 0 aur secondTerm = 1 se series start karenge.
 * - Loop mein current firstTerm print karke nextTerm = firstTerm + secondTerm
 *   calculate karenge aur terms ko aage shift karte jayenge.
 *
 * Complexity:
 * - Time Complexity: O(N)
 * - Space Complexity: O(1)
 */

public class P10_fibonacciSeries {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the nth number : ");
        int termCount = in.nextInt();
        int firstTerm = 0;
        int secondTerm = 1;
        if (termCount<=0){
            System.out.println("Please enter the positive number greater than 0 .");
        }
        else {
            System.out.print("The fibonacciSeries of " + termCount + " number is : ");
            for (int i = 1; i <= termCount; i++) {
                System.out.print(firstTerm + " ");
                int nextTerm = firstTerm + secondTerm;
                firstTerm = secondTerm;
                secondTerm = nextTerm;
            }
        }

    }
}
