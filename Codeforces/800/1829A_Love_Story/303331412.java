// Codeforces: https://codeforces.com/contest/1829/A
// Problem: Love Story
// Submission: https://codeforces.com/contest/1829/submission/303331412
// Language: Java 21
// Submitted: 2025-01-28T07:59:36.000Z
// Rating: 800
import java.util.Scanner;

public class Love_Story {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int tc = scanner.nextInt();
        scanner.nextLine();
        String t = "codeforces";
        int counter=0;

        while (tc>0) {
            String s = scanner.nextLine();
            for (int i=0; i<s.length();i++) {
                if (s.charAt(i) != t.charAt(i))
                    counter++;
            }
            System.out.println(counter);
            counter=0;
            tc--;
        }

    }
}
