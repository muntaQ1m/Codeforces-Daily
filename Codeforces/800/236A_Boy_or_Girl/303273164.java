// Codeforces: https://codeforces.com/contest/236/A
// Problem: Boy or Girl
// Submission: https://codeforces.com/contest/236/submission/303273164
// Language: Java 21
// Submitted: 2025-01-27T17:36:47.000Z
// Rating: 800

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Boy_or_Girl {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        Set <Character> set = new HashSet<>();
        for (char ch: s.toCharArray())
            set.add(ch);
        if (set.size() %2 ==0)
            System.out.println("CHAT WITH HER!");
        else
            System.out.println("IGNORE HIM!");
    }
}
