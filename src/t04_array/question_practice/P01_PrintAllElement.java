package t04_array.question_practice;
/*
 * =====================================================
 * Program Title : Print All Array Elements
 * Problem Name  : Traverse and Print Array Elements
 *
 * Problem Statement:
 * Write a Java program to print all elements of
 * a given integer array.
 *
 * Logic / Approach:
 * 1. Declare and initialize an integer array.
 * 2. Use a for loop to traverse the array.
 * 3. Start iteration from index 0.
 * 4. Continue until i < arr.length.
 * 5. Print each element using arr[i].
 *
 * Algorithm:
 * Step 1: Create an integer array.
 * Step 2: Start a for loop with i = 0.
 * Step 3: Check whether i < arr.length.
 * Step 4: Print arr[i].
 * Step 5: Increment i by 1.
 * Step 6: Repeat until all elements are printed.
 *
 * Time Complexity  : O(n)
 * Space Complexity : O(1) Auxiliary Space
 *
 * Example:
 * Input  : {11, 22, 33, 44, 55, 66}
 * Output : 11 22 33 44 55 66
 *
 * =====================================================
 */
public class P01_PrintAllElement {
   public static void main(String[] args) {
       int[] arr = {11,22,33,44,55,66};
       for (int i = 0; i < arr.length; i++) {
           System.out.println(arr[i]);

       }

    }
}
