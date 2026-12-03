// Codeforces: https://codeforces.com/contest/71/A
// Problem: Way Too Long Words
// Submission: https://codeforces.com/contest/71/submission/368310592
// Language: Java 21
// Submitted: 2026-03-26T19:59:19.000Z
// Rating: 800
import java.util.Scanner;

public class Solution {
    public static void main (String[] args) {
        Scanner scanner = new Scanner (System.in);
        int t = scanner.nextInt();
        scanner.nextLine();

        for (int i=0; i<t; i++) {
            String string = scanner.nextLine();
            char [] ara = string.toCharArray();

            StringBuilder sb = new StringBuilder();
            sb.append(string.charAt(0));
            if (string.length()<=10)
                System.out.println(string);
            else {
                int counter=0;
                for (char ch: ara)
                    counter++;
                sb.append(counter-2);
                sb.append(string.charAt(string.length()-1));
                System.out.println(sb.toString());
            }
        }
    }
}
