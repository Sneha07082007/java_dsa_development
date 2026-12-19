package t03_Function.lecture_notes;

import java.util.Scanner;

public class P06_SumAndProductMethod {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the value number: ");
        int num1 = in.nextInt();
        int num2 = in.nextInt();
        int num3 = in.nextInt();
        System.out.println("sum : " + sum(num1, num2, num3));
        System.out.println("product : "+ product(num1,num2,num3));
    }

    static int sum(int num1, int num2, int num3) {
        return num1 + num2 + num3;
    }

    static int product(int num1, int num2, int num3) {
        return num1 * num2 * num3;
    }
}
