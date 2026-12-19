package t03_Function.lecture_notes;

import java.util.Scanner;

public class P07_CircleMatrics {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the radius number: ");
        float radius = in.nextInt();
        System.out.println("Area of circle : " + area(radius));
        System.out.println("Circumference of circle : " + Circumference(radius));

    }
    static double area(float R){
        return Math.PI*R*R;
    }
    static double Circumference(float R){
        return 2*Math.PI*R;
    }
}