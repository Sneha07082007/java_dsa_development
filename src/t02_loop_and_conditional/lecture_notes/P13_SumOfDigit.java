package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Calculate the sum of digits of a given integer.
 *
 * Logic / Approach:
 * - originalNumber ko safe rakhne ke liye temNumber copy banayenge.
 * - Agar temNumber negative ho, toh usko positive (-temNumber) banayenge.
 * - while loop mein temNumber % 10 se har digit nikal kar digitSum mein
 *   jodenge aur temNumber / 10 se number chhota karte jayenge.
 *
 * Complexity:
 * - Time Complexity: O(d) (jahan d = number of digits)
 * - Space Complexity: O(1)
 */
public class P13_SumOfDigit {

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the number : ");
        int originalNumber = in.nextInt();
        int temNumber= originalNumber;
        if (temNumber<0){
            temNumber= -temNumber;
        }
        int digitSum=0;
        while(temNumber >0){
            int rem = temNumber% 10;
            digitSum = digitSum+ rem;
            temNumber=temNumber/10;
        }
        System.out.println("Digit Sum of "+ originalNumber + " is "+ digitSum);


    }
}
