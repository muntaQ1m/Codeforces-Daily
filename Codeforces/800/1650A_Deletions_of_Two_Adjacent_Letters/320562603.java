// Codeforces: https://codeforces.com/contest/1650/A
// Problem: Deletions of Two Adjacent Letters
// Submission: https://codeforces.com/contest/1650/submission/320562603
// Language: Java 21
// Submitted: 2025-05-20T19:35:44.000Z
// Rating: 800
import java.util.Scanner;

public class ReduceToCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = Integer.parseInt(sc.nextLine());  // number of test cases

        for (int testCase = 0; testCase < t; testCase++) {
            String s = sc.nextLine();
            char c = sc.nextLine().charAt(0);

            boolean possible = false;

            // Try all positions where s[i] == c
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == c) {
                    int left = i;
                    int right = s.length() - i - 1;

                    // If both sides (excluding current character) are even
                    if (left % 2 == 0 && right % 2 == 0) {
                        possible = true;
                        break;
                    }
                }
            }

            System.out.println(possible ? "YES" : "NO");
        }

        sc.close();
    }
}
