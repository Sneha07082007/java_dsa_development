package t01_basics.lecture_notes;
import java.util.Scanner ;

/*
 * Problem: Swap Two Numbers (Without Using a Third Variable)
 * Topic: Basics (Lecture Notes)
 *
 * Key Logic:
 * - Arithmetic operations (+ and -) ka use karke A aur B ki values exchange ki gayi hain.
 * - Step 1: A = A + B (A mein dono ka sum store ho jata hai)
 * - Step 2: B = A - B (sum mein se B ghatane par purani A ki value B mein aa jati hai)
 * - Step 3: A = A - B (sum mein se nayi B ghatane par purani B ki value A mein aa jati hai)
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class P01_SwapNumbers {
    public static void main( String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter a the value of A and B : ");
        int A = sc.nextInt();
        int B =sc.nextInt();
        System.out.println("the value A and B before swaping: "+ A + "and "+ B);

        A = A+B;
        B =A-B;
        A =A-B;
        System.out.println("the value of A and B after swaping:" + A + "and " +B );
        sc.close();
    }
}
