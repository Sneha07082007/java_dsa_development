package loop_and_conditional;

import java.util.Scanner;

public class P02_AreaCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("choose a shape to calculate area : ");
        System.out.println("1. circle ");
        System.out.println("2. triangle ");
        System.out.println("3. square ");
        System.out.println("4. rectangle ");
        System.out.println("Enter your choice from 1 to 4 :");

        int choice = in.nextInt();
        switch (choice) {
            case 1: {

                System.out.print("Enter radius : ");
                float r = in.nextFloat();
                double Area = 3.14 * r * r;
                System.out.print("Area of circle : " + Area);
            }
            break;
            case 2: {
                System.out.print("Enter base : ");
                float b = in.nextFloat();
                System.out.print("Enter height : ");
                float h = in.nextFloat();
                double Area = 0.5 * b * h;
                System.out.print("area of triangle : " + Area);
            }
            break;
            case 3: {
                System.out.print("Enter side : ");
                float s = in.nextFloat();
                double Area = s * s;
                System.out.print(" area of  square : " + Area);
            }
            break;
            case 4: {
                System.out.print("Enter length:");
                float l = in.nextFloat();
                System.out.print("Enter breadth:");
                float b = in.nextFloat();
                double Area = l * b;
                System.out.print("area of rectangle: " + Area);
            }
            break;
        }
        in.close();

    }
}