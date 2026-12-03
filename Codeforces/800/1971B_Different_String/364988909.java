// Codeforces: https://codeforces.com/contest/1971/B
// Problem: Different String
// Submission: https://codeforces.com/contest/1971/submission/364988909
// Language: Java 21
// Submitted: 2026-03-01T16:18:14.000Z
// Rating: 800
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Solution {

    // This method checks if a rearrangement is possible and returns the rearranged string
    public static String solve(String s) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char ch : s.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        // If all characters are the same, no rearrangement is possible
        if (freqMap.size() == 1) {
            return "NO";
        }

        // Sort the string, which generally gives a rearranged version
        char[] charArray = s.toCharArray();
        java.util.Arrays.sort(charArray);
        String sortedString = new String(charArray);

        // If the sorted string is different from the original string, return the sorted string
        if (!sortedString.equals(s)) {
            return "YES\n" + sortedString;
        }

        // If the sorted string is the same as the original, attempt to swap characters
        // (This case can happen when the string is already in lexicographical order)
        for (int i = 0; i < s.length() - 1; i++) {
            // Swap adjacent characters
            charArray[i] = s.charAt(i + 1);
            charArray[i + 1] = s.charAt(i);
            String swappedString = new String(charArray);
            if (!swappedString.equals(s)) {
                return "YES\n" + swappedString;
            }
        }

        // Return "NO" if no rearrangement can make the string different
        return "NO";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt(); // Number of test cases
        while (t-- > 0) {
            String s = scanner.next(); // Input string for the current test case
            String result = solve(s); // Call the solve method
            System.out.println(result); // Output the result
        }
        scanner.close();
    }
}
