package t04_array.question_practice;
/*
 * Problem: Find the missing number from 1 to N in an array of size n (where N = n + 1).
 *
 * Logic / Approach:
 * - hasNextInt() aur n <= 0 checks se valid array size verify karenge.
 * - Kyunki 1 number missing hai, total range N = n + 1 hogi.
 * - Expected sum formula se nikalenge: total = (long) N * (N + 1) / 2
 *   (long cast se integer overflow avoid hoga).
 * - Loop se array ke actual elements ka sum calculate karenge.
 * - missingNumber = total - sum se missing number find karenge.
 *
 * Complexity:
 * - Time Complexity: O(n)
 * - Space Complexity: O(1)
 */
import java.util.Arrays;
import java.util.Scanner;

public class P13_FindMissingNumberFrom1toN {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:- ");
        if (!sc.hasNextInt()){
            System.out.println("please enter the valid number!");
            sc.close();
            return;
        }
        int n = sc.nextInt();
        if (n<=0){
            System.out.println("size of array is greater than 0!");
            sc.close();
            return;
        }
        int[] arr = new int[n] ;
        System.out.println("enter the element of array:- ");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        long missingNumber=0;
        long sum = 0 ;
        int N = n+1 ;
        long total= (long) N *(N+1)/2;

        for (int i = 0; i < n; i++) {
            sum+=arr[i];
        }

        missingNumber = total-sum ;
        System.out.println("the actual array sum is " + sum);
        System.out.println("the expected sum ( 1 to "+ N+ " is ) " + total);
        System.out.println("the missing number is " + missingNumber);
        sc.close();
    }
}
