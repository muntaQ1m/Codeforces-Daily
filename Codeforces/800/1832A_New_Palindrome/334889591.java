// Codeforces: https://codeforces.com/contest/1832/A
// Problem: New Palindrome
// Submission: https://codeforces.com/contest/1832/submission/334889591
// Language: Java 21
// Submitted: 2025-08-21T15:40:37.000Z
// Rating: 800
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class NewPalindrome {
    public static void main(String[] args) throws IOException {
        // Set up BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // Read number of test cases
        int t = Integer.parseInt(br.readLine());

        // Process each test case
        while (t-- > 0) {
            String s = br.readLine();
            int len = s.length();

            // Get first half of the string
            String half = s.substring(0, len / 2);

            // Store unique characters in a Set
            Set<Character> uniqueChars = new HashSet<>();
            for (char c : half.toCharArray()) {
                uniqueChars.add(c);
            }

            // Decision based on number of unique characters
            if (uniqueChars.size() == 1) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }
    }
}
