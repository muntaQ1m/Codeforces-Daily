// Codeforces: https://codeforces.com/contest/1397/A
// Problem: Juggling Letters
// Submission: https://codeforces.com/contest/1397/submission/304949372
// Language: Java 21
// Submitted: 2025-02-08T08:03:24.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tests = scanner.nextInt();
        
        while (tests-- > 0) {
            int n = scanner.nextInt();
            int[] cnt = new int[26];
            
            for (int i = 0; i < n; i++) {
                String s = scanner.next();
                for (char ch : s.toCharArray()) {
                    cnt[ch - 'a']++;
                }
            }
            
            boolean ans = true;
            for (int i = 0; i < 26; i++) {
                if (cnt[i] % n != 0) {
                    ans = false;
                    break;
                }
            }
            
            System.out.println(ans ? "YES" : "NO");
        }
        
        scanner.close();
    }
}
