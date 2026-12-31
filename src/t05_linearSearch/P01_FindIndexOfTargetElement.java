package t05_linearSearch;
/*
 * Problem: Find the index(es) of a target element in an array using Linear Search.
 *
 * Logic / Approach:
 * - hasNextInt() aur n <= 0 checks se valid array size verify karenge.
 * - Array elements aur target element input lenge.
 * - Arrays.toString(arr) se original array display karenge.
 * - Linear Search loop (0 se arr.length - 1) chalakar har match hone wale
 *   index ko print karenge aur found = true set karenge.
 * - Agar loop ke baad found false ho, toh "not found" message print karenge.
 *
 * Complexity:
 * - Time Complexity: O(n)
 * - Space Complexity: O(1)
 */
import java.util.Arrays;
import java.util.Scanner;

public class P01_FindIndexOfTargetElement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array :- ");

        if (!sc.hasNextInt()) {
            System.out.println("enter th valid number!");
            sc.close();
            return;
        }
        int n = sc.nextInt();
        if (n<=0){
            System.out.println("please enter the non-zero and non-negative number .");
            System.out.println("array size must be greater than zero .");
            sc.close();
            return;
        }
        int[] arr = new int[n];
        System.out.println("enter the array element:- ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("enter the target element :- ");
        if(!sc.hasNextInt()){
            System.out.println("please enter the valid number.");
            sc.close();
            return;

        }
        int target = sc.nextInt();

        System.out.println("array in proper syntax is :- ");
        System.out.println(Arrays.toString(arr));

        boolean isTarget=false;
        for (int i = 0; i < arr.length; i++) {
            if (target==arr[i]){
                System.out.println("the index of target element is " + i );
              isTarget  = true ;
            }
        }

        if (!isTarget){
            System.out.println("target element  not found in the array .");
        }
        sc.close();
    }
}
