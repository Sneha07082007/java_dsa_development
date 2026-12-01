package basics;
import java.util.Scanner ;
import java.sql.SQLOutput ;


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
