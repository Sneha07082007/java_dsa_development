package t03_Function.lecture_notes;

import java.util.Scanner;

public class P08_GradeCalculatorMethod {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the mark : ");
        int mark = in.nextInt();
        System.out.println("Grade : " + getGrade(mark));
        in.close();
    }

    static String getGrade(int mark) {
        if (mark>100||mark<0){
            return "invalid";
        }
        if (mark >= 91 ) {
            return "AA";
        } else if (mark >= 81 ) {
            return "AB";
        } else if (mark >= 71 ) {
            return "BB";
        } else if (mark >= 61) {
            return "BC";
        } else if (mark >= 51 ) {
            return "CD";
        } else if (mark >= 41 ) {
            return "DD";
        } else {
            return "Fail";
        }
    }

}
