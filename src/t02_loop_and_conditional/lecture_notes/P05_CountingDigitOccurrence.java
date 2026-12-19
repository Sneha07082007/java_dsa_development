package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Count how many times a target digit (0-9) occurs in a given integer.
 *
 * Logic / Approach:
 * - hasNextLong() aur hasNextInt() se valid numeric inputs verify karenge.
 * - Check karenge ki targetDigit 0 se 9 ke beech hi ho.
 * - Agar originalNumber == 0 aur targetDigit == 0 ho, toh count = 1 hoga.
 * - Math.abs(originalNumber) par while loop chalakar har lastDigit ko
 *   targetDigit se compare karenge aur match milne par count++ karenge.
 *
 * Complexity:
 * - Time Complexity: O(d) (jahan d = number of digits)
 * - Space Complexity: O(1)
 */
public class P05_CountingDigitOccurrence {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the  non- negative integer number : ");

        if(!in.hasNextLong()){
            System.out.print("Please enter the valid number and avoid the character.");
            in.close();
            return;
        }
        long originalNumber = in.nextLong();
        long tempNumber = originalNumber;
        System.out.println(" Enter a target digit(0-9) : ");
        if (!in.hasNextLong()){
            System.out.println(" invalid digit! please enter a number between  0 to 9 ");
            in.close();
            return;
        }

        long targetDigit = in.nextLong();
        if (targetDigit<0 || targetDigit>9){
            System.out.println(" invalid digit ! please enter the single digit . ");

        }

        int count = 0;

        while (tempNumber >0){
            long lastDigit = tempNumber % 10 ;
            tempNumber = tempNumber /10;
            if (targetDigit==lastDigit){
                count++;
            }

        }
        if (count==0){
            System.out.println(" Target Digit " + targetDigit + " is not found in "+ originalNumber + " . ");
        }
        else {
            System.out.println("Target Digit " + targetDigit +" occurs " + count + " Time's in "+ originalNumber + " . ");
        }
        in.close();
    }
}
