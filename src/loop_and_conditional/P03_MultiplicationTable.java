package loop_and_conditional;
import  java.util.Scanner;
public class P03_MultiplicationTable {
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
         System.out.print("Enter table for n number : ");
        int n=in.nextInt();
        System.out.println(" Table of " + n + " number :- ");

        for (int i = 1; i <=10; i++) {

            int multiplication =n*i;
            System.out.println( multiplication);

        }
    }
}
