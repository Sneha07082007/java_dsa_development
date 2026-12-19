package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Reverse a given integer (supporting positive, negative, and zero inputs).
 *
 * Logic / Approach:
 * - hasNextInt() se check karenge ki user ne valid integer hi enter kiya hai.
 * - originalNumber ko safe rakhne ke liye tempNumber copy banayenge.
 * - while (tempNumber != 0) loop mein tempNumber % 10 se last digit nikal kar
 *   reversedNumber = reversedNumber * 10 + rem mein add karenge.
 * - Loop ke baad originalNumber aur reversedNumber print karenge.
 *
 * Complexity:
 * - Time Complexity: O(d) (jahan d = number of digits)
 * - Space Complexity: O(1)
 */
public class P06_ReverseNumber {
    public static void main(String[] args){

        Scanner in= new Scanner(System.in);

        System.out.println("Enter the number : ");
        if (!in.hasNextInt()){
            System.out.println("please enter the valid integer .");
            in.close();
            return;
        }
        int originalNumber = in.nextInt();
        int tempNumber = in.nextInt();

        int reversedNumber = 0;
        while (tempNumber > 0){
            int rem = tempNumber % 10 ;
             reversedNumber = reversedNumber * 10 + rem ;
             tempNumber=tempNumber/10;
        }
        System.out.println("reverse of " + originalNumber + " is " + reversedNumber);
    }
}