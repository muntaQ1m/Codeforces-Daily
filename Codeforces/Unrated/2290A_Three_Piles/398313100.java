// Codeforces: https://codeforces.com/contest/2290/A
// Problem: Three Piles
// Submission: https://codeforces.com/contest/2290/submission/398313100
// Language: Java 21
// Submitted: 2026-11-12T15:38:34.000Z
import java.util.Scanner;

public class Three_Piles {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (t-- > 0) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();

            int sum = a + b + c;

            if (sum % 3 != 0) {
                System.out.println("NO");
                continue;
            }

            int target = sum / 3;

            if (a == target - 1 && b == target && c == target + 1 ||
                a == target + 1 && b == target - 1 && c == target ||
                a == target && b == target + 1 && c == target - 1 ||
                a == target - 1 && b == target + 1 && c == target ||
                a == target + 1 && b == target && c == target - 1 ||
                a == target && b == target - 1 && c == target + 1) {

                System.out.println("YES");

            } else {
                System.out.println("NO");
            }
        }

        scanner.close();
    }
}
