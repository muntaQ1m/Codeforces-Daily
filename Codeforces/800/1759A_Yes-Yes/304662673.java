// Codeforces: https://codeforces.com/contest/1759/A
// Problem: Yes-Yes?
// Submission: https://codeforces.com/contest/1759/submission/304662673
// Language: Java 21
// Submitted: 2025-02-06T08:07:43.000Z
// Rating: 800

import java.util.Scanner;

public class A_Yes_Yes {
    public static void main(String[] args) {
        String str = "Yes";
        String result = "";

        // Repeat the string 16 times
        for (int i = 0; i < 32; i++) {
            result += str;
        }

        Scanner scanner = new Scanner (System.in);
        int t = scanner.nextInt();
        scanner.nextLine();
        while (t>0) {
            String s = scanner.nextLine();
            if (result.contains(s))
                System.out.println("YES");
            else 
                System.out.println("NO");
            t--;
        }
    }
}
