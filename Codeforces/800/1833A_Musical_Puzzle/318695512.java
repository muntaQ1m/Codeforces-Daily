// Codeforces: https://codeforces.com/contest/1833/A
// Problem: Musical Puzzle
// Submission: https://codeforces.com/contest/1833/submission/318695512
// Language: Java 21
// Submitted: 2025-05-07T06:52:08.000Z
// Rating: 800
import java.util.*;

public class VladMelody {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // number of test cases
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            Set<String> melodies = new HashSet<>();

            for (int i = 0; i < n - 1; i++) {
                melodies.add(s.substring(i, i + 2)); // get two-note melody
            }

            System.out.println(melodies.size()); // output minimum number needed
        }
    }
}
