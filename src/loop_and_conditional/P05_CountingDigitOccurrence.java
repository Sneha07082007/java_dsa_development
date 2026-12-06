package loop_and_conditional;

import java.util.Scanner;

public class P05_CountingDigitOccurrence {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the  non- negative integer number : ");

        if(!in.hasNextLong()){
            System.out.print("Please enter the valid number and avoid the character.");
            in.close();
            return;
        }
        long num = in.nextLong();
        System.out.println("Enter a target digit(0-9) : ");
        if (!in.hasNextLong()){
            System.out.println("invalid digit and please enter a number between  0 to 9 ");
            in.close();
            return;
        }

        long target_digit = in.nextLong();

        int count = 0;

        while (num >0){
            long lastdigit = num % 10 ;
            num = num/10;
            if (target_digit==lastdigit){
                count++;
            }

        }
        if (count==0){
            System.out.println("Target digit is not Found .");
        }
        else {
            System.out.println("Target Digit occurs in number " + count + " Times ");
        }
        in.close();
    }
}
