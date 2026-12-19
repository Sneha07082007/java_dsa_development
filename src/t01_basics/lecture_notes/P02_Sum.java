package t01_basics.lecture_notes;
import java.util.Scanner ;
/*
 * Problem: Sum of Two Numbers
 * Topic: Basics (Lecture Notes)
 *
 * Key Logic:
 * - Scanner class ka use karke user se do integers (num1 aur num2) input liye gaye hain.
 * - Dono numbers ko '+' operator se add karke result 'Sum' variable mein store kiya gaya hai.
 * - Output ko System.out.print() ke through display kiya gaya hai.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class P02_Sum {
   public static void main(String[] args){
       Scanner in = new Scanner(System.in);
       System.out.print("Enter the first no: ");
       int  num1 = in.nextInt();
       System.out.print("Enter the second no: ");
       int num2 = in.nextInt();

       int Sum =num1 + num2 ;
       System.out.print("Sum : " + Sum );

   }

}
