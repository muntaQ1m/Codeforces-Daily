// Codeforces: https://codeforces.com/contest/1791/C
// Problem: Prepend and Append
// Submission: https://codeforces.com/contest/1791/submission/360036650
// Language: Java 21
// Submitted: 2026-01-26T17:47:35.000Z
// Rating: 800
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();  // Number of test cases
        
        // Process each test case
        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();  // Length of the final string
            String s = scanner.next();  // Final binary string

            // Initialize the start and end pointers
            int start = 0, end = n - 1;

            // Remove the matched ends: 0 at start and 1 at end, or 1 at start and 0 at end
            while (start < end && ((s.charAt(start) == '0' && s.charAt(end) == '1') || 
                                   (s.charAt(start) == '1' && s.charAt(end) == '0'))) {
                start++;
                end--;
            }

            // The shortest possible original string is the remaining part of the string
            System.out.println(end - start + 1);
        }
        
        scanner.close();
    }
}
