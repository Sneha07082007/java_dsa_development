package t03_Function.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Check whether a given integer is a Palindrome Number using a method.
 *
 * Logic / Approach:
 * - Negative numbers Palindrome nahi hote, isliye num < 0 par false return karenge.
 * - num ki copy tempNumber par while loop chalakar digits ko reversedNumber
 *   mein reverse karenge taaki original num safe rahe.
 * - Loop ke baad num == reversedNumber compare karke boolean result return karenge.
 *
 * Complexity:
 * - Time Complexity: O(d) (jahan d = number of digits)
 * - Space Complexity: O(1)
 */

public class P01_IsPalindromeMethod {
    public static void main(String[] args){
        Scanner in =new Scanner(System.in);
        System.out.println("enter the number : ");
        int originalNumber = in.nextInt();

        System.out.println("Is palindrome : "+ Palindrome(originalNumber));
    }
    static boolean Palindrome(int num){
        if(num<0){
            System.out.println(" please enter the non-negative number ." );
                    return false;
        }
      int reversedNumber = 0;
        int tempNumber=num ;
      while(tempNumber>0) {
          int rem = tempNumber% 10;
          reversedNumber = reversedNumber * 10 + rem;
          tempNumber = tempNumber /10 ;
      }
        return num == reversedNumber;

    }
}
