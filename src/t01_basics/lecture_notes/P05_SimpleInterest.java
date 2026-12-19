package t01_basics.lecture_notes;
import java.util.Scanner ;

/*
 * Problem: Calculate Simple Interest
 * Topic: Basics (Lecture Notes)
 *
 * Key Logic:
 * - Scanner class ka use karke principal (p), time (t), aur rate (r) ko double type mein input liya gaya hai.
 * - Simple Interest ka standard formula (P * R * T) / 100 hota hai.
 * - Output ko System.out.print() se display karke in.close() se Scanner close kiya gaya hai.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */
public class P05_SimpleInterest {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the principal: ");
        double p = in.nextDouble();
        System.out.print("Enter the time : ");
        double t = in.nextDouble();
        System.out.print("Enter the rate : ");
        double r = in.nextDouble();
        double SI = p*r*t;
        System.out.print("the value of simple interset is:  " + SI );
        in.close();
    }
}
