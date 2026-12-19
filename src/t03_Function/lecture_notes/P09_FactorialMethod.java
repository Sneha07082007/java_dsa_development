package t03_Function.lecture_notes;

import java.util.Scanner;

public class P09_FactorialMethod {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the number : ");
        int num = in.nextInt();
        if (num < 0) {
            System.out.println("please enter the non-negative integer . ");
            in.close();
            return;
        } else {
            System.out.println("factorial of " + num + " : " + factorial(num));
        }
    }

    static long factorial(int num) {
        if (num < 0) {
            System.out.println("please enter the non-negative integer . ");
            return 0;
        }

        long factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        return factorial;
    }
}