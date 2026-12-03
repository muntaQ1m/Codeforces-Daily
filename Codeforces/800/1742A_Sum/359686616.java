// Codeforces: https://codeforces.com/contest/1742/A
// Problem: Sum
// Submission: https://codeforces.com/contest/1742/submission/359686616
// Language: Java 21
// Submitted: 2026-01-25T08:52:08.000Z
// Rating: 800
import java.util.Scanner;

public class Solution {
    public static void main (String [] args) {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        
        for (int i=0;i<t; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            
            if (a == b+c || b == a+c || c==a+b)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
        
        scanner.close();
    }
}
