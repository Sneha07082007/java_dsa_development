package loop_and_conditional;

import java.util.Scanner;

public class P06_ReverseNumber {
    public static void main(String[] args){

        Scanner in= new Scanner(System.in);

        System.out.println("Enter the number : ");
        if (!in.hasNextInt()){
            System.out.println("please enter the valid number .");
            in.close();
            return;
        }
        int num = in.nextInt();
        int ans = 0;
        while (num > 0){
            int rem = num % 10 ;
             ans = ans* 10 + rem ;
             num =num/10;
        }
        System.out.println("reverse of " + num + " is " + ans );
    }
}