package t05_linearSearch;
import java.util.Arrays ;
import java.util.Scanner;
/*
 * Problem: Find the first occurrence (index) of a target element in an array.
 *
 * Logic / Approach:
 * - hasNextInt() aur n <= 0 checks se valid array size verify karenge.
 * - firstIndexOccurrence ko -1 aur isTarget ko false initialize karenge.
 * - Array par loop chalakar jaise hi target match ho, firstIndexOccurrence = i
 *   set karke break kar denge (taaki sirf pehla index mile).
 * - Loop khatam hone ke baad if (!isTarget) / else se result print karenge.
 *
 * Complexity:
 * - Time Complexity: O(n)
 * - Space Complexity: O(1)
 */
public class P03_FindFirstOccurrenceOfTargetElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:- ");
        if (!sc.hasNextInt()) {
            System.out.println("please enter the valid number!.");
            sc.close();
            return;
        }
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println(" the size of array must be greater than 0 .");
            sc.close();
            return;
        }
        int[] arr = new int[n];
        System.out.println("enter the array element :- ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();

        }
        System.out.println("enter the target element :- ");
        if (!sc.hasNextInt()) {
            System.out.println("enter valid number !. ");
            sc.close();
            return;
        }
        int firstIndexOccurrence = -1;
        boolean isTarget = false;
        int target = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (target == arr[i]) {
                isTarget = true;
                firstIndexOccurrence = i;
                break;
            }

        }
        if (!isTarget) {
            System.out.println("target element is not found in array.");
        } else {
            System.out.println(" The index of first occurrence of target element is " + firstIndexOccurrence);
        }
        sc.close();
    }

}
