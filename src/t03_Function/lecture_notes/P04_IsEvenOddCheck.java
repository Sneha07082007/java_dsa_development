package t03_Function.lecture_notes;

import java.util.Scanner;

public class P04_IsEvenOddCheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number : ");

        int num = in.nextInt();
        if(num<0){
            System.out.println("please enter the non-negative number.");
            in.close();
            return ;
        }

        if (evenCheck( num)){
            System.out.println(num +" is a even number . ");
        }
        else {
            System.out.println(num + " is a odd number . ");
        }


        in.close();

    }

    static boolean evenCheck(int n) {
        return n % 2 == 0;
    }
}