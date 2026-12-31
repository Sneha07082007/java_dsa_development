package t04_array.question_practice;
/*
 * Problem Name: Find the Second Largest Element in an Array
 *
 * Approach: Linear Search (Single Traversal)
 *
 * Logic:
 * Maintain two variables: largest and secondLargest.
 * Update them while traversing the array.
 *
 * Explanation:
 * 1. Initialize both variables with Integer.MIN_VALUE.
 * 2. Traverse the array using a for-each loop.
 * 3. If the current element is greater than largest:
 *    - Assign largest to secondLargest.
 *    - Update largest with the current element.
 * 4. Otherwise, check if the current element is greater than
 *    secondLargest and not equal to largest.
 * 5. Update secondLargest if the condition is satisfied.
 * 6. Return the second-largest distinct element.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Example:
 * Input:  [1, 2, 4, 5, 6, 7, 18, 9]
 * Output: 9
 *
 * Note: Finds the second-largest distinct element.
 */

public class P06_SecondLargestElement {
    public static void main(String[] args) {
        int[] num = {1, 20, 4, 5, 6, 7, 18, 9};
        System.out.println("The second largest element of num array " + secondLargestElement(num));
    }

    static int secondLargestElement(int[] arr) {
        int largestelement = Integer.MIN_VALUE;
        int secondlargestelement = Integer.MIN_VALUE;
        for (int j : arr) {
            if (largestelement < j) {
                secondlargestelement = largestelement;
                largestelement = j;
            } else if (j > secondlargestelement && j!= largestelement) {
                secondlargestelement = j;

            }
        }
        return secondlargestelement;
    }

}
