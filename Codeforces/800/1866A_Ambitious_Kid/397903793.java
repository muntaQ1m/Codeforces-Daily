// Codeforces: https://codeforces.com/contest/1866/A
// Problem: Ambitious Kid
// Submission: https://codeforces.com/contest/1866/submission/397903793
// Language: Java 21
// Submitted: 2026-11-09T06:46:49.000Z
// Rating: 800
import java.util.Scanner;

public class Ambitious_Kid {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        int n = scanner.nextInt();
        int[]ara = new int[n];
        for (int i=0; i<n;i++) {
            ara[i] = scanner.nextInt();
        }

        int min = Integer.MAX_VALUE;

        for (int i=0;i<n; i++) {
            if (ara[i]<0)
                ara[i] = Math.abs(ara[i]);
        }
        for (int i=0; i<n;i++) {
            min = Math.min(min, ara[i]);
        }
        System.out.println(Math.abs(min));
    }
    
}
