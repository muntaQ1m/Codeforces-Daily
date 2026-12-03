// Codeforces: https://codeforces.com/contest/1742/B
// Problem: Increasing
// Submission: https://codeforces.com/contest/1742/submission/359688669
// Language: Java 21
// Submitted: 2026-01-25T09:06:44.000Z
// Rating: 800
import java.util.HashSet;
import java.util.Scanner;

public class Solution {
    public static void main (String [] args) {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        
        for (int i=0; i<t; i++) {
            int n = scanner.nextInt();
            int[] ara = new int[n];
            
            for (int j=0; j<n; j++) 
                ara[j] = scanner.nextInt();

            HashSet <Integer> set = new HashSet<>();

            for (int num: ara)
                set.add(num);
            
            if (set.size()< ara.length)
                System.out.println("NO");
            else
                System.out.println("YES");
        }
        
        scanner.close();
    }
}
