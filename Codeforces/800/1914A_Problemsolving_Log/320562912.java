// Codeforces: https://codeforces.com/contest/1914/A
// Problem: Problemsolving Log
// Submission: https://codeforces.com/contest/1914/submission/320562912
// Language: Java 21
// Submitted: 2025-05-20T19:39:47.000Z
// Rating: 800
import java.util.*;

public class MonocarpSolvedProblems {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = Integer.parseInt(sc.nextLine());

        while (t-- > 0) {
            int n = Integer.parseInt(sc.nextLine());
            String log = sc.nextLine();

            // Count time spent on each problem
            int[] timeSpent = new int[26]; // A-Z

            for (int i = 0; i < n; i++) {
                char ch = log.charAt(i);
                timeSpent[ch - 'A']++;
            }

            int solved = 0;
            for (int i = 0; i < 26; i++) {
                int requiredTime = i + 1; // 'A' = 1, ..., 'Z' = 26
                if (timeSpent[i] >= requiredTime) {
                    solved++;
                }
            }

            System.out.println(solved);
        }

        sc.close();
    }
}
