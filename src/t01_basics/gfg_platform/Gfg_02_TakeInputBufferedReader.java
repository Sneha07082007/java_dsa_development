package t01_basics.gfg_platform;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 * Problem: Take Input Using BufferedReader
 * Platform: GeeksForGeeks
 * Link: <apna GFG problem link yahan paste karein>
 *
 * Key Logic:
 * - BufferedReader aur InputStreamReader ki madad se fast input liya jata hai.
 * - br.readLine() user se poori line (String) read karta hai.
 * - Input error handle karne ke liye main method mein 'throws IOException' lagana zaroori hai.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */
public class Gfg_02_TakeInputBufferedReader {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        // code here

        System.out.println(s);
    }
}


