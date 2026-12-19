package t01_basics.lecture_notes;
import java.util.Scanner;

/*
 * Problem: Greeting Message with Name and Age
 * Topic: Basics (Lecture Notes)
 *
 * Key Logic:
 * - Scanner class ka use karke user se name (String) via nextLine() aur age (int) via nextInt() input liya jata hai.
 * - toUpperCase() method se user ke naam ko uppercase mein convert kiya gaya hai.
 * - Formatted greeting aur personalized message print karne ke baad in.close() se Scanner close kiya gaya hai.
 *
 * Time Complexity: O(n)  (yahan n user ke name ki length hai, toUpperCase() ke liye)
 * Space Complexity: O(n)
 */
public class P04_GreeingMessage {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String name = in.nextLine();
        name = name.toUpperCase();
        System.out.println("Hello! " + name  );
        System.out.println("Welcome to my Java programing.");

        System.out.print("Enter your age : ");
        int age =in.nextInt();
        System.out.print("Nice! "+ age + " is a great age to start coding.");

        in.close();
    }
}
