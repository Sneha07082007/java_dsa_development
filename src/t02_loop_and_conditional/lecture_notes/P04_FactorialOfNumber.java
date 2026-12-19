package t02_loop_and_conditional.lecture_notes;
import java.math.BigInteger;
import java.util.Scanner ;
/*
 * Problem: Find the factorial of a given non-negative integer.
 *
 * Logic / Approach:
 * - hasNextInt() se verify karenge ki input valid integer ho.
 * - Negative numbers (num < 0) ke liye factorial defined nahi hota.
 * - Integer overflow se bachne ke liye BigInteger.ONE se shuru karke
 *   num se 1 tak loop chalayenge aur product = product.multiply(...) karenge.
 * - 0! ke case mein loop 0 baar chalega aur result 1 rahega.
 *
 * Complexity:
 * - Time Complexity: O(N)
 * - Space Complexity: O(1) (auxiliary space)
 */
public class P04_FactorialOfNumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a non-negative integer number for finding  factorial value : ");

        if(!in.hasNextInt()){
            System.out.println(" invalid input! Please enter the valid integer.");
            in.close();
            return;
        }
        int  num = in.nextInt();
        BigInteger product = BigInteger.ONE;
        if (num<0){
            System.out.println("Factorial value is not defined for negative integer number.");
        }
        else {
            for (int i = num; i > 0; i--) {
                product = product.multiply(BigInteger.valueOf(i));
            }
            System.out.println("Factorial of " + num + " is " + product);
        }
        in.close();
    }
}
