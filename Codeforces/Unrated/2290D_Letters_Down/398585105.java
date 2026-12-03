// Codeforces: https://codeforces.com/contest/2290/D
// Problem: Letters Down
// Submission: https://codeforces.com/contest/2290/submission/398585105
// Language: Java 21
// Submitted: 2026-11-14T17:50:48.000Z
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            boolean[] need = new boolean[26];

            for (int i = 0; i < n; i++) {
                char u = (char) Math.min(s.charAt(i), s.charAt(n - 1 - i));
                char v = (char) Math.max(s.charAt(i), s.charAt(n - 1 - i));

                for (char c = u; c < v; c++) {
                    need[c - 'a'] = true;
                }
            }

            int count = 0;

            for (int i = 0; i < 26; i++) {
                if (need[i]) {
                    count++;
                }
            }

            System.out.println(count);
        }

        sc.close();
    }
}
