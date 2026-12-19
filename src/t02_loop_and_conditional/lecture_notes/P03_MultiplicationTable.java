package t02_loop_and_conditional.lecture_notes;
import  java.util.Scanner;
/*
 * Problem: Print the multiplication table (from 1 to 10) for a given integer.
 *
 * Logic / Approach:
 * - hasNextInt() se check karenge ki user ne valid integer enter kiya hai.
 * - 1 se 10 tak for loop chalakar har step par n * i calculate karenge
 *   aur formatted table (n x i = product) print karenge.
 *
 * Complexity:
 * - Time Complexity: O(1) (fixed 10 iterations)
 * - Space Complexity: O(1)
 */
public class P03_MultiplicationTable {
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
         System.out.print("Enter table for n number : ");
        int n=in.nextInt();
        if (n<0){
            System.out.println("please enter the non- negative number : ");
            in.close();
            return;
        }
        System.out.println(" Multiplication Table of " + n + " number :- ");

        for (int i = 1; i <=10; i++) {

            int multiplication =n*i;
            System.out.println( n + " x " + i +" = " +multiplication);

        }
    }
}
