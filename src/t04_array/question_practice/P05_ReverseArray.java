package t04_array.question_practice;
/*
 * Problem Name:
 * Reverse an Array
 *
 * Approach:
 * Two Pointer Approach
 *
 * Logic:
 * Use two pointers, one at the beginning and another at the end.
 * Swap their corresponding array elements until they meet.
 *
 * Explanation:
 * 1. Initialize startIndex to 0.
 * 2. Initialize endIndex to arr.length - 1.
 * 3. Run a while loop while startIndex < endIndex.
 * 4. Store the starting element in a temporary variable.
 * 5. Swap the starting and ending elements.
 * 6. Increment startIndex and decrement endIndex.
 * 7. Return the reversed array.
 *
 * Time Complexity:
 * O(n)
 *
 * Space Complexity:
 * O(1)
 *
 * Example:
 * Input:  [1, 2, 3, 4, 5]
 * Output: [5, 4, 3, 2, 1]
 *
 * Edge Cases:
 * - Empty array
 * - Single-element array
 * - Even-length array
 * - Odd-length array
 */
import java.util.Arrays;

public class P05_ReverseArray { public static void main(String[] args) {
    int[] num = {1, 2,3, 4, 5, 6, 7, 8, 9};
    System.out.println(" rverse of array " + Arrays.toString(reverseArray(num)));

}
static int[] reverseArray(int[] arr){
    int startindex = 0 ;
    int endindex =arr.length - 1 ;
    while (startindex<endindex){
      int   temp  = arr[startindex] ;
      arr[startindex] =arr[endindex];
      arr[endindex] = temp ;
      startindex++ ;
      endindex-- ;
    }
    return arr ;

}
}
