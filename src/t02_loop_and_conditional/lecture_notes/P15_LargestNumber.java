package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;

public class P15_LargestNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the first ,second and third number : ");
        int num1 = in.nextInt();
        int num2 = in.nextInt();
        int num3 = in.nextInt();
        int max = 0;
        if (num1 < num2) {
            max = num2;
            if (num2 < num3) {
                max = num3;
            }
            } else {
                max = num1;
                if (num1 < num3) {
                    max = num3;
                }
            }
        System.out.println("the largest number is " + max);
        }
    }
