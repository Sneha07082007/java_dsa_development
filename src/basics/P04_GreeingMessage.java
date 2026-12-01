package basics;
import java.util.Scanner;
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
