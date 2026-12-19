package t02_loop_and_conditional.lecture_notes;
import java.util.Scanner;
/*
 * Problem: Count the number of even and odd digits in a given integer.
 *
 * Logic / Approach:
 * - Agar originalNumber == 0 ho, toh 0 ek even digit hai (even = 1, odd = 0).
 * - originalNumber ki absolute copy temNumber par while loop chalayenge.
 * - Har digit (rem = temNumber % 10) check karenge: rem % 2 == 0 par
 *   evenDigitCount++ karenge, warna oddDigitCount++ karenge.
 *
 * Complexity:
 * - Time Complexity: O(d) (jahan d = number of digits)
 * - Space Complexity: O(1)
 */
public class P16_CountEvenOddDigit {
    public static  void main (String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the number : ");
        int originalNumber= in.nextInt();
        if(originalNumber==0){
            System.out.println("even digit count in 0 is 1 and odd digit count in 0 is 0 .");
            in.close();
            return;
        }

        int temNumber = Math.abs(originalNumber);
        int evenDigitCount =0;
        int oddDigitCount =0;
        while(temNumber>0){
         int   rem = temNumber%10 ;
         if(rem%2==0){
             evenDigitCount++;
         }
         else{
             oddDigitCount++;
         }
         temNumber=temNumber/10;
        }
        System.out.println("Even Digits Count in "+originalNumber + " : " + evenDigitCount);
        System.out.println("Odd Digits Count in "+ originalNumber + " : "+ oddDigitCount);
        in.close();
    }
}
