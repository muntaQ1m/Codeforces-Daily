// Codeforces: https://codeforces.com/contest/520/A
// Problem: Pangram
// Submission: https://codeforces.com/contest/520/submission/303919853
// Language: Java 21
// Submitted: 2025-02-01T12:30:56.000Z
// Rating: 800

import java.util.ArrayList;
import java.util.Scanner;

public class A_Pangram {

    public static boolean is_pangram (String s) {
        ArrayList <Character> list = new ArrayList<>();

        for (char ch ='a'; ch<='z'; ch++)
            list.add(ch);
        
        for (char ch: s.toCharArray()) {
            if (list.contains(ch))
                list.remove((Character) ch);
        }
        return list.isEmpty();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine();
        String s = scanner.nextLine();
        s = s.toLowerCase();
        if (is_pangram (s))
            System.out.println("YES");
        else
            System.out.println("NO");

    }
}
