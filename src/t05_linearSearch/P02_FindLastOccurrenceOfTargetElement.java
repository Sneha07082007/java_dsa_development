package t05_linearSearch;
/*
 * Problem: Find the last occurrence (index) of a target element in an array.
 *
 * Logic / Approach:
 * - hasNextInt() aur n <= 0 checks se valid array size verify karenge.
 * - lastIndexOccurrence ko -1 se initialize karenge.
 * - Pure array par loop chalakar har match par lastIndexOccurrence = i update karenge.
 * - Loop ke baad agar isTarget true ho tabhi index print karenge, warna "not found".
 *
 * Complexity:
 * - Time Complexity: O(n)
 * - Space Complexity: O(1)
 */
import java.util.Scanner;

public class P02_FindLastOccurrenceOfTargetElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:- ");
        if (!sc.hasNextInt()) {
            System.out.println("please enter the valid number!.");
            sc.close();
            return;
        }
        int n = sc.nextInt();
        if (n<=0){
            System.out.println(" the size of array must be greater than 0 .");
        }
        int[] arr = new int[n];
        System.out.println("enter the array element :- ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();

        }
        System.out.println("enter the target element :- ");
        if (!sc.hasNextInt()){
            System.out.println("enter valid number !. ");
            sc.close();
            return;
        }
        int lastIndexOccurrence =-1  ;
        boolean isTarget = false ;
        int target =sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (target==arr[i]){
                isTarget =true;
                 lastIndexOccurrence = i ;
            }

        }

        if (!isTarget){
            System.out.println("target element " +target+ " is not found in array . ");
        }else {
            System.out.println("the index of last occurrence of target element is " +lastIndexOccurrence );
        }
        sc.close();
    }
}
