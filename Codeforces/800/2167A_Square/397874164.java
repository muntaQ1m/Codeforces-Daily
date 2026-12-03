// Codeforces: https://codeforces.com/contest/2167/A
// Problem: Square?
// Submission: https://codeforces.com/contest/2167/submission/397874164
// Language: Java 21
// Submitted: 2026-11-08T18:01:25.000Z
// Rating: 800
import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        int n = scanner.nextInt();

        while (n-- >0) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            int d = scanner.nextInt();

            if (a==b && b==c && c==d && d==a)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
