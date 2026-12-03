// Codeforces: https://codeforces.com/contest/1971/B
// Problem: Different String
// Submission: https://codeforces.com/contest/1971/submission/368071783
// Language: Java 21
// Submitted: 2026-03-24T18:57:43.000Z
// Rating: 800
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine(); // Consume leftover newline

        for (int i = 0; i < n; i++) {
            String s = scanner.nextLine();

            Set<Character> set = new HashSet<>();
            for (char ch : s.toCharArray()) {
                set.add(ch);
            }

            if (set.size() == 1) {
                System.out.println("NO");
            } else {
                char[] ara = s.toCharArray();
                Arrays.sort(ara);
                String sorted = new String(ara);

                System.out.println("YES");
                if (!sorted.equals(s)) {
                    System.out.println(sorted);
                } else {
                    System.out.println(new StringBuilder(sorted).reverse().toString());
                }
            }
        }
    }
}
