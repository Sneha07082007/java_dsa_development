package loop_and_conditional;

import java.util.Scanner;

public class P01_SumOfNNaturalNumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("enter the natural number : ");
        int num = in.nextInt();
        int sum =0;

        for (int i = 1; i <= num; i++) {
            sum = sum + i;

        }
        System.out.print("the sum of n natural number is " + sum );
        in.close();
    }

}
