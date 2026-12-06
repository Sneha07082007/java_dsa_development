package loop_and_conditional;

import java.util.Scanner;

public class P08_FindLCM_HCF {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println(" Enter the first number : ");
        int num1= in.nextInt();
        System.out.println("Enter the second number : ");
        int num2= in.nextInt();

        if (num1==0 && num2==0){
            System.out.println("HCF and LCM is not defined When num1 and num2 are 0 ! ");
            in.close();
            return;
        }

        if (num1==num2){
            //   for two identical number , both the lcm and hcf are equal to the number itself.
            System.out.println("HCF and LCM of "+ num1 + " and " + num2 + " is " +num1 + " and "+ num2 );
            in.close();
            return;
        }
        int HCF = 0;
        int min = Math.min(num1,num2);

            for (int i = 1; i <= min; i++) {
                if (num1%i==0 && num2%i==0){
                    HCF = i;
                }

            }

        System.out.println("HCF of " + num1 + " and " + num2 +" is "+ HCF);

         int LCM = (num1 * num2)/HCF  ;
         System.out.println("LCM of "+ num1 +" and " + num2 + " is " + LCM);
    }
}
