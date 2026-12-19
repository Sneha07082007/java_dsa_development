package t03_Function.lecture_notes;
import java.util.Scanner;
public class P05_VotingEligibilityCheck {
    public static void main(String[] args ){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your age : ");
        int age = in.nextInt();
        if( canVoting(age)){
            System.out.println(age+ " is eligible for voting .");
        }
        else {
            System.out.println(age + " is not eligible for voting .");
        }
        in.close();
    }
    static boolean canVoting(int age){
        return age>=18;
    }

}
