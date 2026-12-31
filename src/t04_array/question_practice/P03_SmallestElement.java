package t04_array.question_practice;
/*
 * Problem: Find the Smallest Element in an Array
 *
 * Approach: Linear Search
 *
 * Explanation:
 * 1. Initialize min with the first element of the array.
 * 2. Traverse the array and compare each element with min.
 * 3. If the current element is smaller than min, update min.
 * 4. Return min after completing the traversal.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Example:
 * Input:  [1, 2, 3, 4, 5, 6, 7, 8, 9]
 * Output: 1
 */

public class P03_SmallestElement {
     public static void main(String[] args) {
         int[] num = { 1, 2,3,4,5,6,7,8,9};
         System.out.println("Smallest element in num array is " + smallestElement(num));

    }
    static int smallestElement(int[] arr){
         int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (min>arr[i]){
                min=arr[i];
            }

        }
        return min;
    }
}
