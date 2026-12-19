package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Find the HCF (GCD) and LCM of two given integers.
 *
 * Logic / Approach:
 * - Agar dono numbers 0 hon, toh HCF aur LCM undefined hota hai.
 * - Math.abs() se negative numbers ko positive banayenge (HCF/LCM hamesha positive hota hai).
 * - Agar dono numbers barabar hon, toh HCF aur LCM wahi number hota hai.
 * - Agar ek number 0 ho (aur doosra non-zero), toh HCF = non-zero number aur LCM = 0 hota hai.
 * - Baaki cases mein 1 se min(a, b) tak loop chalakar sabse bada common factor (HCF)
 *   nikalenge aur LCM = (a * b) / HCF formula lagayenge.
 *
 * Complexity:
 * - Time Complexity: O(min(num1, num2))
 * - Space Complexity: O(1)
 */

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
