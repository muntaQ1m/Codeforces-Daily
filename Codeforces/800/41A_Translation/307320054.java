// Codeforces: https://codeforces.com/contest/41/A
// Problem: Translation
// Submission: https://codeforces.com/contest/41/submission/307320054
// Language: Java 21
// Submitted: 2025-02-22T17:49:52.000Z
// Rating: 800
import java.util.Scanner;

public class A_Translation {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s1 = scanner.next();
        String s2 = scanner.next();

        System.out.println(s1.equals(new StringBuilder(s2).reverse().toString()) ? "YES": "NO");
    }
}
