// Codeforces: https://codeforces.com/contest/2290/B
// Problem: Stubborn Pen
// Submission: https://codeforces.com/contest/2290/submission/398327694
// Language: Java 21
// Submitted: 2026-11-12T16:02:02.000Z
import java.util.Scanner;

public class Stubborn_Pen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        while (n-- > 0) {
            int x = scanner.nextInt();
            String s = scanner.next();
            int counter=0;
            if (s.charAt(0)!= 'R')
                    counter++;
            for (int i=1; i<s.length(); i++) {
                if (s.charAt(i) != s.charAt(i-1))
                    continue;
                else
                    counter++;
            }
            System.out.println(counter);
        }
    }
}
