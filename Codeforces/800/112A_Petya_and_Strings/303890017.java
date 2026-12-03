// Codeforces: https://codeforces.com/contest/112/A
// Problem: Petya and Strings
// Submission: https://codeforces.com/contest/112/submission/303890017
// Language: Java 21
// Submitted: 2025-02-01T08:40:56.000Z
// Rating: 800

import java.util.Scanner;

public class A_Petya_and_Strings {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s1 = scanner.nextLine();
        String s2 = scanner.nextLine();

        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        if(s1.equals(s2))
            System.out.println(0);
        
        for (int i=0; i<s1.length(); i++) {
            if (s1.charAt(i) < s2.charAt(i)) {
                System.out.println(-1);
                break;
            }
            else if (s1.charAt(i) > s2.charAt(i)) {
                System.out.println(1);
                break;
            }
            else 
                continue;
                
        }
    }
}
