// Codeforces: https://codeforces.com/contest/2044/B
// Problem: Normal Problem
// Submission: https://codeforces.com/contest/2044/submission/361193084
// Language: Java 21
// Submitted: 2026-02-02T19:05:33.000Z
// Rating: 800
import java.sql.SQLOutput;
import java.util.Scanner;

public class Solution {
    public  static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int t = scanner.nextInt();
        scanner.nextLine();
        
        for (int i=0; i<t; i++) {
            String a = scanner.nextLine();
            StringBuilder sb = new StringBuilder();
            
            
            for (char ch: a.toCharArray()) {
                if (ch == 'w')
                    sb.append(ch);
                else if (ch == 'p')
                    sb.append('q');
                else 
                    sb.append('p');
            }
            sb.reverse();
            System.out.println(sb.toString());
        }
        scanner.close();
    }
}
