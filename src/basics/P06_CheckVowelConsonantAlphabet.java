package basics;

import java.util.Scanner;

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
