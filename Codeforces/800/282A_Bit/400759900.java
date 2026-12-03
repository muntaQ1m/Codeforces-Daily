// Codeforces: https://codeforces.com/contest/282/A
// Problem: Bit++
// Submission: https://codeforces.com/contest/282/submission/400759900
// Language: Java 21
// Submitted: 2026-12-03T17:43:06.000Z
// Rating: 800

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int x = 0;

        for (int i = 0; i < n; i++) {
            String s = sc.next();

            if (s.contains("++")) {
                x++;
            } else {
                x--;
            }
        }

        System.out.println(x);
        sc.close();
    }
}
