package t04_array.question_practice;
import java.util.Arrays;
import java.util.Scanner;

public class P14_MoveAllZeroToTheEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:- ");
        if (!sc.hasNextInt()) {
            System.out.println("please enter the valid number!");
            sc.close();
            return;
        }
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("size of array is greater than 0!");
            sc.close();
            return;
        }

        int[] num = new int[n];
        System.out.println("enter the element of array:- ");
        for (int i = 0; i < n; i++) {
            num[i] = sc.nextInt();
        }
        System.out.println("orginal array :- "+ Arrays.toString(num));
        int Index =0;
        for (int i = 0; i < n; i++) {
            if (num[i]!=0){
                num[Index]=num[i];
                Index++;
            }

        }
        while (Index<num.length){
            num[Index]=0;
            Index++;

        }
        System.out.println("array after move all zero element to the end are :-" );
        System.out.println(Arrays.toString(num));
        sc.close();
    }
}