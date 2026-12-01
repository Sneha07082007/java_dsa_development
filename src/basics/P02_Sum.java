package basics;
import java.util.Scanner ;
import java.sql.SQLOutput ;

public class P02_Sum {
   public static void main(String[] args){
       Scanner in = new Scanner(System.in);
       System.out.print("Enter the first no: ");
       int  num1 = in.nextInt();
       System.out.print("Enter the second no: ");
       int num2 = in.nextInt();

       int Sum =num1 + num2 ;
       System.out.print("Sum : " + Sum );

   }

}
