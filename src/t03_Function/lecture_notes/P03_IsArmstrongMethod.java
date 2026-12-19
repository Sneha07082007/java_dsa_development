package t03_Function.lecture_notes;
import java.util.Scanner;
/*
 * Approach / Logic:
 * 1. Read an integer input from the user using Scanner.
 * 2. Check if the number is negative; if so, print a warning and return false.
 * 3. Copy the original number into a temporary variable (tempNumber) so the original value isn't lost.
 * 4. Extract each digit one by one using modulo (% 10) and division (/ 10) in a while loop.
 * 5. Compute the cube of each extracted digit (rem * rem * rem) and add it to 'sum'.
 * 6. Compare 'sum' with the original 'number' and return true if they match, otherwise false.
 *
 * Time Complexity: O(d) — where d is the number of digits in the input.
 * Space Complexity: O(1) — uses only a few integer variables.
 */
public class P03_IsArmstrongMethod {
    public static void main(String[] args){
        Scanner in = new  Scanner(System.in);
        System.out.println("Enter the number : ");
        int originalNumber =in.nextInt();

        System.out.println("Is armstrong : "+ armstrong(originalNumber));
        in.close();
    }
    static boolean armstrong(int number){
        if(number<0){
            System.out.println("please enter the non-negative number.");
            return false;
        }
        int sum = 0;
        int tempNumber = number;
        while (tempNumber>0){
            int rem = tempNumber%10;
            sum = sum + rem*rem*rem;
           tempNumber= tempNumber/10;
        }
        return number == sum;

        }
    }