// Codeforces: https://codeforces.com/contest/41/A
// Problem: Translation
// Submission: https://codeforces.com/contest/41/submission/303274824
// Language: Java 21
// Submitted: 2025-01-27T17:46:40.000Z
// Rating: 800
import java.util.Scanner;

public class Translation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        String t = scanner.nextLine();
        

        t= new StringBuilder(t).reverse().toString();
        if (s.equals(t))
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}
