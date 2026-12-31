package t04_array.question_practice;
/*
 * Problem: Find and print duplicate elements in an array.
 *
 * Logic / Approach:
 * - Outer loop (j) aur inner loop (i = j + 1) se har pair ko compare karenge.
 * - Agar arr[j] == arr[i] ho, toh duplicate print karke found = true set karenge.
 * - break lagane se ek hi match milne par inner loop ruk jayega.
 *
 * Complexity:
 * - Time Complexity: O(n^2)
 * - Space Complexity: O(1)
 */
import java.util.Scanner;

public class P11_FindDuplicateElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array :-");
        int n = sc.nextInt();
        if (!sc.hasNextInt()) {
            System.out.println("enter the valid  number");
            sc.close();
            return;
        }
        if (n <= 0) {
            System.out.println(" please enter the non-negative number");
            sc.close();
            return;
        }
        int[] arr = new int[n];
        System.out.println("enter the element of array :- ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }
        boolean found = false ;
        System.out.println("the duplicate element is :- ");
        for (int j = 0; j < arr.length; j++) {
            for (int i = j + 1; i < arr.length; i++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[j]);
                    found=true;
                    break;
                }

            }

        }
        if(!found){
            System.out.println("no any duplicate element is present");
        }
        sc.close();
    }
}
