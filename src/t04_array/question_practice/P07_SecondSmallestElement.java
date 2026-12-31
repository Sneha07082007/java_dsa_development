package t04_array.question_practice;
/*
 * Problem Name: Find the SecondSmallest Element in an Array
 *
 * Approach: Linear Search (Single Traversal)
 *
 * Logic:
 * Maintain two variables: smallest and secondSmallest.
 * Update them while traversing the array.
 *
 * Explanation:
 * 1. Initialize smallest and secondSmallest with Integer.MAX_VALUE.
 * 2. Traverse the array using a loop.
 * 3. If the current element is smaller than smallest:
 *    - Assign smallest to secondSmallest.
 *    - Update smallest with the current element.
 * 4. Otherwise, check if the current element is smaller than
 *    secondSmallest and different from smallest.
 * 5. Update secondSmallest if the condition is satisfied.
 * 6. Return the second-smallest distinct element.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Example:
 * Input:  [1, 20, 4, 5, 6, 7, 18, 9]
 * Output: 4
 *
 * Note: Finds the second-smallest distinct element.
 */
public class P07_SecondSmallestElement {
    public static void main(String[] args) {
        int[] num = {1, 20, 4, 5, 6, 7, 18, 9};
        System.out.println("The second smallest element of num array " + secondSmallestElement(num));
    }

    static int secondSmallestElement(int[] arr) {
        int smallestelement = Integer.MAX_VALUE;
        int secondsmallestelement = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<smallestelement) {
                secondsmallestelement = smallestelement;
                smallestelement = arr[i];
            } else if (arr[i]<secondsmallestelement && arr[i] != smallestelement ) {
                secondsmallestelement = arr[i];

            }
        }
        return secondsmallestelement ;


    }


}
