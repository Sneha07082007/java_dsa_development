package loop_and_conditional;
import java.math.BigInteger;
import java.util.Scanner ;
public class P04_FactorialOfNumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a non-negative integer number for finding  factorial value : ");

        if(!in.hasNextInt()){
            System.out.println(" invalid input! Please enter the valid integer.");
            in.close();
            return;
        }
        int  num = in.nextInt();
        BigInteger product = BigInteger.ONE;
        if (num<0){
            System.out.println("Factorial value is not defined for negative integer number.");
        }
        else {
            for (int i = num; i > 0; i--) {
                product = product.multiply(BigInteger.valueOf(i));
            }
            System.out.println("Factorial of " + num + " is " + product);
        }
        in.close();
    }
}
