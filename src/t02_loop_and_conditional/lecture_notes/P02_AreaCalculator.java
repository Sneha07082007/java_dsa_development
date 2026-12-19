package t02_loop_and_conditional.lecture_notes;

import java.util.Scanner;
/*
 * Problem: Menu-driven program to calculate the area of Circle, Triangle, Square, and Rectangle.
 *
 * Logic / Approach:
 * - User ko 1 se 4 tak shape choice menu dikhayenge aur hasNextInt() se valid choice verify karenge.
 * - switch-case statement se har shape ke dimensions input lenge aur negative/zero values
 *   ke liye validation check karenge.
 * - Valid dimensions par respective formula se area calculate karke print karenge.
 *
 * Complexity:
 * - Time Complexity: O(1)
 * - Space Complexity: O(1)
 */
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
                if (r <= 0) {
                    System.out.println("Radius must be greater than 0.");
                } else {
                    double Area = 3.14 * r * r;
                    System.out.print("Area of circle : " + Area);
                }
            }
            break;
            case 2: {
                System.out.print("Enter base : ");
                float b = in.nextFloat();
                System.out.print("Enter height : ");
                float h = in.nextFloat();
                if (b <= 0 || h <= 0) {
                    System.out.println("Base and height must be greater than 0.");
                } else {
                    double Area = 0.5 * b * h;
                    System.out.print("area of triangle : " + Area);
                }
            }
            break;
            case 3: {
                System.out.print("Enter side : ");
                float s = in.nextFloat();
                if (s <= 0) {
                    System.out.println("Side must be greater than 0.");
                } else {
                    double Area = s * s;
                    System.out.print(" area of  square : " + Area);
                }
            }
            break;
            case 4: {
                System.out.print("Enter length:");
                float l = in.nextFloat();
                System.out.print("Enter breadth:");
                float b = in.nextFloat();
                if (l <= 0 || b <= 0) {
                    System.out.println("Length and breadth must be greater than 0.");
                } else {
                    double Area = l * b;
                    System.out.print("area of rectangle: " + Area);
                }
            }
            break;
            default: {
                System.out.println("invalid choice! please select a valid option from 1 to 4 .");
            }
            in.close();
        }
    }
}
