// Codeforces: https://codeforces.com/contest/61/A
// Problem: Ultra-Fast Mathematician
// Submission: https://codeforces.com/contest/61/submission/397870104
// Language: Java 21
// Submitted: 2026-11-08T17:03:42.000Z
// Rating: 800
import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        

        Scanner scanner = new Scanner (System.in);
        String a = scanner.nextLine();
        String b = scanner.nextLine();
        
        StringBuilder sb = new StringBuilder();

        for (int i=0; i< a.length(); i++) {
            if (a.charAt(i) != b.charAt(i))
                sb.append('1');
            else
                sb.append('0');
        }
        System.out.println(sb.toString());
        scanner.close();
    }
}
