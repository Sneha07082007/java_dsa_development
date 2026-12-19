package t03_Function.lecture_notes;

import java.util.Scanner;

public class P10_SumNaturalNumberMethod {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the number: ");
        int num = in.nextInt();
        if (num<0){
            System.out.println("please enter the non-negative number . ");
            in.close();
            return;
        }else {
        System.out.println("Sum of natural number : " + sumNaturalNum(num));
        }

        in.close();
    }
    static  long sumNaturalNum(int num){
        long sum = 0 ;
        for (int i = 1; i <= num; i++) {
            sum =sum+i ;
        }
        return sum;
    }
}
