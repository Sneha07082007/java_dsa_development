package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Check whether a given integer is a Palindrome Number.
 *
 * Logic / Approach:
 * - Negative numbers Palindrome nahi hote, isliye originalNumber < 0 par
 *   message print karke return kar denge.
 * - originalNumber ki copy temNumber par while loop chalakar digits ko
 *   reversedNumber mein reverse karenge.
 * - Loop ke baad originalNumber == reversedNumber compare karke result print karenge.
 *
 * Complexity:
 * - Time Complexity: O(d) (jahan d = number of digits)
 * - Space Complexity: O(1)
 */
public class P11_palindromeNumber {
     public static void main(String[] args){
         Scanner in = new Scanner(System.in);
         System.out.println(" Enter the number : ");
         int originalNumber = in.nextInt();

         if (originalNumber<0){
             System.out.println(originalNumber + " is not a palindrome Number . ");
             in.close();
             return;
         }
         else {
             int reversedNumber =0;
             int temNumber = originalNumber;
             while(temNumber >0) {
                 int rem = temNumber % 10;
                 reversedNumber = reversedNumber * 10 + rem;
                 temNumber = temNumber/10;
             }
             if (originalNumber==reversedNumber){
                 System.out.println( originalNumber +" is a palindrome Number");
             }
             else {
                 System.out.println( originalNumber +" is not a palindrome Number");
             }
         }
         in.close();
     }

}
