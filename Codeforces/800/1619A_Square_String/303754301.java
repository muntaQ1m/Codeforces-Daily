// Codeforces: https://codeforces.com/contest/1619/A
// Problem: Square String?
// Submission: https://codeforces.com/contest/1619/submission/303754301
// Language: Java 21
// Submitted: 2025-01-31T09:21:23.000Z
// Rating: 800

import java.util.Scanner;

public class A_Square_String {

    public static boolean is_square (String s) {
        if (s.length()%2 !=0)
            return false;
        int mid = s.length()/2;
        String s1 = s.substring(0, mid);
        String s2 = s.substring(mid);
        return s1.equals(s2);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();

        while (t >0) {
            String s = scanner.nextLine();
            if (is_square(s))
                System.out.println("YES");
            else
                System.out.println("NO");
            t--;
        }
    }
}
