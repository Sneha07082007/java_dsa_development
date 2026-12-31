package t04_array.question_practice;
/*
 * =====================================================
 * Program Title : Search Element in Array
 * Problem Name  : Linear Search in an Array
 *
 * Problem Statement:
 * Write a Java program to search for a given target
 * element in an array and print its index if found.
 *
 * Logic / Approach:
 * 1. Take array size from the user.
 * 2. Take array elements using Scanner.
 * 3. Take the target element from the user.
 * 4. Traverse the array using a for loop.
 * 5. Compare each element with the target.
 * 6. If target == arr[i], print its index.
 * 7. If the target is not found, print not found.
 *
 * Time Complexity:
 * Best Case    : O(1)
 * Average Case : O(n)
 * Worst Case   : O(n)
 *
 * Space Complexity : O(n) including input array.
 * Auxiliary Space  : O(1).
 *
 * Example:
 * Input  : {11, 22, 33, 44, 55}
 * Target : 33
 * Output : Target found at index 2.
 *
 * =====================================================
 */
import java.util.Scanner;

public class P10_SearchElementInArray {
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter the element :- ");
        for (int i = 0; i < n; i++) {
            arr[i] =sc.nextInt();
        }
        System.out.println("enter the target element for searching in array :- ");

        int target= sc.nextInt();
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            int element = arr[i];
            if (target == element) {
                System.out.println("Target Element is found and index is "+ i );
                found = true;
                break;
            }
        }
        if (!found){
            System.out.println("target element is not found");
        }
        sc.close();
    }
}
