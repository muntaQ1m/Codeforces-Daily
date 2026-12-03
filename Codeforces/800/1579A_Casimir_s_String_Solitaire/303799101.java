// Codeforces: https://codeforces.com/contest/1579/A
// Problem: Casimir's String Solitaire
// Submission: https://codeforces.com/contest/1579/submission/303799101
// Language: Java 21
// Submitted: 2025-01-31T15:44:18.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();

        while (t-- > 0) {
            String s = scanner.nextLine();
            int aCount = 0, bCount = 0, cCount = 0;

            // Count occurrences of 'A', 'B', and 'C'
            for (char ch : s.toCharArray()) {
                if (ch == 'A') aCount++;
                if (ch == 'B') bCount++;
                if (ch == 'C') cCount++;
            }

            // We need to check if we can delete all characters
            while (aCount > 0 && bCount > 0) {
                aCount--;
                bCount--;
            }

            while (bCount > 0 && cCount > 0) {
                bCount--;
                cCount--;
            }

            // After removing, check if all counts are zero
            if (aCount == 0 && bCount == 0 && cCount == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

        scanner.close();
    }
}
