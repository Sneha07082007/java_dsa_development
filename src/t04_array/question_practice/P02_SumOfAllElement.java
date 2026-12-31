package t04_array.question_practice;
/*
 * =====================================================
 * Program Title : Sum of All Array Elements
 * Problem Name  : Find the Sum of Array Elements
 *
 * Problem Statement:
 * Calculate the sum of all elements present in
 * the given integer array.
 *
 * Logic / Approach:
 * 1. Declare an integer array.
 * 2. Initialize sum = 0.
 * 3. Traverse the array using a for loop.
 * 4. Add each array element to sum.
 * 5. Print the final sum.
 *
 * Algorithm:
 * Step 1: Create an integer array.
 * Step 2: Initialize a sum variable to 0.
 * Step 3: Start a loop from index 0.
 * Step 4: Continue until i < arr.length.
 * Step 5: Add arr[i] to sum.
 * Step 6: Print the total sum.
 *
 * Time Complexity  : O(n)
 * Space Complexity : O(1)
 *
 * Example:
 * Input  : {11, 22, 33, 44, 55}
 * Output : 165
 *
 * =====================================================
 */
public class P02_SumOfAllElement {
    public static void main(String[] args){
        int[] arr = { 11,22,33,44,55};
        long sum = 0 ;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println("the sum of all element in array is "+ sum);
    }
}
