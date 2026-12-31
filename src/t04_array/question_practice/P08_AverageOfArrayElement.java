package t04_array.question_practice;
/*
 * =====================================================
 * Program Title : Average of Array Elements
 * Problem Name  : Find Average of Array Elements
 *
 * Problem Statement:
 * Calculate the average of all elements present
 * in the given integer array.
 *
 * Logic / Approach:
 * 1. Initialize sum = 0.
 * 2. Traverse the array using a for loop.
 * 3. Add each element to sum.
 * 4. Divide sum by the total number of elements.
 * 5. Print the average.
 *
 * Algorithm:
 * Step 1: Declare and initialize an array.
 * Step 2: Initialize sum = 0.
 * Step 3: Iterate through the array.
 * Step 4: Calculate the total sum.
 * Step 5: Calculate average = sum / arr.length.
 * Step 6: Display the average.
 *
 * Time Complexity : O(n)
 * Space Complexity: O(1)
 */
public class P08_AverageOfArrayElement {
    public static void main(String[] args) {

        int[] arr = {1, 22, 3, 44, 5, 66, 7};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double averge =  (double)sum/arr.length;
        System.out.println("the averge of all element of array is "+ averge);

    }
}
