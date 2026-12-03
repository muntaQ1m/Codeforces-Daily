// Codeforces: https://codeforces.com/contest/1791/A
// Problem: Codeforces Checking
// Submission: https://codeforces.com/contest/1791/submission/303755105
// Language: Java 21
// Submitted: 2025-01-31T09:29:46.000Z
// Rating: 800
import java.util.Scanner;

public class A_Codeforces_Checking {
    public static boolean is_present (char ch) {
        String s = "codeforces";
        return s.contains(String.valueOf(ch));

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();

        while (t >0) {
            char ch = scanner.next().charAt(0);

            if (is_present(ch))
                System.out.println("YES");
            else
                System.out.println("NO");
            t--;
        }
    }
}
