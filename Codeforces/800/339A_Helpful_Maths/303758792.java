// Codeforces: https://codeforces.com/contest/339/A
// Problem: Helpful Maths
// Submission: https://codeforces.com/contest/339/submission/303758792
// Language: Java 21
// Submitted: 2025-01-31T10:08:40.000Z
// Rating: 800
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class A_Helpful_Maths {

    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        Scanner scanner = new Scanner(System.in);


            String s = scanner.nextLine();
            for (char ch: s.toCharArray()) {
                if (Character.isDigit(ch))
                    list.add(ch - '0');
            }
            Collections.sort(list);

            for (int i=0; i<list.size();i++) {
                sb.append(list.get(i));
                if (i != list.size() - 1) {
                    sb.append('+');  // Add '+' between digits, but not after the last one
                }
            }
            System.out.println(sb.toString());

 

        scanner.close();
    }
}
