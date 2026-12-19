package t01_basics.lecture_notes;
import java.util.Scanner;
/*
 * Problem: Check Whether a Number is Even or Odd
 * Topic: Basics
 *
 * Key Logic:
 * - Scanner class ka use karke user se ek integer (num) input liya gaya hai.
 * - Modulo operator (%) se remainder check kiya jata hai:
 *   - Agar num % 2 == 0 hai, toh number even hai.
 *   - Nahi toh number odd hai.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */
public class P03_CheckEvenOdd {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in) ;
        System.out.print("Enter the no.: ");
        int num=in.nextInt();

        if(num%2==0){
            System.out.print(num +" is a even number");
        }
        else{
            System.out.print( num +" is a odd number");
        }
    }
}

