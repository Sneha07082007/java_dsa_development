package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;

/* Problem: Basic Calculator using if-else-if statements
 *
 * Logic / Approach:
 * - User se do integers (x, y) aur ek operator (+, -, %, /, *) input lenge.
 * - Division (/) aur Modulo (%) ke liye pehle check karenge ki y == 0 toh nahi hai
 *   (kyunki 0 se divide karne par ArithmeticException aata hai).
 * - if-else-if ladder se matching operator ka result print karenge.
 *
 * Complexity:
 * - Time Complexity: O(1)
 * - Space Complexity: O(1)
 */
public class P09_IfCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int x = in.nextInt();
        System.out.println("Enter the second number : ");
        int y = in.nextInt();
        System.out.println("Enter the operator(+,-,%,/,*) : ");
        char op = in.next().charAt(0);
        if (y == 0 && (op == '/' || op == '%')) {
            System.out.println("x/y and x%y is not defined When y=0. ");
            in.close();
            return;
        }

        if (op == '+') {
            int sum = x + y;
            System.out.println("sum : " + sum);
        } else if (op == '-') {
            int minus = x - y;
            System.out.println("minus : " + minus);
        } else if (op == '%') {
            int rem = x % y;
            System.out.println("rem : " + rem);
        } else if (op == '/') {
            int divide = x / y;
            System.out.println("divide : " + divide);
        } else if (op == '*') {
            int multiply = x * y;
            System.out.println("multiply : " + multiply);
        } else {
            System.out.println("Please enter the valid operator! ");
        }
        in.close();
    }


}