package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Check whether a given year is a Leap Year.
 *
 * Logic / Approach:
 * - Year <= 0 valid calendar year nahi hota, isliye pehle hi check karke return karenge.
 * - Koi year Leap Year tab hota hai jab:
 *   1) Woh 4 se divisible ho aur 100 se divisible na ho, YA
 *   2) Woh 400 se divisible ho (century leap years jaise 2000, 2400).
 *
 * Complexity:
 * - Time Complexity: O(1)
 * - Space Complexity: O(1)
 */
public class P07_LeapYearCheck {
    public static  void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the valid year : ");
        int Year = in.nextInt();

        if (Year <=0){
            System.out.println("please enter the non - negative year");
            in.close();
            return;
        }

            if (Year%400==0 || (Year%4==0 && Year %100 != 0)){
                System.out.println( Year + " is a leap year. ");
            }

        else {
            System.out.println( Year + " is not a leap year. ");
        }
    }
}
