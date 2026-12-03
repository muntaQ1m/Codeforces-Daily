// Codeforces: https://codeforces.com/contest/1703/A
// Problem: YES or YES?
// Submission: https://codeforces.com/contest/1703/submission/303486491
// Language: Java 21
// Submitted: 2025-01-29T09:52:21.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        for (int i = 0; i < n; i++) {
            String s = scanner.nextLine();
            s = s.toLowerCase(); // Assign the result of toLowerCase back to s

            if (s.charAt(0) == 'y' && s.charAt(1) == 'e' && s.charAt(2) == 's') {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
