// Codeforces: https://codeforces.com/contest/1807/C
// Problem: Find and Replace
// Submission: https://codeforces.com/contest/1807/submission/304659735
// Language: Java 21
// Submitted: 2025-02-06T07:41:39.000Z
// Rating: 800
import java.util.Scanner;

public class C_Find_and_Replace {

    public static boolean canFormAlternating(String s) {
        // Check if the string can form alternating binary by starting with 0 or 1
        boolean[] assignedToZero = new boolean[26]; // tracks which characters are assigned to 0
        boolean[] assignedToOne = new boolean[26]; // tracks which characters are assigned to 1
        char[] sChars = s.toCharArray();
        
        // Try to form an alternating string starting with 0
        for (int i = 0; i < s.length(); i++) {
            char c = sChars[i];
            if (i % 2 == 0) {  // Even index should be '0'
                if (assignedToOne[c - 'a']) {
                    return false;  // Conflict: can't assign '1' and '0' to same character at different positions
                }
                assignedToZero[c - 'a'] = true;
            } else {  // Odd index should be '1'
                if (assignedToZero[c - 'a']) {
                    return false;  // Conflict: can't assign '0' and '1' to same character at different positions
                }
                assignedToOne[c - 'a'] = true;
            }
        }

        // Reset arrays and check for the alternate starting with 1
        assignedToZero = new boolean[26];
        assignedToOne = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            char c = sChars[i];
            if (i % 2 == 0) {  // Even index should be '1'
                if (assignedToZero[c - 'a']) {
                    return false;  // Conflict: can't assign '0' and '1' to same character at different positions
                }
                assignedToOne[c - 'a'] = true;
            } else {  // Odd index should be '0'
                if (assignedToOne[c - 'a']) {
                    return false;  // Conflict: can't assign '1' and '0' to same character at different positions
                }
                assignedToZero[c - 'a'] = true;
            }
        }

        return true;  // If no conflicts were found, the string can be made alternating
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();  // To consume the remaining newline after reading integer 't'
        
        while (t > 0) {
            int n = scanner.nextInt();
            scanner.nextLine();  // To consume the newline after the integer
            String s = scanner.nextLine().trim();  // Ensure there's no leading/trailing spaces
            
            if (canFormAlternating(s)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
            
            t--;
        }
        
        scanner.close();
    }
}
