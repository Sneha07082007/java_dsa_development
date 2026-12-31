package t04_array.question_practice;
/*
 * =====================================================
 * Program Title : Count Even and Odd Numbers in Array
 *
 * Problem Statement:
 * Write a Java program to count the total number of
 * even and odd elements present in an array.
 * Take array size and elements from the user.
 *
 * Logic / Approach:
 * 1. Take array size from the user.
 * 2. Create an integer array.
 * 3. Take array elements using Scanner.
 * 4. Initialize evenCount = 0 and oddCount = 0.
 * 5. Traverse the array using a for loop.
 * 6. Check arr[i] % 2 == 0.
 * 7. If true, increment evenCount.
 * 8. Otherwise, increment oddCount.
 * 9. Print both counts.
 *
 * Time Complexity  : O(n)
 * Space Complexity : O(n)
 *
 * Example:
 * Input  : {10, 15, 20, 25, 30}
 * Output : Even Count = 3
 *          Odd Count  = 2
 *
 * =====================================================
 */
import java.util.Scanner;

public class P09_CountEvenAndOddNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the array element: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int evencount = 0;
        int oddcount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evencount++;
            } else {
                oddcount++;
            }
        }
        System.out.println("the even  and odd digits count of array is " + evencount +" and " + oddcount);
    }
}
