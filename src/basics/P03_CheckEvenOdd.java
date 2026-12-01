package basics;
import java.util.Scanner;

public class P03_CheckEvenOdd {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in) ;
        System.out.print("Enter the no.: ");
        int num=in.nextInt();

        if(num%2==0){
            System.out.print(num +" is a even number");
        }
        else{
            System.out.print( num +" is a odd number");
        }
    }
}
