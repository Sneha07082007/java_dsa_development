package t04_array.question_practice;
/*
 * Problem: Find the Largest Element in an Array
 *
 * Approach: Linear Search
 *
 * Explanation:
 * 1. Initialize max with the first element of the array.
 * 2. Traverse the array and compare each element with max.
 * 3. If the current element is greater than max, update max.
 * 4. Return max after completing the traversal.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Example:
 * Input:  [1, 3, 4, 2, 6, 5, 7]
 * Output: 7
 */

public class P04_LargestElement {
    public static void main (String[] args){
        int[] num= {1,3,4,2,6,5,7};
        System.out.println("Largest number of num array is " + largestElement(num));

    }
    static int largestElement(int[] arr){
        int max = arr[0];
        for (int j : arr) {
            if (max < j) {
                max = j;
            }
        }
        return max;
    }
}
