package t04_array.question_practice;
import java.util.Arrays;
import java.util.Scanner;

/*
 * Problem: Remove duplicate elements from an array and display unique elements
 *          (preserving the last occurrence order).
 *
 * Logic / Approach:
 * - hasNextInt() aur n <= 0 checks se valid array size verify karenge.
 * - Arrays.toString(arr) se original array print karenge.
 * - Outer loop (i) aur inner loop (j = i + 1) se check karenge ki arr[i] aage
 *   kahin repeat ho raha hai ya nahi.
 * - Inner loop ke baad agar isDuplicate false rahe, toh arr[i] print karenge.
 *
 * Complexity:
 * - Time Complexity: O(n^2)
 * - Space Complexity: O(1)
 */
public class P12_RemoveDuplicate {
    public static void main(String[] args) {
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
        System.out.println("array before remove all duplicate number ");
        System.out.println(Arrays.toString(arr));
        System.out.println(" Array after remove  all duplicate number:- ");

        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }

            }
            if (!isDuplicate) {
                System.out.println(arr[i]);
            }

        }
        sc.close();

    }
}
