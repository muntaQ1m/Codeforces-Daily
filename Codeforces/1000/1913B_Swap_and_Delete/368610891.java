// Codeforces: https://codeforces.com/contest/1913/B
// Problem: Swap and Delete
// Submission: https://codeforces.com/contest/1913/submission/368610891
// Language: Java 21
// Submitted: 2026-03-28T21:02:53.000Z
// Rating: 1000
import java.util.Scanner;

public class SwapAndDelete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int cnt0 = 0, cnt1 = 0;
            for (char c : s.toCharArray()) {
                if (c == '0') cnt0++;
                else cnt1++;
            }

            int lenT = 0; // length of the longest possible t
            for (char c : s.toCharArray()) {
                if (c == '0' && cnt1 > 0) {
                    cnt1--; // place '1' in t
                    lenT++;
                } else if (c == '1' && cnt0 > 0) {
                    cnt0--; // place '0' in t
                    lenT++;
                } else {
                    break; // cannot continue
                }
            }

            System.out.println(s.length() - lenT); // min deletions
        }
        sc.close();
    }
}
