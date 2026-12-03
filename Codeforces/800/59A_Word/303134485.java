// Codeforces: https://codeforces.com/contest/59/A
// Problem: Word
// Submission: https://codeforces.com/contest/59/submission/303134485
// Language: Java 21
// Submitted: 2025-01-26T17:38:04.000Z
// Rating: 800

import java.util.Scanner;

public class word {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();

        int u=0, l=0;
        for (char ch: s.toCharArray()) {
            if (Character.isUpperCase(ch))
                u++;
            else if (Character.isLowerCase(ch))
                l++;
        }

        if (l==u) {
            s = s.toLowerCase();
            System.out.println(s);
        }
            
        else if (l>u) {
            s = s.toLowerCase();
            System.out.println(s);
        }
        else {
            s = s.toUpperCase();
            System.out.println(s);
        }

    }
}
