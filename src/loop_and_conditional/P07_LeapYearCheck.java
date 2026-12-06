package loop_and_conditional;

import java.util.Scanner;

public class P07_LeapYearCheck {
    public static  void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the valid year : ");
        int Year = in.nextInt();

            if (Year%4==0 || Year%400==0 && Year %100 != 0){
                System.out.println( Year + " is a leap year. ");
            }

        else {
            System.out.println( Year + " is not a leap year. ");
        }
    }
}
