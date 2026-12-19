package t01_basics.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Check Whether a Character is a Vowel, Consonant, or Not an Alphabet
 * Topic: Basics (Lecture Notes)
 *
 * Key Logic:
 * - Scanner class se user ka input lekar .trim().charAt(0) ke through pehla character (ch) nikala gaya hai.
 * - Pehle if condition se check kiya jata hai ki ch ek English alphabet (a-z ya A-Z) hai ya nahi.
 * - Agar alphabet hai, toh Character.toLowerCase(ch) se lowercase mein convert karke 'a', 'e', 'i', 'o', 'u' se match kiya jata hai (vowel vs consonant).
 * - Agar alphabet nahi hai, toh else block invalid message print karta hai.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class P06_CheckVowelConsonantAlphabet {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the character : ");
        char ch = in.next().trim().charAt(0);

        if(ch>='a' && ch<='z'|| ch>='A' && ch<='Z'){
            char lower = Character.toLowerCase(ch);
            if (lower =='a' || lower =='e' || lower =='i'|| lower =='o' || lower =='u'){
                System.out.print( ch + " is a vowel." );
            }
            else{
                System.out.print(ch + " is a consonant.");
            }
        }
        else{
            System.out.print(ch + " not a character");
        }
        in.close();
    }
}
