// Codeforces: https://codeforces.com/contest/2167/A
// Problem: Square?
// Submission: https://codeforces.com/contest/2167/submission/368058046
// Language: Java 21
// Submitted: 2026-03-24T17:01:25.000Z
// Rating: 800
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Solution {

    public static void main (String [] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        for (int i=0; i<n; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            int d = scanner.nextInt();

            if(a==b && b==c && c==d && d==a)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
