// Codeforces: https://codeforces.com/contest/2193/A
// Problem: DBMB and the Array
// Submission: https://codeforces.com/contest/2193/submission/360202794
// Language: Java 21
// Submitted: 2026-01-27T18:05:58.000Z
// Rating: 800
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read number of test cases
        int t = sc.nextInt();
        
        // Process each test case
        while (t-- > 0) {
            // Read n, s, x
            int n = sc.nextInt();
            int s = sc.nextInt();
            int x = sc.nextInt();
            
            // Read array and calculate current sum
            int currentSum = 0;
            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                currentSum += a;
            }
            
            // Calculate difference
            int difference = s - currentSum;
            
            // Check conditions
            if (difference >= 0 && difference % x == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        
        sc.close();
    }
}
