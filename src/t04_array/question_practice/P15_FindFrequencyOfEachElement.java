package t04_array.question_practice;
import java.util.Arrays;
import java.util.Scanner;
/*
 * Problem: Find the frequency (count) of each unique element in an array.
 *
 * Logic / Approach:
 * - hasNextInt() aur n <= 0 checks se valid array size verify karenge.
 * - Arrays.toString(arr) se original array aur initial boolean[] visited
 *   array print karenge.
 * - Outer loop (i) mein agar visited[i] true ho toh continue (skip) karenge.
 * - Warna count = 1 se start karke inner loop (j = i + 1) mein matches dhundenge;
 *   match milne par count++ aur visited[j] = true mark karenge.
 * - Har unique element ki frequency print karne ke baad final visited array
 *   display karenge.
 *
 * Complexity:
 * - Time Complexity: O(n^2)
 * - Space Complexity: O(n) (visited array ke liye)
 */
public class P15_FindFrequencyOfEachElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:- ");
        if (!sc.hasNextInt()) {
            System.out.println("please enter the valid number!");
            sc.close();
            return;
        }
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("size of array is greater than 0!");
            sc.close();
            return;
        }
        int[] arr = new int[n];
        System.out.println("enter the element of array:- ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("array:- "+ Arrays.toString(arr));
        boolean[] visited = new boolean[n];
        System.out.println("visited  checks before find Frequency:- " +Arrays.toString(visited));

        for (int i = 0; i < arr.length; i++) {
            if(visited[i]){
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j]=true ;
                }
            }
            System.out.println("the frequency of element " + arr[i] + " is " + count);

        }
        System.out.println("visited after find frequency:- "+ Arrays.toString(visited));
        sc.close();
    }

}
